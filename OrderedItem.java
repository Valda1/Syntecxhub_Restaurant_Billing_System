import java.util.Scanner;

public class OrderedItem {
    private Item orderedItem;
    private int quantity;

    public OrderedItem(Item orderedItem, int quantity){
        this.orderedItem = orderedItem;
        this.quantity = quantity;
    }

    public void setOrderedItem(Item orderedItem){
        this.orderedItem = orderedItem;
    }

    public void setQuantity(int quantity){
        this.quantity = quantity;
    }

    public Item getOrderedItem(){
        return orderedItem;
    }

    public int getQuantity(){
        return quantity;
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

                OrderedItem order = new OrderedItem(item, quantity);

                break;
            }else{
                System.out.println("Sorry, this item is not in our menu! Please choose something else!");
            }

        }
    }


}
