import java.util.Scanner;

public class Latihan1 {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        double realisasi, kehadiran, tugas, uts, uas;
        double b_kehadiran, b_tugas, b_uts, b_uas, total;

        // INPUT
        System.out.print("Masukkan Realisasi: ");
        realisasi = input.nextDouble();

        System.out.print("Masukkan Kehadiran: ");
        kehadiran = input.nextDouble();

        System.out.print("Masukkan Nilai Tugas: ");
        tugas = input.nextDouble();

        System.out.print("Masukkan Nilai UTS: ");
        uts = input.nextDouble();

        System.out.print("Masukkan Nilai UAS: ");
        uas = input.nextDouble();

        // PROSES
        b_kehadiran = kehadiran / realisasi * 10;
        b_tugas = tugas * 20 / 100;
        b_uts = uts * 30 / 100;
        b_uas = uas * 40 / 100;

        total = b_kehadiran + b_tugas + b_uts + b_uas;

        // OUTPUT
        System.out.println("Total Nilai: " + total);
    }
}