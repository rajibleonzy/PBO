package Pertemuan3.Projek;
import java.util.Scanner;

class Product {
    String name;
    String category;
    double price;
    int stock;

    Product(String name, String category, double price, int stock) {
        this.name = name;
        this.category = category;
        this.price = price;
        this.stock = stock;
    }
}

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        Product[] products = {
            new Product("Jersey Timnas Indonesia Home 2025", "Jersey", 450000, 20),
            new Product("Jersey Persija Jakarta Home 2024", "Jersey", 420000, 12),
            new Product("Bola Futsal Molten", "Perlengkapan", 350000, 15),
            new Product("Raket Badminton Yonex", "Perlengkapan", 650000, 8),
            new Product("Sepatu Futsal Specs", "Sepatu", 520000, 10)
        };

        int choice;
        do {
            System.out.println("\n===== TOKO OLAHRAGA =====");
            System.out.println("1. Lihat produk");
            System.out.println("2. Beli produk");
            System.out.println("3. Tambah stok");
            System.out.println("0. Keluar");
            System.out.print("Pilih: ");
            choice = sc.nextInt();

            switch (choice) {
                case 1:
                    // FOR loop: tampilkan semua produk
                    for (int i = 0; i < products.length; i++) {
                        System.out.println(String.format("%d. %-36s Rp %,10.0f | stok %d",
                                i + 1, products[i].name, products[i].price, products[i].stock));
                    }
                    break;

                case 2: {
                    System.out.print("Nomor produk: ");
                    int no = sc.nextInt();
                    System.out.print("Jumlah      : ");
                    int qty = sc.nextInt();

                    // IF - ELSE IF - ELSE: validasi
                    if (no < 1 || no > products.length) {
                        System.out.println("Produk tidak ditemukan!");
                    } else if (qty <= 0) {
                        System.out.println("Jumlah harus lebih dari 0!");
                    } else if (qty > products[no - 1].stock) {
                        System.out.println("Stok tidak cukup! Sisa: " + products[no - 1].stock);
                    } else {
                        products[no - 1].stock -= qty;
                        double total = products[no - 1].price * qty;
                        // diskon bertingkat
                        if (qty >= 5) total *= 0.90;        // diskon 10%
                        else if (qty >= 3) total *= 0.95;   // diskon 5%
                        System.out.println(String.format("Berhasil! Total bayar: Rp %,.0f", total));
                    }
                    break;
                }

                case 3: {
                    System.out.print("Nomor produk: ");
                    int no = sc.nextInt();
                    System.out.print("Tambah stok : ");
                    int qty = sc.nextInt();
                    if (no >= 1 && no <= products.length && qty > 0) {
                        products[no - 1].stock += qty;
                        System.out.println("Stok diperbarui.");
                    } else {
                        System.out.println("Input tidak valid.");
                    }
                    break;
                }

                case 0:
                    System.out.println("Terima kasih!");
                    break;

                default:
                    System.out.println("Menu tidak valid.");
            }
        } while (choice != 0);

        sc.close();
    }
}
