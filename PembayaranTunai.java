/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Praktikum18052026;

/**
 *
 * @author USER
 */
public class PembayaranTunai extends Pembayaran implements CetakStruk {    
    private double uang;

    public PembayaranTunai(double uang, double jumlahBayar, String idTransaksi) {
        super(jumlahBayar, idTransaksi);
        this.uang = uang;
    }

    public double getUang() {
        return uang;
    }

    public void setUang(double uang) {
        this.uang = uang;
    }

    @Override
    public void prosesPembayaran() {
        System.out.println("Pembayaran melalui E-Wallet :");
        System.out.println("ID Transaksi: " + idTransaksi);
        System.out.println("Jumlah Bayar: Rp."+jumlahBayar);
        System.out.println("Jumlah uang : Rp."+uang);
        if(uang>=jumlahBayar){
            double kembalian = uang-jumlahBayar;
            System.out.println("Pembayaran Berhasil!!!");
            System.out.println("Uang kembalian = Rp. "+kembalian);
        }else {
            double kekurangan = jumlahBayar-uang;
            System.out.println("Pembayaran Gagal, Uang anda kurang!!!");
            System.out.println("kekurangan sebesar = Rp. "+kekurangan);
        }
        }
    // tambahkan override cetak struk ke pembayaran lainnya
    @Override
    public void cetakStruk() {
        System.out.println("\n---Bukti Pembayaran---");
        System.out.println("ID Transaksi ="+idTransaksi);
        System.out.println("Total Pembayaran = Rp. "+jumlahBayar);
        System.out.println("Pembayaran dilakukan secara cash");
    }
        
}