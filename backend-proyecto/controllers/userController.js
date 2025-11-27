const pool = require('../config/db');

// REGISTRAR USUARIO
const registerUser = async (req, res) => {
    const { nombre, edad, email, password, foto_perfil } = req.body;
    
    try {
        const query = `
            INSERT INTO usuarios (nombre, edad, email, password, foto_perfil)
            VALUES ($1, $2, $3, $4, $5) RETURNING id`;
        
        const values = [nombre, edad, email, password, foto_perfil];
        const result = await pool.query(query, values);
        
        res.status(201).json({ 
            message: 'Usuario registrado', 
            userId: result.rows[0].id 
        });
    } catch (error) {
        console.error(error);
        res.status(500).json({ error: 'Error al registrar usuario' });
    }
};

// LOGIN USUARIO
const loginUser = async (req, res) => {
    const { email, password } = req.body;

    try {
        // Buscamos usuario por email y password
        const query = 'SELECT * FROM usuarios WHERE email = $1 AND password = $2';
        const result = await pool.query(query, [email, password]);

        if (result.rows.length > 0) {
            const usuario = result.rows[0];
            // Devolvemos el ID y nombre para usarlo en la app
            res.status(200).json({ 
                message: 'Login exitoso', 
                user: { id: usuario.id, nombre: usuario.nombre } 
            });
        } else {
            res.status(401).json({ error: 'Credenciales incorrectas' });
        }
    } catch (error) {
        console.error(error);
        res.status(500).json({ error: 'Error en el servidor' });
    }
};

// OBTENER DATOS DE PERFIL (Incluyendo la foto)
const getUserProfile = async (req, res) => {
    const { id } = req.params;

    try {
        const query = 'SELECT id, nombre, edad, email, foto_perfil FROM usuarios WHERE id = $1';
        const result = await pool.query(query, [id]);

        if (result.rows.length > 0) {
            res.status(200).json(result.rows[0]);
        } else {
            res.status(404).json({ error: 'Usuario no encontrado' });
        }
    } catch (error) {
        console.error(error);
        res.status(500).json({ error: 'Error al obtener perfil' });
    }
};

module.exports = { registerUser, loginUser, getUserProfile };