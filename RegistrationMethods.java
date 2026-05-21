import java.util.Scanner;
import java.io.*;
import java.util.Arrays;
/**
 * The RegistrationMethods class processes vehicle registration data from a CSV file.
 *
 * @author Anthony Haning, anthonyhaning@gmail.com
 * @version v1.0
 */
public class RegistrationMethods
{
    private String inputFileName;
    private String outputFileName;
    public static final int REG_MONTH = 4;
    public static final int REG_YEAR = 2025;

    /**
     * Prompts the user for input and output file locations.
     */
    public void setFileNames(){
        Scanner keyboard = new Scanner(System.in);
        File file;
        System.out.println("provide the location of the csv file to be processed (registration.csv): ");
        inputFileName = keyboard.nextLine();
        file = new File(inputFileName);
        while(!file.exists()){
            System.out.println("Incorrect location, provide the location of the csv file to be processed (registration.csv): ");
            inputFileName = keyboard.nextLine();
            file = new File(inputFileName);
        }
        System.out.println("Provide a location for the output (/Users/mrninja76/Desktop/Java Labs/Final project Lab/output.txt): ");
        outputFileName = keyboard.nextLine();
    }

     /**
     * Counts the number of records in the CSV file.
     * 
     * @return The number of records in the file
     * @throws IOException If the file cannot be read
     */
    public int getArraySize() throws IOException{
        int counter = 0;
        String line;
        File file = new File(inputFileName);
        Scanner input = new Scanner(file);
        line = input.nextLine();
        while(input.hasNextLine()){
            line = input.nextLine();
            counter++;
        }
        input.close();
        return counter;
    }

     /**
     * Reads registration data from the file
     * and stores it into an array of CarOwner objects.
     * 
     * @param inArray The array to store CarOwner objects
     * @throws IOException If the file cannot be read
     */
    public void processTextToArray(CarOwner[ ] inArray) throws IOException{
        int index = 0;
        String line;
        File file = new File(inputFileName);
        Scanner input = new Scanner(file);
        line = input.nextLine();
        while(input.hasNextLine()){
            line = input.nextLine();
            String [] tokens = line.split(",");
            String last = tokens[0];
            String first = tokens[1];
            String license = tokens[2];
            int month = Integer.parseInt(tokens[3]);
            int year = Integer.parseInt(tokens[4]);
            inArray[index] = new CarOwner(first, last, license, month, year);
            index++;
        }
        input.close();
    }

     /**
     * Prints an array of CarOwner objects
     * to the output file.
     * 
     * @param inMsg The heading message for the output
     * @param inArray The array of CarOwner objects to print
     * @throws IOException If the file cannot be written to
     */
    public void printArrayToFile(String inMsg, CarOwner[ ] inArray) throws IOException{
        FileWriter file = new FileWriter(outputFileName, true);
        PrintWriter outputStream = new PrintWriter(file);
        outputStream.println(inMsg);
        for(CarOwner owner:inArray)
            outputStream.println(owner);
        outputStream.println();
        outputStream.close();
    }

    /**
     * Finds owners whose registration
     * has expired by more than 12 months.
     * 
     * @param inArray The array of CarOwner objects
     * @return An array containing overdue owners
     */
    public CarOwner [] flagOverDueOwners(CarOwner[] inArray){
        int totalMonths = REG_YEAR*12 + REG_MONTH;
        int counter = 0;
        int index = 0;
        for (int i = 0; i<inArray.length;i++){
            if (totalMonths - (inArray[i].getYear()*12+inArray[i].getMonth())>12)
                counter++;
        }
        CarOwner[] temp = new CarOwner[counter];
        for (int i = 0; i<inArray.length;i++){
            if (totalMonths - (inArray[i].getYear()*12+inArray[i].getMonth())>12){
                temp[index] = inArray[i];
                index++;
            }
        }
        return temp;
    }

    /**
     * Finds owners whose registration
     * will expire within 3 months.
     * 
     * @param inArray The array of CarOwner objects
     * @return An array containing owners almost due
     */
    public CarOwner [] flagAlmostDueOwners(CarOwner[] inArray){
        int totalMonths = REG_YEAR*12 + REG_MONTH;
        int counter = 0;
        int index = 0;
        for (int i = 0; i<inArray.length;i++){
            if (totalMonths - (inArray[i].getYear()*12+inArray[i].getMonth())>=10 && 
            totalMonths - (inArray[i].getYear()*12+inArray[i].getMonth())<=12)
                counter++;
        }
        CarOwner[] temp = new CarOwner[counter];
        for (int i = 0; i<inArray.length;i++){
            if (totalMonths - (inArray[i].getYear()*12+inArray[i].getMonth())>=10 && 
            totalMonths - (inArray[i].getYear()*12+inArray[i].getMonth())<=12){
                temp[index] = inArray[i];
                index++;
            }
        }
        return temp;
    }

     /**
     * Returns the output file name.
     * 
     * @return The output file name
     */
    public String getOutputFileName(){
        return outputFileName;
    }
}