package FINALCoursework;
/**
 * Artgallery is the abstract class and it provides full details of the Art Gallery Visitors attributes.
 * Author
 * Sadikshya Neupane
 * it is the abstract class.
 */
public abstract class ArtGalleryVisitor{
/**
 * protected access modifier used for the sub class to access the attributes.
 */
    protected int visitorId;
    protected String fullName;
    protected String gender;
    protected String contactNumber;
    protected String registrationDate;
    protected double ticketCost;
    protected String ticketType;
    protected int visitCount;
    protected double rewardPoints;
    protected final int cancelLimit;
    protected int cancelCount;
    protected String cancellationReason;
    protected double refundableAmount;
    protected boolean isActive;
    protected  boolean isBought;
    protected int buyCount;
    protected double finalPrice;
    protected double discountAmount;
    protected String artworkName;
    protected double artworkPrice;
    /** 
     * Here,constructor has been used.
     *it takes parameters as input.
     */
    public ArtGalleryVisitor(int visitorId, String fullName, String gender, String contactNumber, String registrationDate,
         double ticketCost, String ticketType){
             // intalizing parameters.
             this.visitorId = visitorId;
             this.fullName = fullName;
             this.gender = gender;
             this.contactNumber = contactNumber;
             this.registrationDate = registrationDate;
             this.ticketCost = ticketCost;
             this.ticketType = ticketType;
             // intializing the attributes to 0.
             this.visitCount = 0;
             this.rewardPoints = 0;
             this.cancelCount = 0;
             this.buyCount = 0;
             this.discountAmount = 0;
             this.finalPrice = 0;
             this.refundableAmount = 0;
             /**
              * setting isActive and isBought to false.
              * cancellationReason to empty and with the cancelLimit upto 3.
              */
             this.isActive = false;
             this.isBought = false;
            this.cancellationReason = "";
            this.cancelLimit = 3;  
         }
    /**
     * in there it is the all the access methods.
     * it returns the attributes.
     * @return
     */
    public int getvisitorId(){
             return visitorId;
         }
    public String getFullName(){
             return fullName;
         }
     public String getGender(){
         return gender;
     }
     public String getContactNumber(){
         return contactNumber;
     }
     public String getregistrationDate(){
         return registrationDate;
     }
     public double getticketCost(){
         return ticketCost;
     }
     public String getticketType(){
         return ticketType;
     }
     public int getvisitCount(){
         return visitCount;
     }
     public double getrewardPoints(){
         return rewardPoints;
     }
     public final int getcancelLimit(){
         return cancelLimit;
     }
     public int getcancelCount(){
         return cancelCount;
     }
     public String getcancellationReason(){
         return cancellationReason;
     }
     public double getrefundableAmount(){
         return refundableAmount;
     }
     public boolean getisActive(){
         return isActive;
     }
     public boolean getisBought(){
         return isBought;
     }
     public int getBuyCount(){
         return buyCount;
     }
     public double getFinalPrice(){
         return finalPrice;
     }
     public double getDiscountAmount(){
         return discountAmount;
     }
     public String getArtworkName(){
         return artworkName;
     }
     public double getArtworkPrice(){
         return artworkPrice;
     }
     /**
      * it is known as the mutator methods simply setter methods
       * used to set the value of the attributes.
      * @param fullName
      */
     public void setfullName(String fullName){
         this.fullName = fullName;
     }
     public void setgender(String gender){
         this.gender = gender;
     }
     public void setcontactNumber(String contactNumber){
         this.contactNumber = contactNumber;
     }
     
     public void logVisit(){// methods
         visitCount++;
         System.out.println("Visit login is Successfull. Total Visits:" + visitCount);
         isActive = true;
     }
     // Abatract Methods
     public abstract String buyProduct(String artworkName, double artworkPrice);
     
     public abstract double calculateDiscount();
     
     public abstract double calculateRewardPoint();
     public abstract String cancelProduct(String artworkName, String cancellationReason);
     public abstract String generateBill();
     // Here,displaying list of visitor details.
    public String display(){
        return ("Visitor ID: " + visitorId + "\n" + "Name: " + fullName + "\n" + "Gender: " + gender +"\n" + "Contact Number: " + contactNumber + "\n" +" Registration Date: "
        + registrationDate + "\n" + "Ticket Type: " + ticketType + "\n" +"Ticket Price: " + ticketCost + "\n");
    }
    }
