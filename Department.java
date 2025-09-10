public class Department extends Store{
    private String productName;
    private double markedPrice;
    private double sellingPrice;
    private boolean isInSales;
    
    //Constructor
    public Department(int storeId, String storeName, String location, String openingHour, double totalSales, double totalDiscount, String productName,
    double markedPrice) {
        super(storeId, storeName, location, openingHour);
        super.setTotalSales(totalSales);
        super.setTotalDiscount(totalDiscount);
        this.productName=productName;
        this.markedPrice=markedPrice;
        this.sellingPrice=0;
        this.isInSales=true;
    }
    
    //Accessor methods
    public String getProductName(){
        return productName;
    }
    public double getMarkedPrice(){
        return markedPrice;        
    }
    public double getSellingPrice(){
        return sellingPrice;
    }
    public boolean getIsInSales(){
        return isInSales;
    }
    
    //Mutator method for marked price
    public void setMarkedPrice(double newMarkedPrice){
        markedPrice= newMarkedPrice;
    }
    
    //Method to calculate discount price and selling price
    public void calculateDiscountPrice(boolean isInSales, double markedPrice){
        double discount;
        if(this.getIsInSales()){
            discount=0;
            if(markedPrice>=5000){
                discount=0.20;
            }else if(markedPrice>=3000){
                discount=0.10;
            }else if(markedPrice>=1000){
                discount=0.05;
            }else if (markedPrice< 1000) {
                discount=0;
            }
        }
        else{
            discount = 0;
        }
        sellingPrice=markedPrice-(markedPrice*discount);
        super.setTotalDiscount(discount*markedPrice);
        super.setTotalSales(sellingPrice);//Assuming selling price is added to total sales
        isInSales=false;
    }
    
    //Display method
    public void display(){
        super.display();
        if(isInSales){
            System.out.println("Product Name:"+ this.getProductName());
            System.out.println("Marked Price:"+ this.getMarkedPrice());
        }else{
            System.out.println("Product Name:"+ this.getProductName());
            System.out.println("Selling Price:"+ this.getSellingPrice());
        }
    }
}
