const express = require('express');
const { connectDB, db } = require('./models');
const routes = require('./routes/v1');
const errorMiddleware = require('./middlewares/error.middleware');
require('dotenv').config();

const app = express();
app.use(express.json());

// Health check route
app.get('/health', async (req, res) => {
  try {
    await db.sequelize.authenticate();
    
    res.status(200).json({
      status: 'UP',
      message: 'Server and Database are running smoothly',
      timestamp: new Date().toISOString(),
      database: 'Connected'
    });
  } catch (error) {
    res.status(503).json({
      status: 'DOWN',
      message: 'Database connection failed',
      timestamp: new Date().toISOString(),
      error: error.message
    });
  }
});

// API routes
app.use('/api/v1', routes);

// 404 handler - endpoint tidak ditemukan (diletakkan sebelum error middleware)
app.use((req, res) => {
  res.status(404).json({ message: 'Endpoint tidak ditemukan' });
});

// Error middleware terpusat - format respons konsisten, tanpa stack trace ke klien
app.use(errorMiddleware);

connectDB();

const PORT = process.env.PORT;
app.listen(PORT, () => {
  console.log(`Server running on port ${PORT}`);
});