package praktikum2.soal3;

// Pada baris ini terjadi error karena nama class "Employee" tidak sesuai dengan nama file "Pegawai.java" dimana nama class harus sama persis dengan nama file
// public class Employee {
public class Pegawai {
    public String nama;
    
    // Pada baris ini terjadi error karena tipe data char hanya bisa satu karakter, lebih tepat menggunakan String
    // public char asal;
    public String asal;
    
    public String jabatan;
    public int umur;

    public String getNama() {
        return nama;
    }

    public String getAsal() {
        return asal;
    }

    // Pada baris ini terjadi eror karena method setJabatan tidak memiliki parameter String dan variabel 'j' tidak bisa disingkat
    // public void setJabatan() {
    //     this.jabatan = j;
    // }
    public void setJabatan(String jabatan) {
        this.jabatan = jabatan;
    }
}
