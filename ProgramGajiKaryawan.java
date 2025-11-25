import java.util.Scanner;
import java.text.DecimalFormat;

public class ProgramGajiKaryawan {

    public static void main(String[] args) {
        // Objek Scanner untuk menerima input dari pengguna
        Scanner scanner = new Scanner(System.in);
        // Objek DecimalFormat untuk memformat output angka menjadi format mata uang
        // Menggunakan "###,###.##" untuk pemisah ribuan
        DecimalFormat formatter = new DecimalFormat("###,###,##0");

        // Variabel untuk menyimpan data input dan hasil perhitungan
        String golongan;
        int jamLembur = 0;
        long gajiPokok = 0; // Menggunakan long untuk menampung nilai gaji besar
        double persenLembur = 0.0;
        double gajiLembur = 0.0;
        double totalPenghasilan = 0.0;

        System.out.println("--- Program Perhitungan Gaji Karyawan ---");

        // 1. Input Golongan Karyawan
        System.out.print("Masukkan Golongan Karyawan (A/B/C): ");
        golongan = scanner.nextLine().toUpperCase(); // Input diubah menjadi huruf besar

        // 2. Input Jumlah Jam Lembur
        System.out.print("Masukkan Jumlah Jam Lembur: ");
        // Memastikan input adalah angka
        try {
            jamLembur = scanner.nextInt();
        } catch (java.util.InputMismatchException e) {
            System.out.println("Input jam lembur tidak valid. Harap masukkan angka.");
            return; // Keluar dari program jika input tidak valid
        }
        
        System.out.println("\n-----------------------------------------");

        // 3. Menentukan Gaji Pokok berdasarkan Golongan (Menggunakan if-else if-else)
        if (golongan.equals("A")) {
            gajiPokok = 5000000;
        } else if (golongan.equals("B")) {
            gajiPokok = 6500000;
        } else if (golongan.equals("C")) {
            gajiPokok = 9500000;
        } else {
            System.out.println("Golongan '" + golongan + "' tidak valid.");
            return; // Keluar dari program
        }

        // 4. Menentukan Persentase Gaji Lembur berdasarkan Jam Lembur (Menggunakan if-else if-else)
        if (jamLembur == 1) {
            persenLembur = 0.30;  // 30%
        } else if (jamLembur == 2) {
            persenLembur = 0.32;  // 32%
        } else if (jamLembur == 3) {
            persenLembur = 0.34;  // 34%
        } else if (jamLembur == 4) {
            persenLembur = 0.36;  // 36%
        } else if (jamLembur >= 5) {
            persenLembur = 0.38;  // 38%
        } else {
            // Jika jam lembur 0 atau negatif, persentase tetap 0.0
            persenLembur = 0.0;
        }

        // 5. Menghitung Gaji Lembur (Operator Perkalian)
        gajiLembur = gajiPokok * persenLembur;

        // 6. Menghitung Total Penghasilan (Operator Penambahan)
        totalPenghasilan = gajiPokok + gajiLembur;

        // 7. Output Hasil Perhitungan

        System.out.println("--- Rincian Penghasilan ---");
        System.out.println("Golongan Karyawan: " + golongan);
        System.out.println("Jam Lembur: " + jamLembur + " Jam");
        System.out.println("Gaji Pokok: Rp. " + formatter.format(gajiPokok));
        System.out.println("Persentase Lembur: " + (int)(persenLembur * 100) + "%");
        System.out.println("Gaji Lembur: Rp. " + formatter.format(gajiLembur));
        System.out.println("---------------------------");
        System.out.println("**Total Penghasilan: Rp. " + formatter.format(totalPenghasilan) + "**");

        scanner.close(); // Tutup objek Scanner
    }
}
