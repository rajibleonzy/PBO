package pertemuan_09_inheritance_detail;

public class Jersey extends Product {
    protected String club;
    protected int season;
    protected String size;

    public Jersey(int id, String name, double price, int stock, String club, int season, String size) {
        super(id, name, "Jersey", price, stock);     // constructor chaining ke parent
        this.club = club;
        this.season = season;
        this.size = size;
    }

    public int getSeason() { return season; }

    @Override
    public void display() {
        super.display();
        System.out.println("      -> Klub: " + club + " | Musim: " + season + " | Ukuran: " + size);
    }
}
