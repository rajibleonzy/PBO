package pertemuan_10_polymorphism.Quiz;
public class Hewan {
    // Public: Bisa diakses dari mana saja
    public String nama;
    
    // Private: Hanya bisa diakses di dalam kelas Hewan ini saja
    private String habitat;
    private int umur;

    public Hewan(String nama, String habitat, int umur) {
        this.nama = nama;
        this.habitat = habitat;
        this.umur = umur;
    }

    // Getter public untuk atribut private
    public int getUmur() {
        return umur;
    }

    // Metode PROTECTED: Hanya bisa dipanggil oleh Hewan dan Subclass-nya
    protected String getHabitat() {
        return habitat;
    }

    // Metode PROTECTED: Hanya boleh dipicu oleh kelas internal atau turunan
    protected void catatLogGerak(String jenisGerakan) {
        System.out.println("[LOG INTERNAL] " + nama + " melakukan aktivitas: " + jenisGerakan + " di " + habitat);
    }

    // Metode PUBLIC yang akan di-override (Polymorphism)
    public void bergerak() {
        catatLogGerak("bergerak umum");
    }

    public void info() {
        System.out.println("Nama: " + nama + " | Habitat: " + habitat + " | Umur: " + umur + " tahun");
    }
}
