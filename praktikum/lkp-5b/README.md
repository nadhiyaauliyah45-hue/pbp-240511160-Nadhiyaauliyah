# LKP 5B - Kalkulator JavaFX & C# WPF

Aplikasi kalkulator desktop dalam dua versi: **JavaFX** (folder ini) dan **C# WPF** (`csharp/Lpk5bWpf/`), tampilannya sama. Versi JavaFX dengan layout **GridPane**, banyak *event handler*, dan state (`operand1`, `operator`, `newNumber`). Tampilan bertema **brown pastel** dengan font **Lucida**.

Nadhiya Auliyah Ramadhani - 240511160 - TI24D - Pemrograman Berbasis Platform (Pertemuan 10)

## Menjalankan
Butuh **JDK 21** dan **Maven**.
```bash
cd praktikum/lkp-5b
mvn clean javafx:run
```

## Menjalankan versi C# (WPF)
Butuh **.NET SDK 8** dan Windows.
```bash
cd praktikum/lkp-5b/csharp/Lpk5bWpf
dotnet run
```

## Struktur
```
lkp-5b/
├── pom.xml                                        # javafx-controls 21 + javafx-maven-plugin
├── src/main/java/com/umc/KalkulatorLogic.java     # state + perhitungan (tanpa JavaFX)
├── src/main/java/com/umc/MainApp.java             # Stage, Scene, GridPane, event handler tombol
├── src/main/resources/com/umc/style.css           # tema brown pastel, font Lucida
├── docs/index.html                                # halaman dokumentasi statis (tampil di portal)
├── docs/img/                                      # tangkapan layar aplikasi asli
├── csharp/Lpk5bWpf/                               # versi C# WPF (.NET 8)
│   ├── Lpk5bWpf.csproj, App.xaml, MainWindow.xaml
│   ├── KalkulatorLogic.cs                         # logika sama dengan versi JavaFX
│   └── MainWindow.xaml.cs                         # satu handler Tombol_Click
└── README.md
```

## Skenario uji
| Masukan | Hasil |
|---|---|
| `12 + 8 =` | `20` |
| `7 ÷ 0 =` | `Error: div by 0` (tidak crash) |
| `3.5 × 2 =` | `7` |
| `C` | layar kembali ke `0` |

## Perbedaan dengan modul
- Logika dipisah ke `KalkulatorLogic` agar modular dan mudah diuji; `MainApp` hanya menyusun tampilan dan menghubungkan tombol.
- Gaya dipisah ke `style.css` (modul memakai `setStyle` inline di kode Java).
- Setelah error, tombol apa pun memulai dari awal (modul akan melempar `NumberFormatException` bila operator ditekan saat layar berisi pesan error).
- Operasi berantai (`12 + 8 + 3 =` menghasilkan `23`), angka `0` di depan tidak menumpuk, dan hasil dibulatkan agar `0.1 + 0.2` tampil `0.3`.
- Tombol `=` menggabung 2 baris dan tombol `0` menggabung 2 kolom.

## Catatan
- Aplikasi desktop tidak dapat dijalankan di GitHub Pages, sehingga portal menampilkan `docs/index.html` (replika tampilan + tangkapan layar).
- Tambahkan tangkapan layar asli ke `docs/img/`: `tampilan-awal.png`, `12-tambah-8.png`, `bagi-nol.png`, `desimal.png`, `reset-c.png`.
- Tangkapan layar versi WPF: `wpf-tampilan-awal.png`, `wpf-12-tambah-8.png`, `wpf-bagi-nol.png`, `wpf-desimal.png`, `wpf-reset-c.png`.
