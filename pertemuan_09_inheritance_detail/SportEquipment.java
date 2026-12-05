package pertemuan_09_inheritance_detail;

public class SportEquipment extends Product {
    protected String brand;

    // Constructor lengkap
    public SportEquipment(int id, String name, String category, double price, int stock, String brand) {
        super(id, name, category, price, stock);
        this.brand = brand;
    }

    // Constructor overloading + this(...) : kategori default "Perlengkapan"
    public SportEquipment(int id, String name, double price, int stock, String brand) {
        this(id, name, "Perlengkapan", price, stock, brand);
    }

    @Override
    public void display() {
        super.display();
        System.out.println("      -> Merek: " + brand);
    }
}
