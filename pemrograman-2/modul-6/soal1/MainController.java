package soal1;

import java.net.URL;
import java.util.ResourceBundle;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.cell.PropertyValueFactory;

public class MainController implements Initializable {

    @FXML
    private TableView<Mahasiswa> tableMahasiswa;

    @FXML
    private TableColumn<Mahasiswa, String> colNim;

    @FXML
    private TableColumn<Mahasiswa, String> colNama;

    @Override
    public void initialize(URL location, ResourceBundle resources) {

        colNim.setCellValueFactory(new PropertyValueFactory<>("nim"));
        colNama.setCellValueFactory(new PropertyValueFactory<>("nama"));

        ObservableList<Mahasiswa> listMahasiswa = FXCollections.observableArrayList(
            new Mahasiswa(1, "John Yakuza", "1987"),
            new Mahasiswa(2, "Jane Doe", "6666"),
            new Mahasiswa(3, "Maharita", "6767"),
            new Mahasiswa(4, "Seno Marseno", "3136"),
            new Mahasiswa(5, "Titiara", "0607"),
            new Mahasiswa(6, "Bryan Senpai", "0609"),
            new Mahasiswa(7, "Septikan", "9926"),
            new Mahasiswa(8, "Mahajaya", "5417"),
            new Mahasiswa(9, "Sabit Surabaya", "8866"),
            new Mahasiswa(10, "Shine Shune", "6688")
        );

        tableMahasiswa.setItems(listMahasiswa);
    }
}