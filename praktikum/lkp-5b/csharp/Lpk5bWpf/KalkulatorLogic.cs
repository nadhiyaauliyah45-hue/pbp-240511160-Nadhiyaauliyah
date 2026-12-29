using System.Globalization;

namespace Lpk5bWpf;

/// <summary>
/// Logika kalkulator (tanpa WPF) sehingga mudah diuji.
/// State: operand1, operator, newNumber (sesuai LKP 5B) + flag error.
/// Perilakunya sama dengan versi JavaFX (KalkulatorLogic.java).
/// </summary>
public class KalkulatorLogic
{
    public const string PesanDivNol = "Error: div by 0";
    public const string PesanOverflow = "Error: overflow";
    private const int MaksDigit = 15;

    // State kalkulator
    private double operand1 = 0;
    private string currentOperator = "";
    private bool newNumber = true;
    private bool isError = false;

    public string Layar { get; private set; } = "0";
    public string Ekspresi { get; private set; } = "";
    public bool IsError => isError;

    /// <summary>Titik masuk tunggal: dipanggil oleh semua tombol.</summary>
    public void Tekan(string label)
    {
        if (isError)
        {
            Reset();                 // setelah error, tombol apa pun memulai dari awal
            if (label == "C") return;
        }

        switch (label)
        {
            case "C":
                Reset();
                break;
            case "±":
                BalikTanda();
                break;
            case "+":
            case "-":
            case "×":
            case "÷":
                PilihOperator(label);
                break;
            case "=":
                HitungSama();
                break;
            case ".":
                TambahTitik();
                break;
            default:                 // angka 0-9
                TambahAngka(label);
                break;
        }
    }

    private void Reset()
    {
        Layar = "0";
        Ekspresi = "";
        operand1 = 0;
        currentOperator = "";
        newNumber = true;
        isError = false;
    }

    private void BalikTanda()
    {
        double v = Ambil(Layar);
        if (v != 0)
        {
            Layar = Format(-v);
        }
    }

    private void PilihOperator(string label)
    {
        if (currentOperator != "" && !newNumber)
        {
            // operasi berantai: 12 + 8 + ... -> hitung 12 + 8 dulu
            if (!Hitung(operand1, Ambil(Layar))) return;
        }
        else if (currentOperator == "")
        {
            operand1 = Ambil(Layar);
        }
        currentOperator = label;
        newNumber = true;
        Ekspresi = Format(operand1) + " " + label;
    }

    private void HitungSama()
    {
        if (currentOperator == "") return;

        double operand2 = Ambil(Layar);
        string teks = Format(operand1) + " " + currentOperator + " " + Format(operand2) + " =";
        if (Hitung(operand1, operand2))
        {
            Ekspresi = teks;
            currentOperator = "";
        }
    }

    /// <summary>Menghitung operand1 (operator) operand2, menaruh hasil di layar. false jika error.</summary>
    private bool Hitung(double a, double b)
    {
        double hasil;
        switch (currentOperator)
        {
            case "+": hasil = a + b; break;
            case "-": hasil = a - b; break;
            case "×": hasil = a * b; break;
            case "÷":
                if (b == 0) return TampilkanError(PesanDivNol);
                hasil = a / b;
                break;
            default:
                return false;
        }

        if (double.IsInfinity(hasil) || double.IsNaN(hasil))
        {
            return TampilkanError(PesanOverflow);
        }
        Layar = Format(hasil);
        operand1 = hasil;
        newNumber = true;
        return true;
    }

    private bool TampilkanError(string pesan)
    {
        Layar = pesan;
        isError = true;
        currentOperator = "";
        newNumber = true;
        return false;
    }

    private void TambahTitik()
    {
        if (newNumber)
        {
            Layar = "0.";
            newNumber = false;
        }
        else if (!Layar.Contains('.'))
        {
            Layar += ".";
        }
    }

    private void TambahAngka(string angka)
    {
        if (newNumber || Layar == "0")
        {
            Layar = angka;
            newNumber = false;
        }
        else if (Layar.Replace("-", "").Replace(".", "").Length < MaksDigit)
        {
            Layar += angka;
        }
    }

    private static double Ambil(string teks) =>
        double.Parse(teks, NumberStyles.Float, CultureInfo.InvariantCulture);

    /// <summary>20.0 -> "20", 3.5 -> "3.5", 0.1+0.2 -> "0.3" (dibulatkan 10 desimal).</summary>
    internal static string Format(double nilai)
    {
        double bulat = Math.Round(nilai, 10, MidpointRounding.AwayFromZero);
        if (bulat == 0) return "0";
        return bulat.ToString("0.##########", CultureInfo.InvariantCulture);
    }
}
