package pertemuan_07_pointer_memory;

// ============================================================
// Demo konsep memori di Java: reference, null, == vs equals,
// shallow vs deep copy, heap, dan garbage collection.
// ============================================================
public class MemoryDemo {

    public static void run(Inventory inv) {
        System.out.println("\n===== DEMO 1: REFERENCE (alias) =====");
        Product a = inv.getAt(0);
        Product b = a;                       // b menunjuk object yang SAMA
        b.addStock(5);
        System.out.println("a == b ? " + (a == b));
        System.out.println("Stok lewat a = " + a.getStock() + " (ikut berubah karena object sama)");

        System.out.println("\n===== DEMO 2: COPY CONSTRUCTOR (deep copy) =====");
        Product c = new Product(a);          // object BARU di heap
        c.addStock(100);
        System.out.println("a == c ? " + (a == c) + " | a.equals(c) ? " + a.equals(c) + " (id sama)");
        System.out.println("Stok a = " + a.getStock() + ", stok c = " + c.getStock() + " (a tidak terpengaruh)");

        System.out.println("\n===== DEMO 3: SHALLOW vs DEEP COPY INVENTORY =====");
        Inventory shallow = inv;                     // hanya salin reference
        Inventory deep = new Inventory(inv);         // salin seluruh isi
        deep.addProduct(new Product(99, "Produk Uji", "Tes", 1000, 1));
        System.out.println("inv.size() = " + inv.size() + " | shallow.size() = " + shallow.size()
                + " | deep.size() = " + deep.size());
        deep.getAt(0).addStock(1000);
        System.out.println("Stok produk-0 di inv = " + inv.getAt(0).getStock()
                + " | di deep = " + deep.getAt(0).getStock());

        System.out.println("\n===== DEMO 4: NULL =====");
        Product notFound = inv.findById(999);
        System.out.println("findById(999) -> " + notFound);
        if (notFound == null) System.out.println("Aman: null dicek dulu sebelum dipakai.");

        System.out.println("\n===== DEMO 5: HEAP & GARBAGE COLLECTOR =====");
        Runtime rt = Runtime.getRuntime();
        System.out.println("Memori terpakai awal      : " + usedKb(rt) + " KB");
        Product[] temp = new Product[200_000];
        for (int i = 0; i < temp.length; i++) temp[i] = new Product(i, "Temp " + i, "Tes", 1000, 1);
        System.out.println("Setelah 200.000 object    : " + usedKb(rt) + " KB");
        temp = null;                                  // tidak ada lagi yang menunjuk array ini
        System.gc();                                  // hanya "permintaan"; JVM yang memutuskan
        System.out.println("Setelah null + System.gc(): " + usedKb(rt) + " KB (turun = object sudah dibersihkan)");
    }

    private static long usedKb(Runtime rt) {
        return (rt.totalMemory() - rt.freeMemory()) / 1024;
    }
}
