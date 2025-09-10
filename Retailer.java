

public class Retailer extends Store{
    private int VATInclusivePrice;
    private int loyaltyPoint;
    private boolean isPaymentOnline;
    private String purchasedYear;
    
    //Constructor
    public Retailer(int storeId, String storeName, String location, String openingHour, double totalSales, double totalDiscount, int VATInclusivePrice,
    boolean isPaymentOnline, String purchasedYear){
        super(storeId, storeName, location, openingHour);
        super.setTotalSales(totalSales);
        super.setTotalDiscount(totalDiscount);
        this.VATInclusivePrice=VATInclusivePrice;
        this.isPaymentOnline=isPaymentOnline;
        this.purchasedYear=purchasedYear;
        this.loyaltyPoint=0;
    }
    
    //Accessor methods
    public int getVATInclusivePrice(){
        return VATInclusivePrice;
    }
    public boolean getIsPaymentOnline(){
        return isPaymentOnline;
    }
    public int getLoyaltyPoint(){
        return loyaltyPoint;
    }
    public String getPurchasedYear(){
        return purchasedYear;
    }
    
    //Mutator method for isPaymentOnline
    public void setIsPaymentOnline(boolean newIsPaymentOnline){
        isPaymentOnline= newIsPaymentOnline;
    }
    
    //Method to set loyalty point
    public void setLoyaltyPoint(boolean newIsPaymentOnline, int newVATInclusivePrice){
        if(newIsPaymentOnline){
            loyaltyPoint=(int)(0.01*newVATInclusivePrice);
        }
    }
    
    //Method to remove product
    public void removeProduct(){
        if(loyaltyPoint==0 && (purchasedYear.equals("2020") || purchasedYear.equals("2021") || purchasedYear.equals("2022"))) {
            VATInclusivePrice= 0;
            loyaltyPoint= 0;
            this.setIsPaymentOnline(false);
        }
    }
    
    //Display method
    public void display(){
        super.display();
        if(VATInclusivePrice!=0){
            System.out.println("VAT Inclusive Price:"+ this.getVATInclusivePrice());
            System.out.println("Loyalty Point:"+ this.getLoyaltyPoint());
            System.out.println("Purchased Year:"+ this.getPurchasedYear());
        }else{
            System.out.println("Product has been removed.");
        }
    }
}
