package pertemuan_09_inheritance_detail;

// Sekarang CartItem menyimpan REFERENCE ke object Product (bukan sekadar id).
public class CartItem {
    private final Product product;
    private int qty;

    public CartItem(Product product, int qty) {
        this.product = product;
        this.qty = qty;
    }

    public Product getProduct() { return product; }
    public int getQty()         { return qty; }
    public void addQty(int n)   { if (n > 0) qty += n; }
}
