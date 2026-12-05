package pertemuan_09_inheritance_detail;

public class Customer extends Person {
    private String memberLevel;   // Regular / Silver / Gold
    private int points;

    public Customer(int id, String name, String memberLevel) {
        super(id, name);
        this.memberLevel = memberLevel;
        this.points = 0;
    }

    public String getMemberLevel() { return memberLevel; }
    public int getPoints()         { return points; }

    public double getDiscountPercent() {
        switch (memberLevel) {
            case "Gold":   return 10;
            case "Silver": return 5;
            default:       return 0;
        }
    }

    // 1 poin untuk setiap Rp 10.000 belanja
    public void addPoints(double paid) {
        points += (int) (paid / 10000);
    }

    @Override
    public void introduce() {
        super.introduce();
        System.out.println("      Pelanggan " + memberLevel + " | diskon " + (int) getDiscountPercent() + "% | poin " + points);
    }
}
