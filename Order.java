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

            int quantity = 0;
            boolean validQuantity = false;

            while(!validQuantity){
                System.out.println("How many of this menu item would you like to order?");
                String quantityInput = scanner.nextLine().trim();

                try{
                    quantity = Integer.parseInt(quantityInput);

                    if(quantity > 0){
                        validQuantity = true;
                    }else{
                        System.out.println("Quantity must be greater than 0.");
                    }
                }catch(NumberFormatException e){
                    System.out.println("Invalid input! Please enter a whole number.");
                }
            }

            boolean found = false;

                    for (Item item : menuItems){
                        if(item.getName().equalsIgnoreCase(orderedItem)){
                            found = true;

                            OrderedItem orderItem = new OrderedItem(item, quantity);
                            orderedItems.add(orderItem);
                            System.out.println("Item successfully added to your order!");
                            System.out.println(" ");

                            while(true){
                                System.out.println("Would you like to order something else? y/n");
                                String choice = scanner.nextLine();

                                if(choice.equalsIgnoreCase("y")){
                                    continueOrder = true;
                                    break;
                                }else if(choice.equalsIgnoreCase("n")){
                                    continueOrder = false;
                                    System.out.println("Your order has been accepted!");
                                    myBill.calculateBill(this);
                                    myBill.displayBill();
                                    break;
                                }else{
                                    System.out.println("Invalid choice! Please enter y or n.");
                                }


                            }

                
                        }

                    }

                            if (!found) {
                                System.out.println("Sorry, this item is not in our menu!");
                                continue;
                            }

            }
    }

    public ArrayList<OrderedItem> getOrderedItems(){
        return orderedItems;
    }

        
    
}
