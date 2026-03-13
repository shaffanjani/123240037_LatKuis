/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package kopikita;
import java.util.ArrayList;
import java.util.Scanner;

/**
 *
 * @author acer
 */
public class KopiKita {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args)
        throws DataPesananTidakValidException {
    Scanner input = new Scanner(System.in);
    ArrayList<pelanggan> daftarPelanggan = new ArrayList<>();
    ArrayList<pesananKopi> daftarPesanan = new ArrayList<>();
    int pilihan;
    do {
    System.out.println("=== SISTEM PESANAN KOPI - Kopi Kita ===");
    System.out.println("1. Tambah Pesanan");
    System.out.println("2. Keluar");
    System.out.print("Pilih menu: ");
    pilihan = input.nextInt();
    input.nextLine();
    if (pilihan == 1) {
    try {
    System.out.println("--- Data Pelanggan ---");
    System.out.print("Nama : ");
    String nama = input.nextLine();
    System.out.print("Nomor Meja : ");
    String meja = input.nextLine();
    if (!meja.matches("[0-9]+")) {
    throw new DataPesananTidakValidException(
    "Nomor Meja hanya boleh berisi angka!");
    }
    pelanggan pelanggan = new pelanggan(nama, meja);
    daftarPelanggan.add(pelanggan);
    System.out.println("--- Data Pesanan ---");
    System.out.print("Harga Dasar : ");
    double hargaDasar = input.nextDouble();
    input.nextLine();
    System.out.print("Jenis Paket (1. Reguler / 2. Spesial) : ");
    int jenis = input.nextInt();
    input.nextLine();
    pesananKopi kopi;
    if (jenis == 1) {
    kopi = new kopiReguler(hargaDasar);
    } else {
    kopi = new kopiSpesial(hargaDasar);
    }
    pesananKopi.add(kopi);
    System.out.println("[OK] Pesanan berhasil ditambahkan!");
    } catch (DataPesananTidakValidException e) {
    System.out.println("[ERROR] " + e.getMessage());
    }
    }
    } while (pilihan != 2);

    System.out.println("=========== REKAP PESANAN ===========");
    for (int i = 0; i < daftarPelanggan.size(); i++) {
    pelanggan p = daftarPelanggan.get(i);
    pesananKopi k = daftarPesanan.get(i);
    System.out.println("Pelanggan : " + p.getNama());
    System.out.println("Pesanan : " + k.getNamaKopi());
    System.out.println("Total : Rp " + String.format("%,.0f", k.hitungTotalBiaya()));
    if (k instanceof kopiSpesial) {
    System.out.println("Refill : Gratis Refill Sekali Kopi Kita");
    } else {
    System.out.println("Refill : -");
    }
    System.out.println("-------------------------------------");
    }
    System.out.println("=====================================");
    input.close();
        }
}
