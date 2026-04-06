import java.util.Scanner;

public class Latihan2 {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        double makan, transport, belanja, total;

        // INPUT
        System.out.print("Masukkan Makan: ");
        makan = input.nextDouble();

        System.out.print("Masukkan Transport: ");
        transport = input.nextDouble();

        System.out.print("Masukkan Belanja: ");
        belanja = input.nextDouble();

        // PROSES
        total = makan + transport + belanja;

        double pMakan = makan / total * 100;
        double pTransport = transport / total * 100;
        double pBelanja = belanja / total * 100;

        // OUTPUT
        System.out.println("\n=== HASIL ===");
        System.out.println("Total Pengeluaran: " + total);
        System.out.println("Persentase Makan: " + pMakan + "%");
        System.out.println("Persentase Transport: " + pTransport + "%");
        System.out.println("Persentase Belanja: " + pBelanja + "%");
    }
}
