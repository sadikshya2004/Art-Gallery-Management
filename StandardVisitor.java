package FINALCoursework;
/**
 * StandardVisitor is the sub class and it provides full details of the Standard Visitors attributes.
 * Author
 * Sadikshya Neupane
 * it extends the artgalleryvistior class.
 */

public class StandardVisitor extends ArtGalleryVisitor{
    // private attributes 
private boolean isEligibleForDiscountUpgrade;
private final int visitLimit ;
private float discountPercent;
    
public StandardVisitor(int visitorId, String fullName, String gender, String contactNumber, String registrationDate, double ticketCost, String ticketType){
        // it is calling of super class.
        super(visitorId, fullName, gender, contactNumber, registrationDate, ticketCost, ticketType);
        // initilaize of the attributes.
        this.visitLimit = 5;
        this.discountPercent = 0.10f;
        this.isEligibleForDiscountUpgrade = false;
    }
    /**
     * it is all the access methods
     * @return visitLimit, discountPercent and isEligibleForDiscountUpgrade
     */
public final int getvisitLimit(){
        return visitLimit;
    }
public float getDiscountPercent(){
        return discountPercent;
    } 
public boolean getisEligibleForDiscountUpgrade(){
        return isEligibleForDiscountUpgrade;
    }
public boolean checkDiscountUpgrade(){
        if(visitCount >= visitLimit){
            this.isEligibleForDiscountUpgrade = true;
            this.discountPercent = 0.15f;
        }
        else{
            this.isEligibleForDiscountUpgrade = false;
        }
        return isEligibleForDiscountUpgrade;
    } 
@Override
    public String buyProduct(String artworkName, double artworkPrice){
        // checking if Visitor is active or not.
        if(isActive == true){
            if(this.artworkName == null && !artworkName.equals(this.artworkName)){// checking of the purchase which have done before or not.
                //initliaze of purchase details.
                this.artworkName = artworkName;
                this.artworkPrice = artworkPrice;
                this.isBought = true;
                this.buyCount++;
                return ("purchase is Sucess");
                
            } else{
                return ("This product is already been purchased");
            }
            
        }else{
            return ("Please Login Before Purchase");
        }
        
    } 
@Override
    public double calculateDiscount(){
        if(!isBought){
            return 0.0;
        }
        checkDiscountUpgrade();
        discountAmount = artworkPrice * discountPercent;// calculation of the discount amt and final price.
        finalPrice = artworkPrice - discountAmount;
        return discountAmount;
    } 
@Override
    public double calculateRewardPoint(){
        if(isBought == true){
            this.rewardPoints += finalPrice * 5;
        }
        
        return rewardPoints;
    } 
@Override
  public  String generateBill(){
        if(isBought==true){
            // displaying of standard bill.
            String bill = ("....Standard Visitor Bill....\n" +"Visitor Id: " + visitorId + "\n" +"Visitor Name: " + fullName + "\n" +
                          "Artwork Name: " + artworkName + "\n" +
                          "Artwork Price: " + artworkPrice + "\n" +
                          "Discount Amount: " + discountAmount + "\n" +
                          "Final Price: " + finalPrice + "\n");
            return bill;
        }else{
            return("No purchase of product is made to generate bill.");
        }
    }
private void terminateVisitor(){
        if(isActive == false && isEligibleForDiscountUpgrade == false){
            this.visitCount = 0;
            this.cancelCount = 0;
            this.rewardPoints = 0;
        }
    } 
    /**
     * it cancels the product .
     * it also check if the cancel limit is meet or not.
     * it also check if the product is purchased or not.
     * it also check if the name of the product is correct or not.
     * it also calculate the refundable amount and deduct the reward points.
     */
@Override
    public String cancelProduct(String artworkName, String cancellationReason){
          if (cancelCount >= 3) {
            terminateVisitor();
            return ("You have fulfilled the limit of cancellation.");
        }
        if (buyCount <= 0) {
            return ("There is no pruchase to cancel");
        }
        if (this.artworkName == null || !this.artworkName.equals(artworkName)) {
            return ("Name of your product is incorrect");
        }
        double refundableAmount = artworkPrice - (artworkPrice * 0.10);
        rewardPoints -= finalPrice * 5;
        
        this.artworkName = null;
        this.isBought = false;
        this.cancelCount++;
        this.buyCount--;
        this.cancellationReason = cancellationReason;
        return ("Your purchase have been cancelled.Your refaundable amount:" + refundableAmount +"(10% of your cancellation fee deducted)");
        
    }  
    @Override
    public String display(){
         String details = super.display();// call of the super class display method.
        // display extra details of visitor.
        details = details + ("....Standard Visitor Extra Details....\n" +
        "Is Eligible For Discount Upgrade:" + (isEligibleForDiscountUpgrade? "Yes": "No") + "\n"+
        "Visit Limit: " + visitLimit + "\n"+
        "Discount Percent: " + discountPercent+ "\n");
        return details;
}
}
