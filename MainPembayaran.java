/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Praktikum18052026;

import java.util.Scanner;

/**
 *
 * @author USER
 */
public class MainPembayaran {
    public static void main(String[] args) {
        
        Scanner scanner = new Scanner(System.in);
        //Deklarasi variabel objek dengan inisialisasi nilai awal null
        Pembayaran pembayaran =null;
        
        System.out.println("-----Sistem Pembayaran Toko online-----");
        System.out.println("Masukan Id Transaksi = ");
        String id = scanner.nextLine();
        
        System.out.println("Masukan Jumlah Bayar = ");
        double jumlah = scanner.nextDouble();
        
        System.out.println("Pilih metode pembayaran");
        System.out.println("1. Transfer Bank");
        System.out.println("2. Kartu Kredit");
        System.out.println("3. E-Wallet");
        System.out.println("Pilihan metode pembayaran Anda (1/2/3/4) = ");
        int pilihan=scanner.nextInt();
        scanner.nextLine(); //buffer clear
        
        switch (pilihan){
            case 1 : System.out.println("Metode Transfer Bank");
                     System.out.println("Masukan nama bank tujuan = ");
                     String bank=scanner.nextLine();
                     pembayaran = new PembayaranTransfer(bank,jumlah,id);
                     break;
                     
            case 2 : System.out.println("Metode kartu kredit");
                     System.out.println("Masukan nomor kartu = ");
                     String kredit=scanner.nextLine();
                     pembayaran = new PembayaranKartuKredit(kredit,jumlah,id);
                     break;
                     
            case 3 : System.out.println("Metode E-Wallet");
                     System.out.println("Masukan nama E-Wallet = ");
                     String ewallet=scanner.nextLine();
                     pembayaran = new PembayaranEWallet(ewallet,jumlah,id);
                     break;
                     
            case 4 : System.out.println("Metode Pembayaran Tunai = ");
                     double uang = scanner.nextDouble();
                     pembayaran = new PembayaranTunai(uang,jumlah,id);
                     //cetak.CetakStruk();
                     break;
        }
        
        System.out.println("\n===Konfirmasi Bukti Pembayaran===");
        pembayaran.prosesPembayaran();
    }
}
