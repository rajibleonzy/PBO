package pertemuan_10_polymorphism;

public class Footwear extends SportEquipment {
    private int shoeSize;

    public Footwear(int id, String name, double price, int stock, String brand, int shoeSize) {
        super(id, name, price, stock, brand);
        this.shoeSize = shoeSize;
    }

    @Override
    public String getCategory() { return "Sepatu"; }

    // Promo sepatu: diskon 5%
    @Override
    public double getFinalPrice() {
        return price * 0.95;
    }

    @Override
    public void display() {
        super.display();
        System.out.println("      -> Ukuran sepatu: " + shoeSize);
    }
}
