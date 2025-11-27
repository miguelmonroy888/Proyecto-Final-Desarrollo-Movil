const express = require('express');
const cors = require('cors');
const bodyParser = require('body-parser');
const userRoutes = require('./routes/userRoutes');

const app = express();
const PORT = 3000;

// Middleware
app.use(cors()); // Permite conexiones externas (con el celular)
app.use(bodyParser.json({ limit: '50mb' })); // Aumentamos límite para la foto
app.use(bodyParser.urlencoded({ limit: '50mb', extended: true }));

// Rutas
app.use('/api', userRoutes);

// Iniciar servidor
// '0.0.0.0' es importante para que escuche en la red local, no solo en localhost
app.listen(PORT, '0.0.0.0', () => {
    console.log(`Servidor corriendo en puerto ${PORT}`);
    // Imprime esto para recordarte tu IP
    console.log(`Para Android usa esta URL: http://192.168.1.4:${PORT}/api`);
});