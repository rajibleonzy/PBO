package pertemuan_10_polymorphism.Quiz;
public class HewanTerbang extends Hewan {
    private double bentangSayap;

    public HewanTerbang(String nama, String habitat, int umur, double bentangSayap) {
        super(nama, habitat, umur);
        this.bentangSayap = bentangSayap;
    }

    @Override
    public void bergerak() {
        // Memanggil metode PROTECTED milik superclass
        catatLogGerak("Terbang");
        System.out.println("-> " + nama + " mengudara melintasi " + getHabitat() + " dengan bentang sayap " + bentangSayap + " meter.");
    }
}
