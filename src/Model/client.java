package Model;

public class client extends user {
    public client(){
        super();
    }

    @Override
    public void showList() {
        System.out.println("\n1. View cars");
        System.out.println("2. Rent Car");
        System.out.println("3. Return Car");
        System.out.println("4. Show My Rents");
        System.out.println("5. Edit My Data");
        System.out.println("6. Quit\n");
    }
}
