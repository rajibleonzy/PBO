package pertemuan_07_pointer_memory;

// ============================================================
// PERTEMUAN 7 - Pointer and Memory Management
// Catatan: Java tidak memiliki pointer eksplisit seperti C/C++.
// Padanannya adalah REFERENCE + manajemen memori otomatis (GC).
// Pengembangan dari sesi 6: array dinamis, null-check, copy
// constructor, dan hapus produk dengan benar.
// File   : Main, Product, CartItem, Inventory, Cart, MemoryDemo, Utils
// ============================================================
public class Main {
    public static void main(String[] args) {
        Inventory inv = new Inventory(4);    // kapasitas awal 4 -> otomatis tumbuh
        inv.addProduct(new Product(1, "Jersey Timnas Indonesia Home 2025", "Jersey", 450000, 20));
        inv.addProduct(new Product(2, "Jersey Persija Jakarta Home 2024", "Jersey", 420000, 12));
        inv.addProduct(new Product(3, "Jersey Real Madrid Away 2023", "Jersey", 480000, 9));
        inv.addProduct(new Product(4, "Bola Futsal Molten", "Perlengkapan", 350000, 15));
        inv.addProduct(new Product(5, "Raket Badminton Yonex", "Perlengkapan", 650000, 8));
        inv.addProduct(new Product(6, "Sepatu Futsal Specs", "Sepatu", 520000, 10));
        inv.addProduct(new Product(7, "Sepatu Lari Nike Pegasus", "Sepatu", 1450000, 6));

        Cart cart = new Cart();
        int choice;
        do {
            System.out.println("\n===== TOKO OLAHRAGA =====");
            System.out.println("1. Lihat produk");
            System.out.println("2. Tambah ke keranjang");
            System.out.println("3. Lihat keranjang");
            System.out.println("4. Checkout");
            System.out.println("5. Tambah stok (admin)");
            System.out.println("6. Hapus produk (admin)");
            System.out.println("7. Demo memori & reference");
            System.out.println("0. Keluar");
            choice = Utils.readInt("Pilih: ");

            switch (choice) {
                case 1: inv.listAll(); break;
                case 2: {
                    int id = Utils.readInt("ID produk : ");
                    int qty = Utils.readInt("Jumlah    : ");
                    if (cart.addItem(inv.findById(id), qty)) System.out.println("Ditambahkan ke keranjang.");
                    break;
                }
                case 3: cart.show(); break;
                case 4: cart.checkout(); break;
                case 5: {
                    int id = Utils.readInt("ID produk  : ");
                    int qty = Utils.readInt("Tambah stok: ");
                    Product p = inv.findById(id);
                    if (p == null) System.out.println("Produk tidak ditemukan!");
                    else { p.addStock(qty); System.out.println("Stok sekarang: " + p.getStock()); }
                    break;
                }
                case 6: {
                    int id = Utils.readInt("ID produk yang dihapus: ");
                    if (cart.contains(id)) System.out.println("Ditolak! Produk masih ada di keranjang.");
                    else if (inv.removeById(id)) System.out.println("Produk dihapus.");
                    else System.out.println("Produk tidak ditemukan!");
                    break;
                }
                case 7: MemoryDemo.run(inv); break;
                case 0: System.out.println("Terima kasih!"); break;
                default: System.out.println("Menu tidak valid.");
            }
        } while (choice != 0);
    }
}
