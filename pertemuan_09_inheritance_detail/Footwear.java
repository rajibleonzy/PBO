package pertemuan_09_inheritance_detail;

// MULTILEVEL INHERITANCE: Footwear -> SportEquipment -> Product
public class Footwear extends SportEquipment {
    private int shoeSize;

    public Footwear(int id, String name, double price, int stock, String brand, int shoeSize) {
        super(id, name, "Sepatu", price, stock, brand);
        this.shoeSize = shoeSize;
    }

    @Override
    public void display() {
        super.display();                                   // -> SportEquipment.display() -> Product.display()
        System.out.println("      -> Ukuran sepatu: " + shoeSize);
    }
}
