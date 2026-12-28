package praktikum2.soal3;

public class Soal3Main {
    public static void main(String[] args) {
        Pegawai p1 = new Pegawai();
        
        // Pada baris ini terjadi error karena kurang ;
        // p1.nama = "Roi"
        p1.nama = "Roi";
        // Pada baris ini perlu ditambahkan nilai umur karena variabel p1.umur belum diberi nilai
        p1.umur = 17;
        p1.asal = "Kingdom of Orvel";
        p1.setJabatan("Assasin");
        
        System.out.println("Nama Pegawai: " + p1.getNama());
        System.out.println("Asal: " + p1.getAsal());
        System.out.println("Jabatan: " + p1.jabatan);
        
        // Pada baris ini terjadi eror karena kurang string " tahun" pada output biar sesuai dengan format output
        // System.out.println("Umur: " + p1.umur);
        System.out.println("Umur: " + p1.umur + " tahun");
    }
}