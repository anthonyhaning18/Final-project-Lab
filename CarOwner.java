
/**
 * The CarOwner class represents a citizen who owns a car and has registration information.
 *
 * @author Anthony Haning, anthonyhaning@gmail.com
 * @version v1.0
 */
public class CarOwner extends Citizen
{
   private String license;
   private int month;
   private int year;
   
   /**
    * Default constructor that initializes
    * all values to default settings.
    */
   public CarOwner(){
       super();
       license = "Not Assigned";
       month = 0;
       year = 0;
   }
   
   /**
    * Constructor that creates a CarOwner object
    * with name, license, and registration date.
    * 
    * @param firstName The owner's first name
    * @param lastName The owner's last name
    * @param license The license plate number
    * @param month The registration month
    * @param year The registration year
    */
   public CarOwner(String firstName, String lastName, String license, int month, int year){
       super(firstName, lastName);
       this.license = license;
       this.month = month;
       this.year = year;
   }
   
   /**
    * Sets the license plate number.
    * 
    * @param license The new license plate number
    */
   public void setLicense(String license){
       this.license = license;
   }
   
   /**
    * Returns the license plate number.
    * 
    * @return The license plate number
    */
   public String getLicense(){
       return license;
   }
   
   /**
    * Sets the registration month.
    */
   public void setMonth(){
       this.month = month;
   }
   
   /**
    * Returns the registration month.
    * 
    * @return The registration month
    */
   public int getMonth(){
       return month;
   }
   
   /**
    * Sets the registration year.
    */

   public void setYear(){
       this.year = year;
   }
   
   /**
    * Returns the registration year.
    * 
    * @return The registration year
    */
   public int getYear(){
       return year;
   }
   
    /**
    * Returns the car owner's information
    * as a formatted String.
    * 
    * @return A formatted String containing owner information
    */
   public String toString(){
       String output = super.toString() + "\t\t" + license + "\t\t" + month + "/" + year;
       return output;
   }
}