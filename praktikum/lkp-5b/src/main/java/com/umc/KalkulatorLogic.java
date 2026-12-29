package com.umc;

import java.math.BigDecimal;
import java.math.RoundingMode;

/**
 * Logika kalkulator (tanpa JavaFX) sehingga mudah diuji.
 * State: operand1, operator, newNumber (sesuai LKP 5B) + flag error.
 */
public class KalkulatorLogic {

    public static final String PESAN_DIV_NOL = "Error: div by 0";
    public static final String PESAN_OVERFLOW = "Error: overflow";
    private static final int MAKS_DIGIT = 15;

    // State kalkulator
    private double operand1 = 0;
    private String operator = "";
    private boolean newNumber = true;
    private boolean error = false;

    // Teks yang ditampilkan
    private String layar = "0";
    private String ekspresi = "";

    public String getLayar() {
        return layar;
    }

    public String getEkspresi() {
        return ekspresi;
    }

    public boolean isError() {
        return error;
    }

    /** Titik masuk tunggal: dipanggil oleh semua tombol. */
    public void tekan(String label) {
        if (error) {
            reset();               // setelah error, tombol apa pun memulai dari awal
            if (label.equals("C")) {
                return;
            }
        }
        switch (label) {
            case "C":
                reset();
                break;
            case "±":
                balikTanda();
                break;
            case "+": case "-": case "×": case "÷":
                pilihOperator(label);
                break;
            case "=":
                hitungSama();
                break;
            case ".":
                tambahTitik();
                break;
            default:               // angka 0-9
                tambahAngka(label);
        }
    }

    private void reset() {
        layar = "0";
        ekspresi = "";
        operand1 = 0;
        operator = "";
        newNumber = true;
        error = false;
    }

    private void balikTanda() {
        double v = Double.parseDouble(layar);
        if (v != 0) {
            layar = format(-v);
        }
    }

    private void pilihOperator(String label) {
        if (!operator.isEmpty() && !newNumber) {
            // operasi berantai: 12 + 8 + ... -> hitung 12 + 8 dulu
            if (!hitung(operand1, Double.parseDouble(layar))) {
                return;
            }
        } else if (operator.isEmpty()) {
            operand1 = Double.parseDouble(layar);
        }
        operator = label;
        newNumber = true;
        ekspresi = format(operand1) + " " + label;
    }

    private void hitungSama() {
        if (operator.isEmpty()) {
            return;
        }
        double operand2 = Double.parseDouble(layar);
        String teks = format(operand1) + " " + operator + " " + format(operand2) + " =";
        if (hitung(operand1, operand2)) {
            ekspresi = teks;
            operator = "";
        }
    }

    /** Menghitung operand1 (operator) operand2, menaruh hasil di layar. false jika error. */
    private boolean hitung(double a, double b) {
        double hasil;
        switch (operator) {
            case "+": hasil = a + b; break;
            case "-": hasil = a - b; break;
            case "×": hasil = a * b; break;
            case "÷":
                if (b == 0) {
                    return tampilkanError(PESAN_DIV_NOL);
                }
                hasil = a / b;
                break;
            default:
                return false;
        }
        if (Double.isInfinite(hasil) || Double.isNaN(hasil)) {
            return tampilkanError(PESAN_OVERFLOW);
        }
        layar = format(hasil);
        operand1 = hasil;
        newNumber = true;
        return true;
    }

    private boolean tampilkanError(String pesan) {
        layar = pesan;
        error = true;
        operator = "";
        newNumber = true;
        return false;
    }

    private void tambahTitik() {
        if (newNumber) {
            layar = "0.";
            newNumber = false;
        } else if (!layar.contains(".")) {
            layar += ".";
        }
    }

    private void tambahAngka(String angka) {
        if (newNumber || layar.equals("0")) {
            layar = angka;
            newNumber = false;
        } else if (layar.replace("-", "").replace(".", "").length() < MAKS_DIGIT) {
            layar += angka;
        }
    }

    /** 20.0 -> "20", 3.5 -> "3.5", 0.1+0.2 -> "0.3" (dibulatkan 10 desimal). */
    static String format(double nilai) {
        BigDecimal bd = BigDecimal.valueOf(nilai).setScale(10, RoundingMode.HALF_UP).stripTrailingZeros();
        return bd.signum() == 0 ? "0" : bd.toPlainString();
    }
}
