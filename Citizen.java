
/**
 * The Citizen class stores a citizen's first and last name.
 *
 * @author Anthony Haning, anthonyhaning@gmail.com
 * @version v1.0
 */
public class Citizen
{
    private String firstName;
    private String lastName;
    
    /**
     * Default constructor that initializes the names
     * to "No Name".
     */
    public Citizen(){
        firstName = "No Name";
        lastName = "No Name";
    }
    
    /**
     * Constructor that creates a Citizen object
     * with a first and last name.
     * 
     * @param firstName The citizen's first name
     * @param lastName The citizen's last name
     */
    public Citizen(String firstName, String lastName){
        this.firstName = firstName;
        this.lastName = lastName;
    }
    
    /**
     * Sets the citizen's first name.
     * 
     * @param firstName The new first name
     */
    public void setFirstName(String firstName){
        this.firstName = firstName;
    }
    
    /**
     * Sets the citizen's last name.
     * 
     * @param lastName The new last name
     */
    public void setlastName(String lastName){
        this.lastName = lastName;
    }
    
     /**
     * Returns the citizen's full name.
     * 
     * @return The first and last name as a String
     */
    public String toString(){
        return firstName + " " + lastName;
    }
}