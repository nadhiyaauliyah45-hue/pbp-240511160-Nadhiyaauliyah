# LKP 5A - Aplikasi JavaFX "Halo, JavaFX!"

Aplikasi desktop JavaFX berupa form sapaan: pengguna mengisi nama, menekan **Sapa!**, lalu aplikasi menampilkan sapaan atau pesan galat bila nama kosong. Tampilan dimodifikasi dengan tema **brown pastel** dan font **Lucida** melalui `style.css`.

Nadhiya Auliyah Ramadhani - 240511160 - TI24D - Pemrograman Berbasis Platform (Pertemuan 9)

## Menjalankan
Butuh **JDK 21** dan **Maven**.
```bash
cd praktikum/lkp-5a
mvn clean javafx:run
```

## Struktur
```
lkp-5a/
├── pom.xml                                  # dependensi javafx-controls 21 + javafx-maven-plugin
├── src/main/java/com/umc/MainApp.java       # Stage, Scene, komponen, layout, event handler
├── src/main/resources/com/umc/style.css     # tema brown pastel, font Lucida
├── docs/index.html                          # halaman dokumentasi statis (tampil di portal)
├── docs/img/                                # tangkapan layar aplikasi asli
└── README.md
```

## Skenario uji
| Skenario | Masukan | Hasil |
|---|---|---|
| Nama kosong | (kosong) | `Nama tidak boleh kosong!` (warna terakota) |
| Nama valid | `Budi` | `Halo, Budi! Selamat datang di JavaFX.` |
| Hanya spasi | (spasi) | Dianggap kosong karena `trim()` |
| Valid setelah galat | `Budi` | Warna pesan kembali normal |

## Catatan
- Aplikasi ini berjalan sebagai aplikasi desktop, sehingga **tidak dapat dijalankan di GitHub Pages**. Portal menampilkan `docs/index.html` yang berisi replika tampilan dan tangkapan layar.
- Tambahkan tangkapan layar asli ke `docs/img/` dengan nama `tampilan-awal.png`, `nama-kosong.png`, dan `nama-valid.png`.
