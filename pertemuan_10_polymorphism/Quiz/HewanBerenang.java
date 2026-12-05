package pertemuan_10_polymorphism.Quiz;
public class HewanBerenang extends Hewan {
    private String sistemPernapasan;

    public HewanBerenang(String nama, String habitat, int umur, String sistemPernapasan) {
        super(nama, habitat, umur);
        this.sistemPernapasan = sistemPernapasan;
    }

    @Override
    public void bergerak() {
        // Memanggil metode PROTECTED milik superclass menggunakan super
        super.catatLogGerak("Berenang");
        System.out.println("-> " + nama + " berenang di " + getHabitat() + " menggunakan " + sistemPernapasan + ".");
    }
}
