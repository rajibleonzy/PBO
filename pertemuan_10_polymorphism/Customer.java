package pertemuan_10_polymorphism;

// Customer mengimplementasikan interface Discountable
public class Customer extends Person implements Discountable {
    private String memberLevel;
    private int points;

    public Customer(int id, String name, String memberLevel) {
        super(id, name);
        this.memberLevel = memberLevel;
    }

    public String getMemberLevel() { return memberLevel; }
    public int getPoints()         { return points; }

    @Override
    public String getRole() { return "Pelanggan " + memberLevel; }

    @Override
    public double getDiscountPercent() {
        switch (memberLevel) {
            case "Gold":   return 10;
            case "Silver": return 5;
            default:       return 0;
        }
    }

    public void addPoints(double paid) {
        points += (int) (paid / 10000);
    }
}
