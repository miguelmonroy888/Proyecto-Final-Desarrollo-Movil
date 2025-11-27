package com.example.proyectoapp.ui

import android.os.Bundle
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import com.example.proyectoapp.ImageUtils
import com.example.proyectoapp.api.RetrofitClient
import com.example.proyectoapp.databinding.ActivityProfileBinding
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch
import kotlinx.coroutines.withContext

class ProfileActivity : AppCompatActivity() {

    private lateinit var binding: ActivityProfileBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityProfileBinding.inflate(layoutInflater)
        setContentView(binding.root)

        // Obtener el ID del usuario que pasamos desde el Login
        val userId = intent.getIntExtra("USER_ID", -1)

        if (userId != -1) {
            loadUserProfile(userId)
        }

        binding.btnLogout.setOnClickListener {
            finish() // Cierra perfil y vuelve a login
        }
    }

    private fun loadUserProfile(id: Int) {
        CoroutineScope(Dispatchers.IO).launch {
            try {
                val response = RetrofitClient.instance.getUserProfile(id)
                withContext(Dispatchers.Main) {
                    if (response.isSuccessful && response.body() != null) {
                        val user = response.body()!!

                        binding.tvNombreProfile.text = user.nombre
                        binding.tvEdadProfile.text = "Edad: ${user.edad} años"
                        binding.tvEmailProfile.text = user.email

                        // Mostrar foto si existe
                        if (!user.fotoPerfil.isNullOrEmpty()) {
                            val bitmap = ImageUtils.base64ToBitmap(user.fotoPerfil)
                            if (bitmap != null) {
                                binding.ivProfilePhoto.setImageBitmap(bitmap)
                            }
                        }
                    }
                }
            } catch (e: Exception) {
                withContext(Dispatchers.Main) {
                    Toast.makeText(applicationContext, "Error al cargar perfil", Toast.LENGTH_SHORT).show()
                }
            }
        }
    }
}