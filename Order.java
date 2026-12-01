import java.util.ArrayList;
import java.util.Scanner;

public class Order {
    private int orderID;
    private ArrayList<OrderedItem> orderedItems;
    private double totalPrice;

    public Order(int orderID) {
        this.orderID = orderID;
        this.orderedItems = new ArrayList<>();
    }

    public void makeOrder(ArrayList<Item> menuItems){
        Scanner scanner = new Scanner(System.in);

        System.out.println("What would you like to order?");
        String orderedItem = scanner.nextLine();
        System.out.println("How many of this menu item would you like to order?");
        int quantity = scanner.nextInt();

        boolean found = false;

        for (Item item : menuItems){
            if(item.getName().equalsIgnoreCase(orderedItem)){
                found = true;

                OrderedItem orderItem = new OrderedItem(item, quantity);
                orderedItems.add(orderItem);

                System.out.println("Item successfully added to your order!");

                break;
            }
        }

        if (!found) {
            System.out.println("Sorry, this item is not in our menu!");
        }


    }

    /*public void setOrderID(int orderID){
        this.orderID = orderID;
    }

    public void setTotalPrice(double totalPrice){
        this.price = price;
    }

    public int getOrderID(){
        return orderID;
    }

    public double getTotalPrice(){
        return totalPrice;
    }*/

        
    
}
