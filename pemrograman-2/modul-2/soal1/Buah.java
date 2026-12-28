package praktikum2.soal1;

public class Buah{
	private String namaBuah;
	private double berat;
	private double harga;
	private double jumlahBeli;
	
	public Buah(String namaBuah, double berat, double harga, double jumlahBeli) {
		this.namaBuah = namaBuah;
		this.berat = berat;
		this.harga = harga;
		this.jumlahBeli = jumlahBeli;
	}
	
	public void tampilkanInfo() {
		double hargaAwal = (jumlahBeli / berat) * harga;
		double totalDiskon = 0;
		
		int kelipatan4kg = (int) (jumlahBeli / 4.0);
		
		for(int i = 1; i <= kelipatan4kg; i++) {
			double harga4kg = (4.0 / berat) * harga;
			totalDiskon += 0.02 * harga4kg;
		}
		
		double hargaDiskon = hargaAwal - totalDiskon;
		
		System.out.println("Nama Buah: " + namaBuah);
        System.out.println("Berat: " + berat);
        System.out.println("Harga: " + harga);
        System.out.println("Jumlah Beli: " + jumlahBeli + "kg");
        System.out.println("Harga Sebelum Diskon: Rp" + hargaAwal);
        System.out.println("Total Diskon: Rp" + totalDiskon);
        System.out.println("Harga Setelah Diskon: Rp" + hargaAwal);
        System.out.println();
	}
}