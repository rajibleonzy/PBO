package pertemuan_10_polymorphism;

// Person ABSTRACT: tiap jenis pengguna wajib menentukan perannya sendiri.
public abstract class Person {
    protected int id;
    protected String name;

    public Person(int id, String name) {
        this.id = id;
        this.name = name;
    }

    public String getName() { return name; }

    public abstract String getRole();

    public void introduce() {
        System.out.println("Halo, saya " + name + " (ID " + id + ") - peran: " + getRole());
    }
}
