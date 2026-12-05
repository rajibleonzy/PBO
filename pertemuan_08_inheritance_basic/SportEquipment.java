package pertemuan_08_inheritance_basic;

// Subclass kedua dari Product: perlengkapan olahraga (bola, raket, sepatu, dll).
public class SportEquipment extends Product {
    private String brand;

    public SportEquipment(int id, String name, double price, int stock, String brand) {
        super(id, name, "Perlengkapan", price, stock);
        this.brand = brand;
    }

    public String getBrand() { return brand; }

    @Override
    public void display() {
        super.display();
        System.out.println("      -> Merek: " + brand);
    }
}
