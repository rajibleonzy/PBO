package Pertemuan9;

public class Staff extends Person {
    private String position;

    public Staff(int id, String name, String position) {
        super(id, name);
        this.position = position;
    }

    @Override
    public void introduce() {
        super.introduce();
        System.out.println("      Staf toko | jabatan: " + position);
    }
}
