/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Praktikum18052026;

/**
 *
 * @author USER
 */
public class PembayaranEWallet extends Pembayaran implements CetakStruk{
    private String namaEWallet;

    public PembayaranEWallet(String namaEWallet, double jumlahBayar, String idTransaksi) {
        super(jumlahBayar, idTransaksi);
        this.namaEWallet = namaEWallet;
    }

    public String getNamaEWalet() {
        return namaEWallet;
    }

    public void setNamaEWalet(String namaEWalet) {
        this.namaEWallet = namaEWalet;
    }
    
    @Override
    public void prosesPembayaran() {
        System.out.println("Pembayaran melalui E-Wallet :");
        System.out.println("E-Wallet: " + namaEWallet);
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
