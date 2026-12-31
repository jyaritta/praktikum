package soal1;

import java.util.LinkedList;
import java.util.Scanner;

public class main1 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        
        int jumlahDadu = scanner.nextInt();
        LinkedList<Dadu> listDadu = new LinkedList<>();

        for (int i = 0; i < jumlahDadu; i++) {
            listDadu.add(new Dadu());
        }

        int totalNilai = 0;
        for (int i = 0; i < listDadu.size(); i++) {
            int nilai = listDadu.get(i).getNilai();
            totalNilai += nilai;
            System.out.println("Dadu ke-" + (i + 1) + " bernilai " + nilai);
        }

        System.out.println("Total nilai dadu keseluruhan " + totalNilai);
        
        scanner.close();
    }
}