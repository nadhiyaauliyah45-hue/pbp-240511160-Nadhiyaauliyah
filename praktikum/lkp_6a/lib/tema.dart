import 'package:flutter/material.dart';
import 'package:google_fonts/google_fonts.dart';

// Warna aplikasi. Ubah di sini untuk mengganti tampilan.
const warnaLatar = Color(0xFFF5EBE0);
const warnaKartu = Color(0xFFEAD9C9);
const warnaUtama = Color(0xFFB08968);
const warnaTeks = Color(0xFF5C4033);

ThemeData buatTema() {
  final dasar = ThemeData(
    // Ganti "poppins" untuk memakai font lain, misalnya quicksand atau lora.
    fontFamily: GoogleFonts.poppins().fontFamily,
    colorScheme: ColorScheme.fromSeed(
      seedColor: warnaUtama,
      primary: warnaUtama,
    ),
    scaffoldBackgroundColor: warnaLatar,
    appBarTheme: const AppBarTheme(
      backgroundColor: warnaUtama,
      foregroundColor: Colors.white,
      centerTitle: true,
    ),
    elevatedButtonTheme: ElevatedButtonThemeData(
      style: ElevatedButton.styleFrom(
        backgroundColor: warnaUtama,
        foregroundColor: Colors.white,
        padding: const EdgeInsets.symmetric(horizontal: 32, vertical: 14),
      ),
    ),
    inputDecorationTheme: InputDecorationTheme(
      filled: true,
      fillColor: Colors.white,
      border: OutlineInputBorder(borderRadius: BorderRadius.circular(12)),
    ),
  );

  return dasar.copyWith(
    textTheme: dasar.textTheme.apply(
      bodyColor: warnaTeks,
      displayColor: warnaTeks,
    ),
  );
}
