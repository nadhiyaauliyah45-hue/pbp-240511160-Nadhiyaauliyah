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
import javafx.scene.layout.Region;
import javafx.scene.layout.StackPane;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;
import javafx.util.Duration;

public class MainApp extends Application {

    @Override
    public void start(Stage stage) {
        // Komponen
        Label badge = new Label("~ selamat datang ~");
        badge.getStyleClass().add("badge");

        Label judul = new Label("☕ Aplikasi Sapaan");
        judul.getStyleClass().add("judul");

        Label subjudul = new Label("secangkir sapa hangat untukmu");
        subjudul.getStyleClass().add("subjudul");

        Region garis = new Region();
        garis.getStyleClass().add("garis");

        Label labelNama = new Label("Masukkan nama Anda:");

        TextField inputNama = new TextField();
        inputNama.setPromptText("Contoh: Arka");
        inputNama.setMaxWidth(260);

        Button tombolSapa = new Button("Sapa!");

        Label hasil = new Label();
        hasil.getStyleClass().add("hasil");
        hasil.setMaxWidth(300);
        hasil.setMinHeight(48);

        Label footer = new Label("dibuat dengan JavaFX • brown pastel");
        footer.getStyleClass().add("footer");

        // Event handler (logika tidak berubah)
        tombolSapa.setOnAction(e -> {
            String nama = inputNama.getText().trim();
            hasil.getStyleClass().remove("hasil-error");
            if (nama.isEmpty()) {
                hasil.setText("Nama tidak boleh kosong!");
                hasil.getStyleClass().add("hasil-error");
            } else {
                hasil.setText("Halo, " + nama + "! Selamat datang di JavaFX.");
            }
            animasiMuncul(hasil);
        });

        // Efek "membal" kecil saat tombol ditekan
        tombolSapa.addEventFilter(javafx.scene.input.MouseEvent.MOUSE_PRESSED, ev -> {
            ScaleTransition st = new ScaleTransition(Duration.millis(120), tombolSapa);
            st.setToX(0.92);
            st.setToY(0.92);
            st.setAutoReverse(true);
            st.setCycleCount(2);
            st.play();
        });

        // Layout
        VBox card = new VBox(12, badge, judul, subjudul, garis, labelNama, inputNama, tombolSapa, hasil, footer);
        card.getStyleClass().add("card");
        card.setAlignment(Pos.CENTER);
        card.setMaxWidth(360);

        StackPane root = new StackPane(card);
        root.setPadding(new Insets(24));

        // Scene & Stage
        Scene scene = new Scene(root, 440, 520);
        scene.getStylesheets().add(getClass().getResource("style.css").toExternalForm());
        stage.setTitle("Halo JavaFX");
        stage.setScene(scene);
        stage.show();
    }

    private void animasiMuncul(Label node) {
        FadeTransition ft = new FadeTransition(Duration.millis(450), node);
        ft.setFromValue(0);
        ft.setToValue(1);
        ft.play();
    }

    public static void main(String[] args) {
        launch(args);
    }
}
