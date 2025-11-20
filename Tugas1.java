
import java.util.Scanner;

public class Tugas1 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int[][] survey = new int[10][6];  // 10 responden, 6 pertanyaan

        System.out.println("=== INPUT DATA SURVEI KEPUASAN PELANGGAN ===");

        // a. Menyimpan hasil survey
        for (int b = 0; b < survey.length; b++) {
            System.out.println("\nResponden ke-" + (b + 1));

            for (int k = 0; k < survey[b].length; k++) {
                while (true) {
                    System.out.print("Nilai pertanyaan " + (k + 1) + " (1-5): ");
                    int nilai = sc.nextInt();

                    if (nilai >= 1 && nilai <= 5) {
                        survey[b][k] = nilai;
                        break;
                    } else {
                        System.out.println("Nilai harus 1-5! Ulangi input.");
                    }
                }
            }
        }

        System.out.println("\n============================================");

        // b. Rata-rata setiap responden
        System.out.println("\nRata-rata nilai setiap responden:");
        for (int b = 0; b < 10; b++) {
            double total = 0;
            for (int k = 0; k < 6; k++) {
                total += survey[b][k];
            }
            System.out.println("Responden " + (b + 1) + ": " + (total / 6));
        }

        // c. Rata-rata tiap pertanyaan
        System.out.println("\nRata-rata nilai setiap pertanyaan:");
        for (int k = 0; k < 6; k++) {
            double total = 0;
            for (int b = 0; b < 10; b++) {
                total += survey[b][k];
            }
            System.out.println("Pertanyaan " + (k + 1) + ": " + (total / 10));
        }

        // d. Rata-rata keseluruhan
        double totalSemua = 0;
        int jumlahData = 10 * 6;

        for (int b = 0; b < 10; b++) {
            for (int k = 0; k < 6; k++) {
                totalSemua += survey[b][k];
            }
        }

        System.out.println("\nRata-rata keseluruhan survei: " + (totalSemua / jumlahData));
        System.out.println("============================================");
    }
}
