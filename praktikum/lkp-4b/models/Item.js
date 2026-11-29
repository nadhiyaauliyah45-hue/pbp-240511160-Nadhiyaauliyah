const mongoose = require("mongoose");

// Schema: struktur dan aturan validasi dokumen "Item"
const itemSchema = new mongoose.Schema({
    nama: { type: String, required: [true, "Nama wajib diisi"] },
    harga: { type: Number, required: [true, "Harga wajib diisi"], min: [0, "Harga tidak boleh negatif"] },
    kategori: { type: String, default: "umum" }
}, { timestamps: true }); // createdAt dan updatedAt otomatis

module.exports = mongoose.model("Item", itemSchema);
