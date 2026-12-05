package pertemuan_04_function_parameter;

import java.util.Locale;
import java.util.Scanner;

// ============================================================
// Kumpulan FUNCTION (method static) dengan berbagai parameter.
// Konsep: return value, parameter, overloading, varargs,
//         pass-by-value pada tipe primitif vs reference object.
// ============================================================
public class ShopFunctions {

    private static final Scanner SC = new Scanner(System.in);

    // ---------- Fungsi data ----------
    public static Product[] initProducts() {
        return new Product[] {
            new Product(1, "Jersey Timnas Indonesia Home 2025", "Jersey", 450000, 20),
            new Product(2, "Jersey Persija Jakarta Home 2024", "Jersey", 420000, 12),
            new Product(3, "Jersey Real Madrid Away 2023", "Jersey", 480000, 9),
            new Product(4, "Bola Futsal Molten", "Perlengkapan", 350000, 15),
            new Product(5, "Raket Badminton Yonex", "Perlengkapan", 650000, 8),
            new Product(6, "Sepatu Futsal Specs", "Sepatu", 520000, 10),
            new Product(7, "Sepatu Lari Nike Pegasus", "Sepatu", 1450000, 6)
        };
    }

    public static Product findProductById(Product[] list, int id) {
        for (Product p : list) {
            if (p.id == id) return p;
        }
        return null;
    }

    // ---------- Fungsi tampilan ----------
    public static void displayProduct(Product p) {
        System.out.println(String.format("[%d] %-34s %-13s %14s | stok %d",
                p.id, p.name, p.category, rupiah(p.price), p.stock));
    }

    public static void displayAll(Product[] list) {
        System.out.println("---------------- DAFTAR PRODUK ----------------");
        for (Product p : list) displayProduct(p);
    }

    // ---------- OVERLOADING: nama sama, parameter berbeda ----------
    public static double calculateTotal(double price, int qty) {
        return price * qty;
    }

    public static double calculateTotal(double price, int qty, double discountPercent) {
        return price * qty * (1 - discountPercent / 100);
    }

    public static double calculateTotal(Product p, int qty) {
        return calculateTotal(p.price, qty);
    }

    // ---------- Parameter object (reference): perubahan terlihat di luar ----------
    public static boolean reduceStock(Product p, int qty) {
        if (qty <= 0 || qty > p.stock) return false;
        p.stock -= qty;
        return true;
    }

    public static void changePriceByReference(Product p, double newPrice) {
        p.price = newPrice;          // object asli berubah
    }

    // ---------- Parameter primitif (pass-by-value): TIDAK mengubah aslinya ----------
    public static void tryChangePriceByValue(double price) {
        price = 1;                   // hanya mengubah salinan lokal
    }

    // ---------- VARARGS: jumlah parameter bebas ----------
    public static double sumPrices(double... prices) {
        double sum = 0;
        for (double x : prices) sum += x;
        return sum;
    }

    // ---------- Helper input / format ----------
    public static String rupiah(double value) {
        return String.format(Locale.forLanguageTag("id-ID"), "Rp %,.0f", value);
    }

    public static int readInt(String prompt) {
        System.out.print(prompt);
        while (!SC.hasNextInt()) {
            SC.next();
            System.out.print("Input harus angka! " + prompt);
        }
        return SC.nextInt();
    }
}
