import java.util.ArrayList;
import java.util.Scanner;

public class Order {
    private ArrayList<OrderedItem> orderedItems = new ArrayList<>();

    public void makeOrder(ArrayList<Item> menuItems){
        Scanner scanner = new Scanner(System.in);
        Bill myBill = new Bill();

        boolean continueOrder = true;

        while(continueOrder){
            System.out.println("What would you like to order?");
            String orderedItem = scanner.nextLine();
            orderedItem = orderedItem.trim();

            if(orderedItem.isEmpty()){
                System.out.print("Please enter a menu item! ");
                continue;
            }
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

                            if(choice.equalsIgnoreCase("y")){
                                continueOrder = true;
                            }else if(choice.equalsIgnoreCase("n")){
                                continueOrder = false;
                                System.out.println("Your order has been accepted!");
                                myBill.calculateBill(this);
                                myBill.displayBill();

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

        
    
}
