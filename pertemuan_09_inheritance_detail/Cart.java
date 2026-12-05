package pertemuan_09_inheritance_detail;

// Cart dengan array dinamis; menyimpan reference ke Product milik Inventory.
public class Cart {
    private CartItem[] items = new CartItem[2];
    private int count = 0;

    private void grow() {
        CartItem[] bigger = new CartItem[items.length * 2];
        for (int i = 0; i < count; i++) bigger[i] = items[i];
        items = bigger;
    }

    public boolean addItem(Product p, int qty) {
        if (p == null) { System.out.println("Produk tidak ditemukan!"); return false; }   // null check
        if (qty <= 0)  { System.out.println("Jumlah harus lebih dari 0!"); return false; }

        CartItem existing = find(p.getId());
        int already = (existing != null) ? existing.getQty() : 0;
        if (already + qty > p.getStock()) {
            System.out.println("Stok tidak cukup! Stok: " + p.getStock() + ", di keranjang: " + already);
            return false;
        }
        if (existing != null) {
            existing.addQty(qty);
        } else {
            if (count == items.length) grow();
            items[count++] = new CartItem(p, qty);
        }
        return true;
    }

    private CartItem find(int productId) {
        for (int i = 0; i < count; i++) {
            if (items[i].getProduct().getId() == productId) return items[i];
        }
        return null;
    }

    public boolean contains(int productId) { return find(productId) != null; }
    public boolean isEmpty() { return count == 0; }

    public double getTotal() {
        double total = 0;
        for (int i = 0; i < count; i++) {
            total += items[i].getProduct().getPrice() * items[i].getQty();
        }
        return total;
    }

    public void show() {
        if (isEmpty()) { System.out.println("Keranjang kosong."); return; }
        Utils.line();
        for (int i = 0; i < count; i++) {
            Product p = items[i].getProduct();
            System.out.println(String.format("%-34s x%-3d %14s",
                    p.getName(), items[i].getQty(), Utils.rupiah(p.getPrice() * items[i].getQty())));
        }
        Utils.line();
        System.out.println(String.format("%-39s %14s", "TOTAL", Utils.rupiah(getTotal())));
    }

    // Checkout sekarang butuh Customer: diskon member + poin loyalitas
    public boolean checkout(Customer customer) {
        if (isEmpty()) { System.out.println("Keranjang kosong!"); return false; }
        double subtotal = getTotal();
        double discount = subtotal * customer.getDiscountPercent() / 100;
        double pay = subtotal - discount;

        System.out.println("\n========== STRUK ==========");
        System.out.println("Pelanggan: " + customer.getName() + " (" + customer.getMemberLevel() + ")");
        show();
        System.out.println(String.format("%-39s %14s", "Diskon member " + (int) customer.getDiscountPercent() + "%", "-" + Utils.rupiah(discount)));
        System.out.println(String.format("%-39s %14s", "TOTAL BAYAR", Utils.rupiah(pay)));

        for (int i = 0; i < count; i++) {
            items[i].getProduct().reduceStock(items[i].getQty());
            items[i] = null;
        }
        count = 0;
        customer.addPoints(pay);
        System.out.println("Poin Anda sekarang: " + customer.getPoints());
        return true;
    }
}
