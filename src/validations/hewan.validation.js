const { body } = require('express-validator');

exports.createHewan = [
  body('nama')
    .trim()
    .notEmpty().withMessage('Nama hewan wajib diisi')
    .isLength({ max: 255 }).withMessage('Nama hewan maksimal 255 karakter'),
  body('jenis')
    .trim()
    .notEmpty().withMessage('Jenis hewan wajib diisi')
    .isLength({ max: 255 }).withMessage('Jenis hewan maksimal 255 karakter'),
  body('harga')
    .notEmpty().withMessage('Harga wajib diisi')
    .isNumeric().withMessage('Harga harus berupa angka')
    .custom((value) => {
      if (Number(value) <= 0) {
        throw new Error('Harga harus lebih dari 0');
      }
      return true;
    }),
  body('tanggal_lahir')
    .optional({ nullable: true, checkFalsy: true })
    .isISO8601().withMessage('Format tanggal salah (YYYY-MM-DD)'),
  body('status')
    .optional({ nullable: true, checkFalsy: true })
    .isIn(['tersedia', 'terjual']).withMessage('Status harus "tersedia" atau "terjual"'),
];

// Validasi update memakai aturan yang sama dengan create
exports.updateHewan = exports.createHewan;