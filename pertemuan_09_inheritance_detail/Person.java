package pertemuan_09_inheritance_detail;

// Hierarki kedua: pengguna sistem.  Person -> Customer / Staff
public class Person {
    protected int id;
    protected String name;

    public Person(int id, String name) {
        this.id = id;
        this.name = name;
    }

    public String getName() { return name; }

    public void introduce() {
        System.out.println("Halo, saya " + name + " (ID " + id + ")");
    }
}
