package pertemuan_10_polymorphism;

// ============================================================
// PERTEMUAN 10 - Polymorphism
// Pengembangan dari sesi 9:
//   - Product & Person menjadi ABSTRACT CLASS (abstract method)
//   - method overriding -> getFinalPrice() & display() dipilih
//     saat program berjalan (runtime / dynamic binding)
//   - interface Discountable (diskon member), Cart tidak perlu
//     tahu kelas konkretnya
//   - Inventory/Cart tetap memakai tipe Product, tapi tiap objek
//     berperilaku sesuai kelas aslinya
// File   : Main, Product, Jersey, SportEquipment, Footwear, Person,
//          Customer, Staff, Discountable, Inventory, Cart, CartItem, Utils
// ============================================================
public class Main {
    public static void main(String[] args) {
        Inventory inv = new Inventory(4);
        inv.addProduct(new Jersey(1, "Jersey Timnas Indonesia Home 2025", 450000, 20, "Timnas Indonesia", 2025, "L"));
        inv.addProduct(new Jersey(2, "Jersey Persija Jakarta Home 2024", 420000, 12, "Persija Jakarta", 2024, "M"));
        inv.addProduct(new Jersey(3, "Jersey Real Madrid Away 2023", 480000, 9, "Real Madrid", 2023, "XL"));
        inv.addProduct(new SportEquipment(4, "Bola Futsal Molten", 350000, 15, "Molten"));
        inv.addProduct(new SportEquipment(5, "Raket Badminton Yonex", 650000, 8, "Yonex"));
        inv.addProduct(new Footwear(6, "Sepatu Futsal Specs", 520000, 10, "Specs", 42));
        inv.addProduct(new Footwear(7, "Sepatu Lari Nike Pegasus", 1450000, 6, "Nike", 41));

        Customer customer = new Customer(1, "Budi Santoso", "Silver");
        Staff staff = new Staff(100, "Rina Kusuma", "Kasir");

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
            System.out.println("7. Demo polymorphism");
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
                case 4: {
                    double before = cart.getTotal();
                    if (cart.checkout(customer, customer.getName() + " (" + customer.getMemberLevel() + ")")) {
                        customer.addPoints(before - before * customer.getDiscountPercent() / 100);
                        System.out.println("Poin Anda sekarang: " + customer.getPoints());
                    }
                    break;
                }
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
                case 7: demoPolymorphism(inv, staff, customer); break;
                case 0: System.out.println("Terima kasih!"); break;
                default: System.out.println("Menu tidak valid.");
            }
        } while (choice != 0);
    }

    private static void demoPolymorphism(Inventory inv, Staff staff, Customer customer) {
        System.out.println("\n--- 1. Satu tipe (Product), banyak perilaku ---");
        for (int i = 0; i < inv.size(); i++) {
            Product p = inv.getAt(i);   // tipe variabel: Product
            System.out.println(String.format("%-34s kategori: %-13s harga normal %s -> harga akhir %s",
                    p.getName(), p.getCategory(), Utils.rupiah(p.getPrice()), Utils.rupiah(p.getFinalPrice())));
        }

        System.out.println("\n--- 2. Array Person: introduce() sama, getRole() beda ---");
        Person[] users = { staff, customer };
        for (Person u : users) u.introduce();

        System.out.println("\n--- 3. Interface: siapa pun yang Discountable ---");
        for (Person u : users) {
            if (u instanceof Discountable) {
                Discountable d = (Discountable) u;
                System.out.println(u.getName() + " berhak diskon " + (int) d.getDiscountPercent() + "%");
            } else {
                System.out.println(u.getName() + " tidak mendapat diskon member");
            }
        }

        System.out.println("\n--- 4. Product itu abstract ---");
        System.out.println("new Product(...) tidak bisa dibuat langsung; hanya Jersey/SportEquipment/Footwear.");
    }
}
