package pertemuan_05_encapsulation;

// ============================================================
// PERTEMUAN 5 - Encapsulation (Concept)
// Pengembangan dari sesi 4: Product kini dienkapsulasi.
// File   : Main.java + Product.java + Utils.java
// ============================================================
public class Main {
    public static void main(String[] args) {
        Product[] products = {
            new Product(1, "Jersey Timnas Indonesia Home 2025", "Jersey", 450000, 20),
            new Product(2, "Jersey Persija Jakarta Home 2024", "Jersey", 420000, 12),
            new Product(3, "Bola Futsal Molten", "Perlengkapan", 350000, 15),
            new Product(4, "Raket Badminton Yonex", "Perlengkapan", 650000, 8),
            new Product(5, "Sepatu Futsal Specs", "Sepatu", 520000, 10)
        };

        int choice;
        do {
            System.out.println("\n===== TOKO OLAHRAGA =====");
            System.out.println("1. Lihat produk");
            System.out.println("2. Beli produk");
            System.out.println("3. Tambah stok");
            System.out.println("4. Ubah harga (dengan validasi)");
            System.out.println("0. Keluar");
            choice = Utils.readInt("Pilih: ");

            switch (choice) {
                case 1:
                    Utils.line();
                    for (Product p : products) p.display();
                    Utils.line();
                    break;
                case 2: {
                    Product p = find(products, Utils.readInt("ID produk : "));
                    int qty = Utils.readInt("Jumlah    : ");
                    if (p == null) System.out.println("Produk tidak ditemukan!");
                    else if (!p.reduceStock(qty)) System.out.println("Stok tidak cukup / jumlah tidak valid!");
                    else System.out.println("Berhasil! Total: " + Utils.rupiah(p.getPrice() * qty));
                    break;
                }
                case 3: {
                    Product p = find(products, Utils.readInt("ID produk  : "));
                    int qty = Utils.readInt("Tambah stok: ");
                    if (p == null) System.out.println("Produk tidak ditemukan!");
                    else { p.addStock(qty); System.out.println("Stok sekarang: " + p.getStock()); }
                    break;
                }
                case 4: {
                    Product p = find(products, Utils.readInt("ID produk  : "));
                    int newPrice = Utils.readInt("Harga baru  : ");
                    if (p == null) System.out.println("Produk tidak ditemukan!");
                    else if (p.setPrice(newPrice)) System.out.println("Harga diperbarui: " + Utils.rupiah(p.getPrice()));
                    else System.out.println("Ditolak! Harga harus lebih dari 0.");
                    break;
                }
                case 0: System.out.println("Terima kasih!"); break;
                default: System.out.println("Menu tidak valid.");
            }
        } while (choice != 0);
    }

    private static Product find(Product[] list, int id) {
        for (Product p : list) if (p.getId() == id) return p;
        return null;
    }
}
