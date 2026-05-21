import java.io.*;
import java.util.Arrays;
/**
 * The RegDemo class demonstrates the vehicle registration program.
 *
 * @author Anthony Haning, anthonyhaning@gmail.com
 * @version v1.0
 * @since (05/21/26)
 */
public class RegDemo
{
    /**
     * The main method runs the registration program.
     * 
     * @param args Command line arguments
     * @throws IOException If a file error occurs
     */
    public static void main(String[] args) throws IOException{
        int size;
        RegistrationMethods dmv = new RegistrationMethods();
        dmv.setFileNames();
        size = dmv.getArraySize();
        CarOwner[] ltState = new CarOwner[size];
        dmv.processTextToArray(ltState);
        dmv.printArrayToFile("List of car owners", ltState);
        CarOwner[] overDue = dmv.flagOverDueOwners(ltState);
        dmv.printArrayToFile("Owners with expired registration", overDue);
        CarOwner[] almostDue = dmv.flagAlmostDueOwners(ltState);
        dmv.printArrayToFile("Owners with registration expireing in 3 months or less", almostDue);
        System.out.println("The output file can be found at: " + dmv.getOutputFileName());
    }
}