/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Praktikum18052026;

/**
 *
 * @author USER
 */
public class PembayaranKartuKredit extends Pembayaran implements CetakStruk{
    private String nomorKartu;

    public PembayaranKartuKredit(String nomorKartu, double jumlahBayar, String idTransaksi) {
        super(jumlahBayar, idTransaksi);
        this.nomorKartu = nomorKartu;
    }

    public String getNomorKartu() {
        return nomorKartu;
    }

    public void setNomorKartu(String nomorKartu) {
        this.nomorKartu = nomorKartu;
    }
    
    @Override
    public void prosesPembayaran() {
        System.out.println("Pembayaran melalui kartu kredit :");
        System.out.println("E-Wallet: " + nomorKartu);
        System.out.println("ID Transaksi: " + idTransaksi);
        System.out.println("Jumlah Bayar: Rp"+jumlahBayar);
    }
    
    @Override
    public void cetakStruk() {
        System.out.println("\n---Bukti Pembayaran---");
        System.out.println("ID Transaksi ="+idTransaksi);
        System.out.println("Total Pembayaran = Rp. "+jumlahBayar);
        System.out.println("Pembayaran dilakukan secara cash");
    }
}
