package pertemuan_10_polymorphism;

public class Jersey extends Product {
    private static final int CURRENT_SEASON = 2025;
    protected String club;
    protected int season;
    protected String size;

    public Jersey(int id, String name, double price, int stock, String club, int season, String size) {
        super(id, name, price, stock);
        this.club = club;
        this.season = season;
        this.size = size;
    }

    @Override
    public String getCategory() { return "Jersey"; }

    // POLYMORPHISM: jersey musim lama otomatis diskon 20% (clearance)
    @Override
    public double getFinalPrice() {
        return (season < CURRENT_SEASON) ? price * 0.80 : price;
    }

    @Override
    public void display() {
        super.display();
        System.out.println("      -> Klub: " + club + " | Musim: " + season + " | Ukuran: " + size);
    }
}
