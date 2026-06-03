package Model;

public class Admin extends user {
    public Admin() {
        super();
    }
    @Override
    public void showList() {
        System.out.println("\n Add New Car");
        System.out.println("2. View Cars");
        System.out.println("3. Update car");
        System.out.println("4. Delete car");
        System.out.println("5. Add new Admin");
        System.out.println("6. Show Rents");
        System.out.println("7. Quit\n");
    }
}