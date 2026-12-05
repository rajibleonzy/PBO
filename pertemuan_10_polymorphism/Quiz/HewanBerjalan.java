package pertemuan_10_polymorphism.Quiz;
public class HewanBerjalan extends Hewan {
    private int jumlahKaki;

    public HewanBerjalan(String nama, String habitat, int umur, int jumlahKaki) {
        super(nama, habitat, umur);
        this.jumlahKaki = jumlahKaki;
    }

    @Override
    public void bergerak() {
        // Memanggil metode PROTECTED milik superclass
        catatLogGerak("Berjalan");
        System.out.println("-> " + nama + " (umur " + getUmur() + " thn) melangkah di " + getHabitat() + " dengan " + jumlahKaki + " kaki.");
    }
}
