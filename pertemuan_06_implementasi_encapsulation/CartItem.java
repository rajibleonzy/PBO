package pertemuan_06_implementasi_encapsulation;

// Satu baris belanja di keranjang. Dienkapsulasi juga.
public class CartItem {
    private final int productId;
    private int qty;

    public CartItem(int productId, int qty) {
        this.productId = productId;
        this.qty = qty;
    }

    public int getProductId() { return productId; }
    public int getQty()       { return qty; }
    public void addQty(int n) { if (n > 0) qty += n; }
}
