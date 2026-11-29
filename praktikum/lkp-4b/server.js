require("dotenv").config();
const express = require("express");
const mongoose = require("mongoose");
const itemsRouter = require("./routes/items");

const app = express();
const PORT = process.env.PORT || 3000;

// CORS sederhana: mengizinkan halaman dokumentasi (portal) memanggil API saat demo
app.use((req, res, next) => {
    res.header("Access-Control-Allow-Origin", "*");
    res.header("Access-Control-Allow-Headers", "Content-Type");
    res.header("Access-Control-Allow-Methods", "GET,POST,PUT,DELETE,OPTIONS");
    res.header("Access-Control-Allow-Private-Network", "true");
    if (req.method === "OPTIONS") return res.sendStatus(204);
    next();
});

app.use(express.json());

app.get("/", (req, res) => {
    res.json({ pesan: "REST API Express + MongoDB - LKP 4B", endpoint: "/api/items" });
});

app.use("/api/items", itemsRouter);

// Alamat yang tidak dikenal
app.use((req, res) => {
    res.status(404).json({ sukses: false, pesan: "Endpoint tidak ditemukan" });
});

// Penanganan galat (mis. JSON rusak pada body)
app.use((err, req, res, next) => {
    if (err.type === "entity.parse.failed") {
        return res.status(400).json({ sukses: false, pesan: "Format JSON tidak valid" });
    }
    console.error(err);
    res.status(500).json({ sukses: false, pesan: "Terjadi kesalahan pada server" });
});

if (!process.env.MONGODB_URI) {
    console.error("❌ MONGODB_URI belum diisi. Buat file .env (lihat .env.example).");
    process.exit(1);
}

mongoose.connect(process.env.MONGODB_URI)
    .then(() => {
        console.log("✅ MongoDB terhubung");
        app.listen(PORT, () => console.log(`🚀 Server: http://localhost:${PORT}`));
    })
    .catch(err => {
        console.error("❌ Gagal koneksi MongoDB:", err.message);
        process.exit(1);
    });
