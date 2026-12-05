package pertemuan_04_function_parameter;

// Data produk (masih sederhana, field dibuka dulu; akan dienkapsulasi di sesi 5)
public class Product {
    int id;
    String name;
    String category;
    double price;
    int stock;

    public Product(int id, String name, String category, double price, int stock) {
        this.id = id;
        this.name = name;
        this.category = category;
        this.price = price;
        this.stock = stock;
    }
}
