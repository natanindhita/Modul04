import java.util.Scanner;
class Pelanggan {
    private String noPelanggan;
    private String nama;
    private double saldo;
    private String pin;
    private int salah = 0;
    private boolean blokir = false;
    
    public Pelanggan(String noPelanggan, String nama, double saldo, String pin) {
        this.noPelanggan = noPelanggan;
        this.nama = nama;
        this.saldo = saldo;
        this.pin = pin;
    }
    
    public boolean login(String no, String inputPin) {
        if (blokir) {
            System.out.println("Akun diblokir!");
            return false;
        }
        if (!no.equals(noPelanggan)) {
            System.out.println("Nomor pelanggan salah!");
            return false;
        }
        if (inputPin.equals(pin)) {
            salah = 0;
            return true;
        } else {
            salah++;
            System.out.println("PIN salah ke-" + salah);
            if (salah == 3) {
                blokir = true;
                System.out.println("Akun diblokir!");
            }
            return false;
        }
    }
    
    public void topUp(double uang) {
        saldo += uang;
        System.out.println("Top up berhasil");
        System.out.println("Saldo: " + saldo);
    }
    
    public void beli(double total) {
        double cashback = 0;
        String kode = noPelanggan.substring(0, 2);
        if (kode.equals("38")) {
            if (total > 1000000) cashback = total * 0.05;
        } else if (kode.equals("56")) {
            if (total > 1000000) cashback = total * 0.07;
            else cashback = total * 0.02;
        } else if (kode.equals("74")) {
            if (total > 1000000) cashback = total * 0.10;
            else cashback = total * 0.05;
        }
        double bayar = total - cashback;
        if (saldo - bayar < 10000) {
            System.out.println("Transaksi gagal, saldo minimal 10000");
        } else {
            saldo = saldo - bayar + cashback;
            System.out.println("Pembelian berhasil");
            System.out.println("Total belanja: " + total);
            System.out.println("Cashback: " + cashback);
            System.out.println("Sisa saldo: " + saldo);
        }
    }
    
    public double getSaldo() {
        return saldo;
    }
    
    public boolean isBlokir() {
        return blokir;
    }
}