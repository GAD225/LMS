public class Patron {

    private String name;
    private int id;

    public Patron(String name, int id) {
        this.name = name;
        this.id = id;
    }

    public void displayInfo() {
        System.out.println("Patron Name: " + name);
        System.out.println("Patron ID: " + id);
    }
}
