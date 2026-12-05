package pertemuan_08_inheritance_basic;

// ============================================================
// Product = SUPERCLASS (parent). Atribut & method umum semua produk.
// Tidak lagi punya copy constructor (sesi 7) karena sekarang ada
// subclass yang punya atribut tambahan.
// ============================================================
public class Product {
    private int id;
    private String name;
    private String category;
    private double price;
    private int stock;

    public Product(int id, String name, String category, double price, int stock) {
        this.id = id;
        this.name = name;
        this.category = category;
        this.price = (price > 0) ? price : 1;
        this.stock = Math.max(stock, 0);
    }

    public int getId()          { return id; }
    public String getName()     { return name; }
    public String getCategory() { return category; }
    public double getPrice()    { return price; }
    public int getStock()       { return stock; }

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

    public void display() {
        System.out.println(String.format("[%d] %-34s %-13s %14s | stok %d",
                id, name, category, Utils.rupiah(price), stock));
    }
}
