package pertemuan_08_inheritance_basic;

// ============================================================
// Jersey = SUBCLASS (child) dari Product -> keyword 'extends'.
// Mewarisi semua yang dimiliki Product + menambah atribut khusus.
// ============================================================
public class Jersey extends Product {
    private String club;
    private String size;

    public Jersey(int id, String name, double price, int stock, String club, String size) {
        super(id, name, "Jersey", price, stock);   // panggil constructor parent
        this.club = club;
        this.size = size;
    }

    public String getClub() { return club; }
    public String getSize() { return size; }

    // OVERRIDE: menimpa display() milik parent
    @Override
    public void display() {
        super.display();                                   // pakai tampilan parent dulu
        System.out.println("      -> Klub: " + club + " | Ukuran: " + size);
    }
}
