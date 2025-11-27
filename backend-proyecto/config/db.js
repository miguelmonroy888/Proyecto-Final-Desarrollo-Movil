const { Pool } = require('pg');

// Configuración de la conexión con la base de datos de Docker
const pool = new Pool({
    user: 'postgres',
    host: 'localhost',
    database: 'postgres',
    password: '12345',
    port: 5432,
});

pool.connect((err) => {
    if (err) {
        console.error('Error de conexión a la BD:', err);
    } else {
        console.log('Conectado exitosamente a PostgreSQL');
    }
});

module.exports = pool;