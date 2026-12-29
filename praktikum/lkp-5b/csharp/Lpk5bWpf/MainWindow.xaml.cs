using System.Windows;
using System.Windows.Controls;
using System.Windows.Media;
using System.Windows.Media.Animation;

namespace Lpk5bWpf;

public partial class MainWindow : Window
{
    private readonly KalkulatorLogic kalkulator = new();

    public MainWindow()
    {
        InitializeComponent();
        Perbarui(false);
    }

    // Satu event handler untuk SEMUA tombol (multiple event handler, LKP 5B)
    private void Tombol_Click(object sender, RoutedEventArgs e)
    {
        if (sender is Button tombol && tombol.Content is not null)
        {
            kalkulator.Tekan(tombol.Content.ToString() ?? "");
            Perbarui(true);
        }
    }

    private void Perbarui(bool animasi)
    {
        EkspresiText.Text = kalkulator.Ekspresi;
        LayarText.Text = kalkulator.Layar;

        if (kalkulator.IsError)
        {
            LayarText.Foreground = (Brush)new BrushConverter().ConvertFromString("#B5543F")!;
            LayarText.FontSize = 22;
        }
        else
        {
            LayarText.Foreground = (Brush)new BrushConverter().ConvertFromString("#5A4130")!;
            LayarText.FontSize = 30;
        }

        if (animasi)
        {
            // Efek fade singkat pada layar, seperti FadeTransition di JavaFX
            var fade = new DoubleAnimation(0.35, 1.0, TimeSpan.FromMilliseconds(220));
            LayarText.BeginAnimation(OpacityProperty, fade);
        }
    }
}
