import java.util.Scanner;
import java.util.ArrayList;

public class Main {
    public static void main(String[] args) {

        Order myOrder = new Order();
        Bill myBill = new Bill();
        
        Scanner scanner = new Scanner(System.in);
        ArrayList<Item> menuItems = new ArrayList<>();

        menuItems.add(new Item("Salad", 3.50));
        menuItems.add(new Item("Steak", 7.00));
        menuItems.add(new Item("Soup", 2.50));
        menuItems.add(new Item("Coffee", 2.00));

        System.out.println("Welcome to our restaurant!");
        System.out.println("______________________");
        System.out.println(" ");
        //displayMenu(menuItems);
        myOrder.makeOrder(menuItems);

    }

    public static void displayMenu(ArrayList<Item> menuItems){
        System.out.println("This is out menu: ");

        for(Item item : menuItems){
            System.out.println("Item: " + item.getName());
            System.out.println("Price: " + item.getPrice());
            System.out.println(" ");
        }
    }
    
}
