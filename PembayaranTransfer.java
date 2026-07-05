/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Praktikum18052026;

/**
 *
 * @author USER
 */
public class PembayaranTransfer extends Pembayaran implements CetakStruk {
    private String namaBank;

    public PembayaranTransfer(String namaBank, double jumlahBayar, String idTransaksi) {
        super(jumlahBayar, idTransaksi);
        this.namaBank = namaBank;
    }

    public String getNamaBank() {
        return namaBank;
    }

    public void setNamaBank(String namaBank) {
        this.namaBank = namaBank;
    }
    
    @Override
    public void prosesPembayaran() {
        System.out.println("Pembayaran melalui Transfer :");
        System.out.println("E-Wallet: " + namaBank);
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
