import java.util.Scanner;
public class Main {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.println("SWALAYAN TINY !");

        System.out.print("nama: ");
        String nama = input.nextLine();

        System.out.print("nomor pelanggan (10 digit): ");
        String no = input.nextLine();

        System.out.print("saldo: ");
        double saldo = input.nextDouble();

        System.out.print("PIN: ");
        String pin = input.next();

        Pelanggan p = new Pelanggan(no, nama, saldo, pin);
        int pilih;

        do {
            System.out.println("1. top up");
            System.out.println("2. pembelian");
            System.out.println("3. cek saldo");
            System.out.println("4. keluar");
            System.out.print("pilih: ");
            pilih = input.nextInt();
            
            if (p.isBlokir()) {
                System.out.println("akun sudah diblokir!");
                break;
            }
            
            System.out.print("masukkan no pelanggan: ");
            String noInput = input.next();
            
            System.out.print("masukkan PIN: ");
            String pinInput = input.next();
            
            if (!p.login(noInput, pinInput)) continue;
            
            if (pilih == 1) {
                System.out.print("jumlah top up: ");
                double uang = input.nextDouble();
                p.topUp(uang);
            } else if (pilih == 2) {
                System.out.print("total: ");
                double total = input.nextDouble();
                p.beli(total);
            } else if (pilih == 3) {
                System.out.println("saldo: " + p.getSaldo());
            } else if (pilih == 4) {
                System.out.println("terimakasih!");
            } else {
                System.out.println("pilihan salah!");
            }
        } while (pilih != 4);
        
        input.close();
    }
}