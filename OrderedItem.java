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


}
