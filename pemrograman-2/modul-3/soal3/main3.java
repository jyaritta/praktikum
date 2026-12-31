package soal3;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.Scanner;

public class main3 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        
        ArrayList<Mahasiswa> listMahasiswa = new ArrayList<>();

        while (true) {
            System.out.println("Menu:");
            System.out.println("1. Tambah Mahasiswa");
            System.out.println("2. Hapus Mahasiswa berdasarkan NIM");
            System.out.println("3. Cari Mahasiswa berdasarkan NIM");
            System.out.println("4. Tampilkan Daftar Mahasiswa");
            System.out.println("0. Keluar");
            System.out.print("Pilihan: ");

            int pilihan = scanner.nextInt();
            scanner.nextLine();

            if (pilihan == 1) {
                System.out.print("Masukkan Nama Mahasiswa: ");
                String nama = scanner.nextLine();
                System.out.print("Masukkan NIM Mahasiswa (harus unik): ");
                String nim = scanner.nextLine();

                listMahasiswa.add(new Mahasiswa(nama, nim));
                System.out.println("Mahasiswa " + nama + " ditambahkan.");
            } else if (pilihan == 2) {
                System.out.print("Masukkan NIM Mahasiswa yang akan dihapus: ");
                String nimHapus = scanner.nextLine();
                boolean ditemukan = false;
                for (int i = 0; i < listMahasiswa.size(); i++) {
                    if (listMahasiswa.get(i).getNim().equals(nimHapus)) {
                        listMahasiswa.remove(i);
                        ditemukan = true;
                        break;
                    }
                }

                if (ditemukan) {
                    System.out.println("Mahasiswa dengan NIM " + nimHapus + " dihapus.");
                } else {
                    System.out.println("Mahasiswa dengan NIM " + nimHapus + " tidak ditemukan.");
                }

            } else if (pilihan == 3) {
                System.out.print("Masukkan NIM Mahasiswa: ");
                String nimCari = scanner.nextLine();

                HashMap<String, Mahasiswa> mapMahasiswa = new HashMap<>();
                for (Mahasiswa m : listMahasiswa) {
                    mapMahasiswa.put(m.getNim(), m);
                }
                Mahasiswa m = mapMahasiswa.get(nimCari);
                if (m != null) {
                    System.out.println("NIM: " + m.getNim() + ", Nama: " + m.getNama());
                } else {
                    System.out.println("Mahasiswa dengan NIM " + nimCari + " tidak ditemukan.");
                }
            } else if (pilihan == 4) {
                System.out.println("Daftar Mahasiswa:");
                for (Mahasiswa m : listMahasiswa) {
                    System.out.println("NIM: " + m.getNim() + ", Nama: " + m.getNama());
                }
            } else if (pilihan == 0) {
                listMahasiswa.clear();
                System.out.println("Terima kasih!");
                break;
            }
        }
        scanner.close();
    }
}