package pertemuan_07_pointer_memory;

// ============================================================
// Inventory dengan array DINAMIS (ukuran bisa tumbuh).
// Java tidak punya pointer eksplisit, tetapi variabel object
// adalah REFERENCE ke object di heap. Memori dibebaskan otomatis
// oleh Garbage Collector ketika object tidak direferensikan lagi.
// ============================================================
public class Inventory {
    private Product[] items;
    private int count;

    public Inventory(int initialCapacity) {
        items = new Product[Math.max(initialCapacity, 1)];   // alokasi di heap
        count = 0;
    }

    // BEGIN-COPY
    // COPY CONSTRUCTOR (deep copy): array baru + setiap Product dibuat baru
    public Inventory(Inventory other) {
        items = new Product[other.items.length];
        count = other.count;
        for (int i = 0; i < count; i++) {
            items[i] = new Product(other.items[i]);
        }
    }
    // END-COPY

    // Perbesar kapasitas: buat array baru 2x lebih besar, salin reference, array lama jadi sampah
    private void grow() {
        Product[] bigger = new Product[items.length * 2];
        for (int i = 0; i < count; i++) bigger[i] = items[i];
        items = bigger;   // array lama tidak direferensikan lagi -> eligible untuk GC
    }

    public void addProduct(Product p) {
        if (p == null) return;
        if (count == items.length) grow();
        items[count++] = p;
    }

    // Mengembalikan null jika tidak ada -> pemanggil WAJIB cek null
    public Product findById(int id) {
        for (int i = 0; i < count; i++) {
            if (items[i].getId() == id) return items[i];
        }
        return null;
    }

    public boolean removeById(int id) {
        for (int i = 0; i < count; i++) {
            if (items[i].getId() == id) {
                for (int j = i; j < count - 1; j++) items[j] = items[j + 1];
                items[--count] = null;   // lepas reference terakhir agar bisa di-GC
                return true;
            }
        }
        return false;
    }

    public Product getAt(int index) { return (index >= 0 && index < count) ? items[index] : null; }
    public int size()     { return count; }
    public int capacity() { return items.length; }

    public void listAll() {
        Utils.line();
        for (int i = 0; i < count; i++) items[i].display();
        Utils.line();
        System.out.println("Jumlah produk: " + count + " | kapasitas array: " + items.length);
    }
}
