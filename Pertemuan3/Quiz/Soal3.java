package Pertemuan3.Quiz;
import java.util.Scanner;

public class Soal3 {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        double total, diskon, bayar;

        System.out.print("Masukkan jumlah pembelian: Rp ");
        total = input.nextDouble();

        if (total >= 500000) {
            diskon = total * 0.10;
        } else if (total >= 250000) {
            diskon = total * 0.05;
        } else {
            diskon = 0;
        }

        bayar = total - diskon;

        System.out.println("\n===== STRUK PEMBELIAN =====");
        System.out.println("Total Pembelian : Rp " + total);
        System.out.println("Diskon          : Rp " + diskon);
        System.out.println("Total Bayar     : Rp " + bayar);

        input.close();
    }
}