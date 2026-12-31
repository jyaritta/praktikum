package soal2;

import java.util.HashMap;
import java.util.LinkedList;
import java.util.Scanner;

public class main2 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        HashMap<Integer, String> bulanMap = new HashMap<>();
        bulanMap.put(1, "Januari");
        bulanMap.put(2, "Februari");
        bulanMap.put(3, "Maret");
        bulanMap.put(4, "April");
        bulanMap.put(5, "Mei");
        bulanMap.put(6, "Juni");
        bulanMap.put(7, "Juli");
        bulanMap.put(8, "Agustus");
        bulanMap.put(9, "September");
        bulanMap.put(10, "Oktober");
        bulanMap.put(11, "November");
        bulanMap.put(12, "Desember");

        LinkedList<Negara> listNegara = new LinkedList<>();

        int jumlahNegara = scanner.nextInt();
        scanner.nextLine();

        for (int i = 0; i < jumlahNegara; i++) {
            String nama = scanner.nextLine();
            String jenisKepemimpinan = scanner.nextLine();
            String namaPemimpin = scanner.nextLine();

            if (jenisKepemimpinan.equalsIgnoreCase("monarki")) {
                listNegara.add(new Negara(nama, jenisKepemimpinan, namaPemimpin));
            } else {
                int tanggal = scanner.nextInt();
                int bulan = scanner.nextInt();
                int tahun = scanner.nextInt();
                scanner.nextLine();

                listNegara.add(new Negara(nama, jenisKepemimpinan, namaPemimpin, tanggal, bulan, tahun));
            }
        }

        System.out.println();

        for (Negara n : listNegara) {
            String gelar = "";
            if (n.getJenisKepemimpinan().equalsIgnoreCase("monarki")) {
                gelar = "Raja";
            } else if (n.getJenisKepemimpinan().equalsIgnoreCase("presiden")) {
                gelar = "Presiden";
            } else if (n.getJenisKepemimpinan().equalsIgnoreCase("perdana menteri")) {
                gelar = "Perdana Menteri";
            } else {
                gelar = n.getJenisKepemimpinan();
            }

            System.out.println("Negara " + n.getNama() + " mempunyai " + gelar + " bernama " + n.getNamaPemimpin());

            if (!n.getJenisKepemimpinan().equalsIgnoreCase("monarki")) {
                String namaBulan = bulanMap.get(n.getBulanKemerdekaan());
                System.out.println("Deklarasi Kemerdekaan pada Tanggal " + n.getTanggalKemerdekaan() + " " + namaBulan + " " + n.getTahunKemerdekaan());
            }

            System.out.println();
        }

        scanner.close();
    }
}