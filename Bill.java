public class Bill {
    private int billID;
    private double priceBeforeTax;
    private double tax;
    private double priceAfterTax;

    /*public Bill(int billID, double priceBeforeTax, double tax, double priceAferTax){
        this.billID = billID;
        this.priceBeforeTax = priceBeforeTax;
        this.tax = tax;
        this.priceAfterTax = priceAferTax; 
    }*/

    /*public Bill(int billID){
        this.billID = billID;
    }*/

    public void setBillID(int billID){
        this.billID = billID;
    }

    public void setPriceBeforeTax(double priceBeforeTax){
        this.priceBeforeTax = priceBeforeTax;
    }

    public void setTax(double tax){
        this.tax = tax;
    }

    public void setPriceAfterTax(double priceAferTax){
        this.priceAfterTax = priceAferTax;
    }

    public int getBillID(){
        return billID;
    }

    public double getPriceBeforeTax(){
        return priceBeforeTax;
    }

    public double getTax(){
        return tax;
    }

    public double getPriceAfterTax(){
        return priceAfterTax;
    }

    public void calculateBill(Order order){
        priceAfterTax = 0;

        for(OrderedItem item : order.getOrderedItems()){
            priceAfterTax += item.getOrderedItem().getPrice() * item.getQuantity();
        }

        priceBeforeTax = priceAfterTax / 1.21;
        tax = priceAfterTax - priceBeforeTax;
    }

    public void displayBill() {
        System.out.println("\n---------- YOUR BILL ----------");

        System.out.printf("Price before tax: EUR %.2f%n", priceBeforeTax);
        System.out.printf("Tax (21%%):        EUR %.2f%n", tax);
        System.out.println("-------------------------------");
        System.out.printf("Total to pay:      EUR %.2f%n", priceAfterTax);

        System.out.println("-------------------------------");
}
    
}
