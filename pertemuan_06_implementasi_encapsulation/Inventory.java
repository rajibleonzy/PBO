package pertemuan_06_implementasi_encapsulation;

// ============================================================
// Inventory: mengelola kumpulan Product. Array-nya private,
// dunia luar hanya boleh lewat method yang disediakan.
// ============================================================
public class Inventory {
    private static final int MAX = 50;
    private final Product[] items = new Product[MAX];
    private int count = 0;

    public boolean addProduct(Product p) {
        if (p == null || count >= MAX) return false;
        items[count++] = p;
        return true;
    }

    public int findIndexById(int id) {
        for (int i = 0; i < count; i++) {
            if (items[i].getId() == id) return i;
        }
        return -1;
    }

    public Product getAt(int index) {
        return (index >= 0 && index < count) ? items[index] : null;
    }

    public int size() { return count; }

    public void listAll() {
        Utils.line();
        for (int i = 0; i < count; i++) items[i].display();
        Utils.line();
    }
}
