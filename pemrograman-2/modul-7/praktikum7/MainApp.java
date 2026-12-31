package praktikum7;

import javafx.application.Application;
import javafx.scene.Scene;
import javafx.scene.control.Tab;
import javafx.scene.control.TabPane;
import javafx.stage.Stage;
import praktikum7.view.BukuTab;
import praktikum7.view.PelangganTab;
import praktikum7.view.PenjualanTab;

public class MainApp extends Application {
    @Override
    public void start(Stage stage) {
        PelangganTab pelanggan = new PelangganTab();
        BukuTab buku = new BukuTab();
        PenjualanTab penjualan = new PenjualanTab();

        TabPane tabPane = new TabPane(pelanggan, buku, penjualan);
        tabPane.setTabClosingPolicy(TabPane.TabClosingPolicy.UNAVAILABLE);

        // Muat ulang data setiap kali tab dibuka
        tabPane.getSelectionModel().selectedItemProperty().addListener((obs, lama, baru) -> {
            if (baru == pelanggan) pelanggan.muatData();
            if (baru == buku) buku.muatData();
            if (baru == penjualan) penjualan.muatData();
        });
        pelanggan.muatData();

        stage.setTitle("Praktikum 7 - Toko Buku");
        stage.setScene(new Scene(tabPane, 800, 600));
        stage.show();
    }

    public static void main(String[] args) {
        launch(args);
    }
}
