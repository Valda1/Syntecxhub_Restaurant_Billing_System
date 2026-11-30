public class Order {
    private int orderID;
    private String menuItem;
    private double price;

    public Order(int orderID, String menuItem, double price){
        this.orderID = orderID;
        this.menuItem = menuItem;
        this.price = price;
    }

    public void setOrderID(int orderID){
        this.orderID = orderID;
    }

    public void setMenuItem(String menuItem){
        this.menuItem = menuItem;
    }

    public void setPrice(double price){
        this.price = price;
    }

    public int getOrderID(){
        return orderID;
    }

    public String getManuItem(){
        return menuItem;
    }

    public double getPrice(){
        return price;
    }
    
}
