package Pertemuan10;

public class Staff extends Person {
    private String position;

    public Staff(int id, String name, String position) {
        super(id, name);
        this.position = position;
    }

    @Override
    public String getRole() { return "Staf (" + position + ")"; }
}
