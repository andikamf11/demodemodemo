package Tugas1;
import java.util.Scanner;

public class NotaRestoran {
    // Atribut
    String namaPelanggan;
    String namaMenu;
    int harga;
    int jumlah;

    // Method untuk menghitung total harga
    int hitungTotal() {
        return harga * jumlah;
    }

    // Method untuk menampilkan nota
    void cetakNota() {
                System.out.println("=== NOTA PEMESANAN ===");
                System.out.println("Nama Pelanggan : " + namaPelanggan);
                System.out.println("Menu           : " + namaMenu);
                System.out.println("Harga Satuan   : Rp " + harga);
                System.out.println("Jumlah Pesanan : " + jumlah);
                System.out.println("--------------------------");
                System.out.println("Total Bayar    : Rp " + hitungTotal());
            }

    // Main Program
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        NotaRestoran nota = new NotaRestoran();

        System.out.print("Masukkan nama pelanggan: ");
        nota.namaPelanggan = input.nextLine();
        System.out.print("Masukkan nama menu: ");
        nota.namaMenu = input.nextLine();
        System.out.print("Masukkan harga menu: ");
        nota.harga = input.nextInt();
        System.out.print("Masukkan jumlah pesanan: ");
        nota.jumlah = input.nextInt();


        // Menggunakan method cetak nota
        nota.cetakNota();
    }
}
