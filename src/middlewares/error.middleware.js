const errorMiddleware = (err, req, res, next) => {
  // Log error untuk debugging (ke konsol/server log)
  console.error('Error stack:', err.stack || err);

  // Default status code
  let statusCode = 500;
  let message = 'Internal Server Error';

  // Handle JSON body parse error (JSON rusak)
  if (err.type === 'entity.parse.failed') {
    return res.status(400).json({ success: false, message: 'Format JSON tidak valid' });
  }

  // Handle Sequelize Validation Error
  if (err.name === 'SequelizeValidationError') {
    statusCode = 400;
    message = err.errors[0].message;
  }

  // Handle Sequelize Unique Constraint Error
  if (err.name === 'SequelizeUniqueConstraintError') {
    statusCode = 409;
    message = err.errors[0].message;
  }

  // Handle JWT Authentication Error
  if (err.name === 'JsonWebTokenError') {
    statusCode = 401;
    message = 'Token tidak valid';
  }

  // Handle JWT Token Expired Error
  if (err.name === 'TokenExpiredError') {
    statusCode = 401;
    message = 'Token kadaluarsa';
  }

  // Handle Express Validator errors
  if (err.array) {
    statusCode = 400;
    const errors = err.array().map(e => e.msg);
    message = errors.join(', ') || 'Validasi gagal';
  }

  // Handle Hewan not found
  if (err.message === 'Hewan tidak ditemukan') {
    statusCode = 404;
    message = err.message;
  }

  res.status(statusCode).json({ message });
};

module.exports = errorMiddleware;