package praktikum7.view;

import javafx.beans.property.ReadOnlyObjectWrapper;
import javafx.collections.FXCollections;
import javafx.geometry.Insets;
import javafx.scene.Node;
import javafx.scene.control.*;
import javafx.scene.layout.GridPane;
import javafx.scene.layout.HBox;
import javafx.scene.layout.Priority;
import javafx.scene.layout.VBox;

import java.sql.SQLException;
import java.util.List;
import java.util.function.Function;

/** Kerangka bersama: form di atas, tombol CRUD, lalu tabel. */
public abstract class FormTab<T> extends Tab {
    protected final TableView<T> tabel = new TableView<>();
    private final GridPane form = new GridPane();
    private int baris = 0;

    protected FormTab(String judul) {
        super(judul);
        form.setHgap(10);
        form.setVgap(10);

        Button add = new Button("Add");
        Button edit = new Button("Edit");
        Button delete = new Button("Delete");
        Button clear = new Button("Clear");

        add.setOnAction(e -> jalankan(this::tambah));
        edit.setOnAction(e -> {
            if (adaPilihan()) jalankan(this::ubah);
        });
        delete.setOnAction(e -> {
            if (!adaPilihan()) return;
            Alert tanya = new Alert(Alert.AlertType.CONFIRMATION, "Hapus data yang dipilih?");
            if (tanya.showAndWait().orElse(ButtonType.CANCEL) == ButtonType.OK) jalankan(this::hapus);
        });
        clear.setOnAction(e -> bersihkan());

        tabel.getSelectionModel().selectedItemProperty().addListener((obs, lama, baru) -> {
            if (baru != null) isiForm(baru);
        });

        VBox isi = new VBox(12, form, new HBox(10, add, edit, delete, clear), tabel);
        isi.setPadding(new Insets(15));
        VBox.setVgrow(tabel, Priority.ALWAYS);
        setContent(isi);
    }

    protected void tambahInput(String label, Node input) {
        form.addRow(baris++, new Label(label), input);
    }

    protected void tambahKolom(String judul, Function<T, Object> nilai) {
        TableColumn<T, Object> kolom = new TableColumn<>(judul);
        kolom.setCellValueFactory(data -> new ReadOnlyObjectWrapper<>(nilai.apply(data.getValue())));
        kolom.setPrefWidth(110);
        tabel.getColumns().add(kolom);
    }

    public void muatData() {
        try {
            muatPilihan();
            tabel.setItems(FXCollections.observableArrayList(ambilData()));
        } catch (SQLException e) {
            pesan("Gagal memuat data: " + e.getMessage());
        }
    }

    private interface Aksi {
        void run() throws SQLException;
    }

    private void jalankan(Aksi aksi) {
        try {
            aksi.run();
            bersihkan();
            muatData();
        } catch (NumberFormatException e) {
            pesan("Harga, stok, dan jumlah harus berupa angka.");
        } catch (IllegalArgumentException e) {
            pesan(e.getMessage());
        } catch (java.sql.SQLIntegrityConstraintViolationException e) {
            pesan("Data ini masih dipakai di Data Penjualan, atau isiannya tidak valid.");
        } catch (SQLException e) {
            pesan("Kesalahan database: " + e.getMessage());
        }
    }

    private boolean adaPilihan() {
        if (terpilih() != null) return true;
        pesan("Pilih dulu data di tabel.");
        return false;
    }

    protected T terpilih() {
        return tabel.getSelectionModel().getSelectedItem();
    }

    protected String wajib(TextField field, String nama) {
        String teks = field.getText().trim();
        if (teks.isEmpty()) throw new IllegalArgumentException(nama + " tidak boleh kosong.");
        return teks;
    }

    private void pesan(String teks) {
        new Alert(Alert.AlertType.WARNING, teks).showAndWait();
    }

    private void bersihkan() {
        tabel.getSelectionModel().clearSelection();
        kosongkanForm();
    }

    protected void muatPilihan() throws SQLException {
    }

    protected abstract List<T> ambilData() throws SQLException;
    protected abstract void tambah() throws SQLException;
    protected abstract void ubah() throws SQLException;
    protected abstract void hapus() throws SQLException;
    protected abstract void isiForm(T data);
    protected abstract void kosongkanForm();
}
