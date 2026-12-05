package pertemuan_08_inheritance_basic;

// ============================================================
// PERTEMUAN 8 - Inheritance Basic
// Pengembangan dari sesi 7: Product dipecah menjadi hierarki
//     Product (parent)
//       |-- Jersey
//       |-- SportEquipment
// Inventory & Cart TIDAK perlu diubah (tetap menerima Product),
// karena Jersey/SportEquipment "adalah" Product (is-a).
// File   : Main, Product, Jersey, SportEquipment, Inventory, Cart, CartItem, Utils
// ============================================================
public class Main {
    public static void main(String[] args) {
        Inventory inv = new Inventory(4);
        inv.addProduct(new Jersey(1, "Jersey Timnas Indonesia Home 2025", 450000, 20, "Timnas Indonesia", "L"));
        inv.addProduct(new Jersey(2, "Jersey Persija Jakarta Home 2024", 420000, 12, "Persija Jakarta", "M"));
        inv.addProduct(new Jersey(3, "Jersey Real Madrid Away 2023", 480000, 9, "Real Madrid", "XL"));
        inv.addProduct(new SportEquipment(4, "Bola Futsal Molten", 350000, 15, "Molten"));
        inv.addProduct(new SportEquipment(5, "Raket Badminton Yonex", 650000, 8, "Yonex"));
        inv.addProduct(new SportEquipment(6, "Sepatu Futsal Specs", 520000, 10, "Specs"));
        inv.addProduct(new SportEquipment(7, "Sepatu Lari Nike Pegasus", 1450000, 6, "Nike"));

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
            System.out.println("7. Demo inheritance");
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
                case 7: demoInheritance(); break;
                case 0: System.out.println("Terima kasih!"); break;
                default: System.out.println("Menu tidak valid.");
            }
        } while (choice != 0);
    }

    private static void demoInheritance() {
        System.out.println("\n--- Jersey dipanggil lewat tipe Jersey ---");
        Jersey j = new Jersey(90, "Jersey Barcelona Home 2025", 500000, 5, "Barcelona", "L");
        j.display();
        System.out.println("Method warisan getName(): " + j.getName());

        System.out.println("\n--- UPCASTING: Jersey disimpan di variabel Product (is-a) ---");
        Product p = j;
        p.display();    // yang dipanggil tetap versi Jersey (overriding)
        System.out.println("p.getCategory() = " + p.getCategory());
        // p.getClub();  // ERROR: tipe Product tidak mengenal getClub()
    }
}
