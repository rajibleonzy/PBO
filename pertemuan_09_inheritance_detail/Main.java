package pertemuan_09_inheritance_detail;

// ============================================================
// PERTEMUAN 9 - Inheritance Details (Case Study)
// Pengembangan dari sesi 8:
//   - atribut protected, constructor chaining (super / this)
//   - multilevel inheritance: Footwear -> SportEquipment -> Product
//   - method 'final', toString()
//   - hierarki Person -> Customer / Staff, diskon member saat checkout
// File   : Main, Product, Jersey, SportEquipment, Footwear, Person,
//          Customer, Staff, Inventory, Cart, CartItem, Utils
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
        staff.introduce();
        customer.introduce();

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
            System.out.println("7. Demo hierarki class");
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
                case 4: cart.checkout(customer); break;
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
                case 7: demoHierarchy(inv, staff, customer); break;
                case 0: System.out.println("Terima kasih!"); break;
                default: System.out.println("Menu tidak valid.");
            }
        } while (choice != 0);
    }

    private static void demoHierarchy(Inventory inv, Staff staff, Customer customer) {
        System.out.println("\n--- Rantai pewarisan Footwear ---");
        Product shoe = inv.findById(6);
        Class<?> c = shoe.getClass();
        StringBuilder chain = new StringBuilder();
        while (c != null) {
            chain.append(c.getSimpleName());
            c = c.getSuperclass();
            if (c != null) chain.append(" -> ");
        }
        System.out.println(chain);

        System.out.println("\n--- toString() & getLabel() (final) ---");
        System.out.println(shoe);
        System.out.println(shoe.getLabel());

        System.out.println("\n--- instanceof ---");
        System.out.println("shoe instanceof Footwear?       " + (shoe instanceof Footwear));
        System.out.println("shoe instanceof SportEquipment? " + (shoe instanceof SportEquipment));
        System.out.println("shoe instanceof Jersey?         " + (shoe instanceof Jersey));

        System.out.println("\n--- Person: method sama, perilaku beda ---");
        staff.introduce();
        customer.introduce();
    }
}
