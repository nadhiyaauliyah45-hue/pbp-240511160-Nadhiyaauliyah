# LKP 4B - Integrasi API Express dengan MongoDB Atlas

REST API CRUD untuk koleksi `items` dengan penyimpanan **permanen** di MongoDB Atlas menggunakan Mongoose.

Nadhiya Auliyah Ramadhani - 240511160 - TI24D - Pemrograman Berbasis Platform (Pertemuan 7)

## Struktur
```
lpk-4b/
├── server.js          # titik masuk: koneksi MongoDB + server Express
├── models/Item.js     # Schema & Model (validasi)
├── routes/items.js    # route CRUD (express.Router)
├── .env.example       # contoh konfigurasi (salin menjadi .env)
├── .gitignore         # mengecualikan node_modules dan .env
├── api.http           # request uji (REST Client VS Code)
├── docs/index.html    # halaman dokumentasi + demo (tampil di portal)
└── package.json       # dibuat oleh npm init
```

## Menjalankan
1. Buat cluster MongoDB Atlas (Free M0), user database, dan izinkan IP (Network Access).
2. Salin `.env.example` menjadi `.env`, lalu isi `MONGODB_URI` dengan connection string Atlas (sertakan nama database `pbp_db`).
3. Pasang dan jalankan:
```bash
npm install
npm run dev
```
Bila berhasil, terminal menampilkan `✅ MongoDB terhubung` dan `🚀 Server: http://localhost:3000`.

> **Jangan pernah meng-commit file `.env`.** Berkas itu berisi password database.

## Endpoint
| Method | Endpoint | Fungsi | Status |
|---|---|---|---|
| GET | `/api/items` | Semua item (terbaru dulu), memuat `jumlah` | 200 |
| GET | `/api/items/:id` | Satu item | 200, 404, 400 (ID tidak valid) |
| POST | `/api/items` | Tambah item | 201, 400 (validasi) |
| PUT | `/api/items/:id` | Ubah item (divalidasi) | 200, 404, 400 |
| DELETE | `/api/items/:id` | Hapus item | 200, 404, 400 |

## Schema `Item`
| Field | Tipe | Aturan |
|---|---|---|
| `nama` | String | wajib ("Nama wajib diisi") |
| `harga` | Number | wajib, minimal 0 ("Harga tidak boleh negatif") |
| `kategori` | String | bawaan `"umum"` |
| `createdAt`, `updatedAt` | Date | otomatis (`timestamps: true`) |
| `_id` | ObjectId | dibuat otomatis oleh MongoDB |

## Contoh
```http
POST /api/items
Content-Type: application/json

{ "nama": "Laptop", "harga": 8000000 }
```
Respons `201`:
```json
{
  "sukses": true,
  "data": {
    "_id": "<dibuat otomatis oleh MongoDB>",
    "nama": "Laptop",
    "harga": 8000000,
    "kategori": "umum",
    "createdAt": "<waktu>",
    "updatedAt": "<waktu>"
  }
}
```
Respons `400` bila `harga` negatif:
```json
{ "sukses": false, "pesan": "Item validation failed: harga: Harga tidak boleh negatif" }
```
Respons `400` bila ID bukan format ObjectId (mis. `/api/items/123`):
```json
{ "sukses": false, "pesan": "ID tidak valid" }
```

## Catatan
- Data bersifat permanen: setelah server dimulai ulang, data tetap ada.
- CORS sederhana ditambahkan agar halaman `docs/index.html` dapat memanggil API saat demo.
- Network Access `0.0.0.0/0` hanya untuk pengembangan; jangan dipakai pada sistem produksi.
