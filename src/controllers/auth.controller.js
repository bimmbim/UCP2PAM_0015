const AuthService = require('../services/auth.service');

exports.register = async (req, res, next) => {
  try {
    const user = await AuthService.register(req.body);
    res.status(201).json({ message: 'Registrasi Berhasil', data: user });
  } catch (error) {
    if (error.message === 'Email sudah digunakan') {
      res.status(409).json({ message: error.message });
    } else if (error.message === 'Username sudah digunakan') {
      res.status(409).json({ message: error.message });
    } else {
      next(error);
    }
  }
};

exports.login = async (req, res, next) => {
  try {
    const { email, password } = req.body;
    const result = await AuthService.login(email, password);
    res.status(200).json({ message: 'Login Berhasil', ...result });
  } catch (error) {
    if (error.message === 'User tidak ditemukan' || error.message === 'Password salah') {
      res.status(401).json({ message: error.message });
    } else {
      next(error);
    }
  }
};