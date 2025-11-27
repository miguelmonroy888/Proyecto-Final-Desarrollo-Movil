package com.example.proyectoapp.ui

import android.graphics.Bitmap
import android.net.Uri
import android.os.Bundle
import android.provider.MediaStore
import android.widget.Toast
import androidx.activity.result.contract.ActivityResultContracts
import androidx.appcompat.app.AppCompatActivity
import com.example.proyectoapp.ImageUtils
import com.example.proyectoapp.api.RetrofitClient
import com.example.proyectoapp.databinding.ActivityRegisterBinding
import com.example.proyectoapp.models.RegisterRequest
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch
import kotlinx.coroutines.withContext

class RegisterActivity : AppCompatActivity() {

    private lateinit var binding: ActivityRegisterBinding
    private var imageBitmap: Bitmap? = null

    // Lanzador para pedir permiso
    private val requestCameraPermissionLauncher = registerForActivityResult(
        ActivityResultContracts.RequestPermission()
    ) { isGranted: Boolean ->
        if (isGranted) {
            // Si el usuario dice SÍ, abrimos la cámara
            cameraLauncher.launch(null)
        } else {
            Toast.makeText(this, "Se necesita permiso de cámara", Toast.LENGTH_SHORT).show()
        }
    }


    // Lanzador para CÁMARA (Obtiene miniatura rápida)
    private val cameraLauncher = registerForActivityResult(ActivityResultContracts.TakePicturePreview()) { bitmap ->
        if (bitmap != null) {
            imageBitmap = bitmap
            binding.ivProfilePreview.setImageBitmap(bitmap)
        }
    }

    // Lanzador para GALERÍA
    private val galleryLauncher = registerForActivityResult(ActivityResultContracts.GetContent()) { uri: Uri? ->
        if (uri != null) {
            // Convertir Uri a Bitmap
            val bitmap = MediaStore.Images.Media.getBitmap(this.contentResolver, uri)
            imageBitmap = bitmap
            binding.ivProfilePreview.setImageBitmap(bitmap)
        }
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityRegisterBinding.inflate(layoutInflater)
        setContentView(binding.root)

        // Botón Cámara (clic en la imagen)
        binding.ivProfilePreview.setOnClickListener {
            // Verifica si ya tenemos permiso. Si no, lo pedimos.
            if (checkSelfPermission(android.Manifest.permission.CAMERA) == android.content.pm.PackageManager.PERMISSION_GRANTED) {
                cameraLauncher.launch(null)
            } else {
                requestCameraPermissionLauncher.launch(android.Manifest.permission.CAMERA)
            }
        }

        // Botón Galería
        binding.btnSelectGallery.setOnClickListener {
            galleryLauncher.launch("image/*")
        }

        // Botón Registrar
        binding.btnRegister.setOnClickListener {
            val nombre = binding.etNombre.text.toString()
            val edadStr = binding.etEdad.text.toString()
            val email = binding.etEmailRegister.text.toString()
            val pass = binding.etPasswordRegister.text.toString()

            if (nombre.isEmpty() || edadStr.isEmpty() || email.isEmpty() || pass.isEmpty()) {
                Toast.makeText(this, "Por favor llena todos los campos", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }

            // Convertir imagen a Base64 (si no hay imagen, enviamos cadena vacía)
            val fotoBase64 = if (imageBitmap != null) ImageUtils.bitmapToBase64(imageBitmap!!) else ""

            val request = RegisterRequest(nombre, edadStr.toInt(), email, pass, fotoBase64)
            performRegister(request)
        }
    }

    private fun performRegister(request: RegisterRequest) {
        CoroutineScope(Dispatchers.IO).launch {
            try {
                val response = RetrofitClient.instance.registerUser(request)
                withContext(Dispatchers.Main) {
                    if (response.isSuccessful) {
                        Toast.makeText(applicationContext, "Registrado con éxito", Toast.LENGTH_LONG).show()
                        finish() // Vuelve al login
                    } else {
                        Toast.makeText(applicationContext, "Error al registrar", Toast.LENGTH_SHORT).show()
                    }
                }
            } catch (e: Exception) {
                withContext(Dispatchers.Main) {
                    Toast.makeText(applicationContext, "Error de red: ${e.message}", Toast.LENGTH_LONG).show()
                }
            }
        }
    }
}