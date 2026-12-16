package com.umc;

import javafx.animation.FadeTransition;
import javafx.animation.ScaleTransition;
import javafx.application.Application;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import javafx.scene.input.MouseEvent;
import javafx.scene.layout.GridPane;
import javafx.scene.layout.StackPane;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;
import javafx.util.Duration;

public class MainApp extends Application {

    private static final double LEBAR_TOMBOL = 70;
    private static final double TINGGI_TOMBOL = 60;
    private static final double JARAK = 8;
    private static final double LEBAR_KARTU = 360;

    // Susunan tombol; "" = sel kosong (dipakai oleh tombol yang menggabung sel)
    private static final String[][] TOMBOL = {
        {"C", "±", "÷", "×"},
        {"7", "8", "9", "-"},
        {"4", "5", "6", "+"},
        {"1", "2", "3", "="},
        {"0", "",  ".", ""}
    };

    private final KalkulatorLogic logika = new KalkulatorLogic();
    private TextField display;
    private Label ekspresi;

    @Override
    public void start(Stage stage) {
        Label judul = new Label("☕ Kalkulator Kopi");
        judul.getStyleClass().add("judul");

        ekspresi = new Label(" ");
        ekspresi.getStyleClass().add("ekspresi");
        ekspresi.setMaxWidth(Double.MAX_VALUE);
        ekspresi.setAlignment(Pos.CENTER_RIGHT);

        display = new TextField("0");
        display.setEditable(false);
        display.setFocusTraversable(false);
        display.setAlignment(Pos.CENTER_RIGHT);
        display.getStyleClass().add("layar");

        GridPane grid = buatGridTombol();

        VBox card = new VBox(10, judul, ekspresi, display, grid);
        card.getStyleClass().add("card");
        card.setAlignment(Pos.CENTER);
        card.setMaxWidth(LEBAR_KARTU);

        StackPane root = new StackPane(card);
        root.setPadding(new Insets(20));

        Scene scene = new Scene(root, 420, 620);
        scene.getStylesheets().add(getClass().getResource("style.css").toExternalForm());
        stage.setTitle("Kalkulator JavaFX");
        stage.setScene(scene);
        stage.show();
    }

    /** Membuat GridPane berisi semua tombol, tiap tombol punya handler sendiri. */
    private GridPane buatGridTombol() {
        GridPane grid = new GridPane();
        grid.setHgap(JARAK);
        grid.setVgap(JARAK);
        grid.setAlignment(Pos.CENTER);

        for (int r = 0; r < TOMBOL.length; r++) {
            for (int c = 0; c < TOMBOL[r].length; c++) {
                String label = TOMBOL[r][c];
                if (label.isEmpty()) continue;

                Button btn = buatTombol(label);
                if (label.equals("=")) {
                    GridPane.setRowSpan(btn, 2);
                    btn.setPrefHeight(TINGGI_TOMBOL * 2 + JARAK);
                } else if (label.equals("0")) {
                    GridPane.setColumnSpan(btn, 2);
                    btn.setPrefWidth(LEBAR_TOMBOL * 2 + JARAK);
                }
                grid.add(btn, c, r);
            }
        }
        return grid;
    }

    private Button buatTombol(String label) {
        Button btn = new Button(label);
        btn.setPrefSize(LEBAR_TOMBOL, TINGGI_TOMBOL);
        btn.setFocusTraversable(false);
        btn.getStyleClass().addAll("tombol", jenisTombol(label));

        // Event handler tiap tombol (label bersifat effectively final)
        btn.setOnAction(e -> {
            logika.tekan(label);
            perbaruiLayar();
        });

        // Efek "membal" kecil saat ditekan
        btn.addEventFilter(MouseEvent.MOUSE_PRESSED, ev -> {
            ScaleTransition st = new ScaleTransition(Duration.millis(110), btn);
            st.setToX(0.93);
            st.setToY(0.93);
            st.setAutoReverse(true);
            st.setCycleCount(2);
            st.play();
        });
        return btn;
    }

    private String jenisTombol(String label) {
        switch (label) {
            case "C": return "hapus";
            case "=": return "sama";
            case "±": return "fungsi";
            case "+": case "-": case "×": case "÷": return "operator";
            default: return "angka";
        }
    }

    private void perbaruiLayar() {
        display.setText(logika.getLayar());
        ekspresi.setText(logika.getEkspresi().isEmpty() ? " " : logika.getEkspresi());
        display.getStyleClass().remove("layar-error");
        if (logika.isError()) {
            display.getStyleClass().add("layar-error");
        }
        FadeTransition ft = new FadeTransition(Duration.millis(220), display);
        ft.setFromValue(0.35);
        ft.setToValue(1);
        ft.play();
    }

    public static void main(String[] args) {
        launch(args);
    }
}
