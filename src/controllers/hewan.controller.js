const HewanService = require('../services/hewan.service');

exports.getMany = async (req, res, next) => {
  try {
    const search = req.query.search || undefined;
    const data = await HewanService.getAll(search);
    res.json({ success: true, message: 'Data berhasil diambil!', data });
  } catch (err) {
    next(err);
  }
};

exports.getOne = async (req, res, next) => {
  try {
    const data = await HewanService.getById(req.params.id);
    res.json({ success: true, message: 'Data berhasil diambil!', data });
  } catch (err) {
    if (err.message === 'Hewan tidak ditemukan') {
      res.status(404).json({ success: false, message: err.message });
    } else {
      next(err);
    }
  }
};

exports.create = async (req, res, next) => {
  try {
    const data = await HewanService.create(req.body);
    res.status(201).json({ success: true, message: 'Data berhasil ditambahkan!', data });
  } catch (err) {
    // Error validasi Sequelize / error tak terduga diteruskan ke error middleware
    next(err);
  }
};

exports.update = async (req, res, next) => {
  try {
    const data = await HewanService.update(req.params.id, req.body);
    res.json({ success: true, message: 'Update berhasil', data });
  } catch (err) {
    if (err.message === 'Hewan tidak ditemukan') {
      res.status(404).json({ success: false, message: err.message });
    } else {
      next(err);
    }
  }
};

exports.remove = async (req, res, next) => {
  try {
    await HewanService.delete(req.params.id);
    res.json({ success: true, message: 'Data hewan berhasil dihapus' });
  } catch (err) {
    if (err.message === 'Hewan tidak ditemukan') {
      res.status(404).json({ success: false, message: err.message });
    } else {
      next(err);
    }
  }
};