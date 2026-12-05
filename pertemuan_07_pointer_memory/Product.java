package pertemuan_07_pointer_memory;

// Product + COPY CONSTRUCTOR (deep copy) + equals/hashCode.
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

    // COPY CONSTRUCTOR: membuat object BARU di heap dengan isi yang sama
    public Product(Product other) {
        this(other.id, other.name, other.category, other.price, other.stock);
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

    // equals() membandingkan ISI (di sini: id sama), beda dengan == yang membandingkan alamat
    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof Product)) return false;
        return id == ((Product) o).id;
    }

    @Override
    public int hashCode() { return Integer.hashCode(id); }

    public void display() {
        System.out.println(String.format("[%d] %-34s %-13s %14s | stok %d",
                id, name, category, Utils.rupiah(price), stock));
    }
}
