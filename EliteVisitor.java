package FINALCoursework;
/**
 * EliteVisitor is the sub class and it provides full details of the Elite Visitors attributes.
 * Author
 * Sadikshya Neupane
 * it extends the ArtGalleryVisitor class.
 */

public class EliteVisitor extends ArtGalleryVisitor{
private boolean assignedPersonalArtAdvisor;
private boolean exclusiveEventAccess;
public EliteVisitor (int visitorId, String fullName, String gender, String contactNumber, String registrationDate, double ticketCost, String ticketType){
        super(visitorId, fullName, gender, contactNumber, registrationDate, ticketCost, ticketType);// here, Super class has been call.
        //Intaalizing of the attribute.
        this.assignedPersonalArtAdvisor = false;
        this.exclusiveEventAccess = false;
    }
/**
 * it is the all the accessor methods.
 *it checks if the visitor is assigned with personal art advisor or not.
 * @return assignedPersonalArtAdvisor and exclusiveEventAccess
 */
    
public boolean isAssignedPersonalArtAdvisor(){
        return assignedPersonalArtAdvisor;
    }
public boolean isExclusiveEventAccess(){
        return exclusiveEventAccess;
    }
public boolean assignedPersonalArtAdvisor(){
        if(rewardPoints > 5000){
            this.assignedPersonalArtAdvisor= true;
        }
        return assignedPersonalArtAdvisor;
        
    }

public boolean exculsiveEventAccess(){
        if(assignedPersonalArtAdvisor = true){
            this.exclusiveEventAccess = true;
        }
        return exclusiveEventAccess;
    }
    /**
     * it is the override method of the buy product.
     * it checks if the visitor is active or not
     * it checks if the product is already purchased or not.
     */
  @Override
  public String buyProduct(String artworkName, double artworkPrice){
    if(isActive == true){// Checking of the vistior is active.
        
        if(this.artworkName == null || !artworkName.equals(this.artworkName)){//checking of the purchase of product.
            // Initialize of the purchase details.
            this.artworkName = artworkName;
            this.artworkPrice = artworkPrice;
            this.isBought = true;
            this.buyCount++;
            return ("Purchase Sucessfully");
        }else{
            return("Already been Purchased");
        }
    }else{
        return("Please Login Before Purchase");
    }
}

@Override
public double calculateDiscount(){
    if(!isBought){
        return 0.0;
    }
        discountAmount = artworkPrice * 0.40;// calculation of the 40 percentage discount.
        finalPrice = artworkPrice - discountAmount;
        return discountAmount;
    }


@Override
public double calculateRewardPoint(){
    if (isBought == true){
        this.rewardPoints += finalPrice * 10;//calculation of the rewardpoints with 10 perprice.
    }
    return rewardPoints;
}

@Override
public String generateBill(){
    if(isBought == true){
        String bill = ("......Elite Visitor Bill......\n" +
        "Visitor Id:" + visitorId +  "\n" +
        "Visitor Name:" +  fullName + "\n" +
        "Artwork Name: " + artworkName + "\n" +
        "Artwork Price: " + artworkPrice + "\n" +
        "Discount Amount:" + discountAmount + "\n" +
        "Final Price:" + finalPrice);
        return bill;
    }
    else{
        return("No purchase is made to generate Bill.");
    }
}

private void terminateVisitor(){
    if(isActive == false && assignedPersonalArtAdvisor == false){
        this.visitCount = 0;
        this.cancelCount = 0;
        this.rewardPoints = 0.0;
    }
}
/**
 * it cancels the product which have purchased by the visitor.
 */
@Override
public String cancelProduct(String artworkName, String cancellationReason){
if(cancelCount >= 3){//check if the cancel limit is finished.
    terminateVisitor();
    return ("Your Cancel limit have been fulfiiled.");
    
}
if(buyCount>0){
    if(artworkName.equals(this.artworkName)){
        this.artworkName = null;
        this.isBought = false;
    }
    else{
        return("Name is incorrect");
    }
    if(buyCount==0){
        return("you have to purchase a product to cancel");
    }
    this.refundableAmount = artworkPrice -(artworkPrice * 0.05);//calculation of refundamount with 5 percentage fee.
    this.rewardPoints -= finalPrice * 10;// rewards points decresement for the earn of the latest purchase.
    // Cancellation details , reason and refund update.
    this.cancelCount++;
    this.buyCount--;
    this.cancellationReason = cancellationReason;
    return("Item you have purchased is cancelled successfully.Refeundable amount is:" + this.refundableAmount + ("5% of yourcancellation fee deducted."));
    
}
else{
    return("please at first purchase the product");
}
}
/**
 * it displays the details of the elite visitor.
 */

@Override
public String display(){
    String details = super.display();// call for the superclass display method.
    // display of elite extra details.
    details =  details + (".....Elite Visitor extra details.....") + "\n";
    details = details + ("AssignedPersonalArtAdvisor:" + (assignedPersonalArtAdvisor? "Yes": "No")) + "\n";
    details = details + ("ExclusiveEventAccess:" + (exclusiveEventAccess? "Yes":"No")) +"\n";
    return details;
}
}
