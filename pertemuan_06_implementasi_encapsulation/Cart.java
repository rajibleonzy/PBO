package pertemuan_06_implementasi_encapsulation;

// ============================================================
// Cart: keranjang belanja. Berkolaborasi dengan Inventory,
// tetapi tidak pernah menyentuh field Product secara langsung.
// ============================================================
public class Cart {
    private static final int MAX = 20;
    private final CartItem[] items = new CartItem[MAX];
    private int count = 0;

    public boolean addItem(Inventory inv, int productId, int qty) {
        int idx = inv.findIndexById(productId);
        if (idx < 0) { System.out.println("Produk tidak ditemukan!"); return false; }
        if (qty <= 0) { System.out.println("Jumlah harus lebih dari 0!"); return false; }

        Product p = inv.getAt(idx);
        int existing = indexInCart(productId);
        int already = (existing >= 0) ? items[existing].getQty() : 0;

        if (already + qty > p.getStock()) {
            System.out.println("Stok tidak cukup! Stok: " + p.getStock() + ", di keranjang: " + already);
            return false;
        }
        if (existing >= 0) {
            items[existing].addQty(qty);
        } else if (count < MAX) {
            items[count++] = new CartItem(productId, qty);
        } else {
            System.out.println("Keranjang penuh!");
            return false;
        }
        return true;
    }

    private int indexInCart(int productId) {
        for (int i = 0; i < count; i++) {
            if (items[i].getProductId() == productId) return i;
        }
        return -1;
    }

    public double getTotal(Inventory inv) {
        double total = 0;
        for (int i = 0; i < count; i++) {
            Product p = inv.getAt(inv.findIndexById(items[i].getProductId()));
            total += p.getPrice() * items[i].getQty();
        }
        return total;
    }

    public boolean isEmpty() { return count == 0; }

    public void show(Inventory inv) {
        if (isEmpty()) { System.out.println("Keranjang kosong."); return; }
        Utils.line();
        for (int i = 0; i < count; i++) {
            Product p = inv.getAt(inv.findIndexById(items[i].getProductId()));
            System.out.println(String.format("%-34s x%-3d %14s",
                    p.getName(), items[i].getQty(), Utils.rupiah(p.getPrice() * items[i].getQty())));
        }
        Utils.line();
        System.out.println(String.format("%-39s %14s", "TOTAL", Utils.rupiah(getTotal(inv))));
    }

    // Checkout: kurangi stok semua item lalu kosongkan keranjang
    public boolean checkout(Inventory inv) {
        if (isEmpty()) { System.out.println("Keranjang kosong!"); return false; }
        System.out.println("\n========== STRUK ==========");
        show(inv);
        for (int i = 0; i < count; i++) {
            Product p = inv.getAt(inv.findIndexById(items[i].getProductId()));
            p.reduceStock(items[i].getQty());
            items[i] = null;
        }
        count = 0;
        System.out.println("Pembayaran berhasil. Terima kasih!");
        return true;
    }
}
