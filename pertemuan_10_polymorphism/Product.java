package pertemuan_10_polymorphism;

// ============================================================
// Product sekarang ABSTRACT: tidak boleh di-new langsung,
// hanya kerangka untuk Jersey, SportEquipment, Footwear.
// ============================================================
public abstract class Product {
    protected int id;
    protected String name;
    protected double price;
    protected int stock;

    public Product(int id, String name, double price, int stock) {
        this.id = id;
        this.name = name;
        this.price = (price > 0) ? price : 1;
        this.stock = Math.max(stock, 0);
    }

    // ABSTRACT METHOD: wajib diimplementasikan setiap subclass
    public abstract String getCategory();

    // Method yang BOLEH di-override: harga akhir setelah promo produk
    public double getFinalPrice() {
        return price;
    }

    public int getId()       { return id; }
    public String getName()  { return name; }
    public double getPrice() { return price; }
    public int getStock()    { return stock; }

    public boolean setPrice(double price) {
        if (price <= 0) return false;
        this.price = price;
        return true;
    }

    public boolean reduceStock(int qty) {
        if (qty <= 0 || qty > stock) return false;
        stock -= qty;
        return true;
    }

    public void addStock(int qty) {
        if (qty > 0) stock += qty;
    }

    public final String getLabel() {
        return "#" + id + " " + name;
    }

    public void display() {
        String priceInfo = (getFinalPrice() < price)
                ? Utils.rupiah(getFinalPrice()) + " (normal " + Utils.rupiah(price) + ")"
                : Utils.rupiah(price);
        System.out.println(String.format("[%d] %-34s %-13s %s | stok %d",
                id, name, getCategory(), priceInfo, stock));
    }

    @Override
    public String toString() {
        return getLabel() + " (" + getCategory() + ")";
    }
}
