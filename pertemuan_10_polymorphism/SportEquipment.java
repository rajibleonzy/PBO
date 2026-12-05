package pertemuan_10_polymorphism;

public class SportEquipment extends Product {
    protected String brand;

    public SportEquipment(int id, String name, double price, int stock, String brand) {
        super(id, name, price, stock);
        this.brand = brand;
    }

    @Override
    public String getCategory() { return "Perlengkapan"; }

    @Override
    public void display() {
        super.display();
        System.out.println("      -> Merek: " + brand);
    }
}
