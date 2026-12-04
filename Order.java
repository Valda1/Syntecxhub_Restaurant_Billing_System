import java.util.ArrayList;
import java.util.Scanner;

public class Order {
    private int orderID;
    //private ArrayList<OrderedItem> orderedItems;
    private ArrayList<OrderedItem> orderedItems = new ArrayList<>();
    private double totalPrice;

    /*public Order(int orderID) {
        this.orderID = orderID;
        this.orderedItems = new ArrayList<>();
    }*/

    public void makeOrder(ArrayList<Item> menuItems){
        Scanner scanner = new Scanner(System.in);

        boolean continueOrder = true;

        while(continueOrder){
            System.out.println("What would you like to order?");
            String orderedItem = scanner.nextLine();
            System.out.println("How many of this menu item would you like to order?");
            int quantity = scanner.nextInt();
            scanner.nextLine(); //To consume the leftover newline

            boolean found = false;

                    for (Item item : menuItems){
                        if(item.getName().equalsIgnoreCase(orderedItem)){
                            found = true;

                            OrderedItem orderItem = new OrderedItem(item, quantity);
                            orderedItems.add(orderItem);
                            System.out.println("Item successfully added to your order!");
                            System.out.println(" ");
                            System.out.println("Would you like to order something else? y/n");
                            String choice = scanner.nextLine();
                            //boolean continueOrder = false;
                            //String continueOrder2 = scanner.nextLine();

                            if(choice.equalsIgnoreCase("y")){
                                continueOrder = true;
                            }else if(choice.equalsIgnoreCase("n")){
                                continueOrder = false;
                                System.out.println("Your order has been accepted! Here's your bill : ");
                            }

                            break;
                
                        }

                    }

                            if (!found) {
                                System.out.println("Sorry, this item is not in our menu!");
                                break;
                            }

            }
    }

    public ArrayList<OrderedItem> getOrderedItems(){
        return orderedItems;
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
