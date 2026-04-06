public class Latihan3 {
    public static void main(String[] args) {

        // DATA
        double makan = 35000;
        double transport = 20000;
        double belanja = 45000;

        double total, diskon, bayar;

        // PROSES
        total = makan + transport + belanja;
        diskon = total * 10 / 100;
        bayar = total - diskon;

        // OUTPUT
        System.out.println("=== HASIL ===");
        System.out.println("Total Sebelum Diskon: " + total);
        System.out.println("Diskon (10%): " + diskon);
        System.out.println("Total Setelah Diskon: " + bayar);
    }
}