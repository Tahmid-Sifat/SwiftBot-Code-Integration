package all_program;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;
import swiftbot.*;
import all_program.CommandExecutor;
import all_program.QRScanner;
import all_program.ValidateInput;
import all_program.ValidateCommand;
import all_program.LogFile;
import all_program.UltrasoundSensor;
import swiftbot.SwiftBotAPI;
   
public class SwiftBotCodeMain {
	/* This class is main control place for SwiftBot so it's responsible for entire execution flow:
	 *->Initialisation of SwiftBot API and variables. 
	 *->Scanning QR codes, validating inputs, executing movements, and handling program termination.
	 */
	//These are class attributes
    static SwiftBotAPI swiftBot;//Allows communication with the SwiftBot hardware. So that it can send movement commands, scan QR codes, and interact with sensors,controls it
    static List<String> movementHistory = new ArrayList<>(); // Keeps a record of all previous executed movement commands for logging and repeating movements.
    static LogFile logger;//Handles the creation of a log file and saves movement commands and execution times to it.
    static long startTime;//Starting time of this program so that it can write execution time.
    static UltrasoundSensor sensor;//Detects obstacles in front of SwiftBot and prevents movement if so.
    static Scanner scanner;//Reads user input from the UI command line.


    public static void main(String[] args) throws InterruptedException {
        /* This main method initialises SwiftBot API, sensors, scanner, logger. 
    	 *It displays the UI.
    	 *It allows for user input
    	 *InterruptedException handles if there is any interruptions to thread sleeping during movement.
    	 *Validates the QR code input to make sure it's in the correct command format.
    	 *Sends the validated commands to CommandExecutor, making the SwiftBot move.
    	 *Handles errors and incorrect inputs and manages program termination scanner.
    	 */
        try {
            swiftBot = new SwiftBotAPI(); // Initialises the API
            sensor = new UltrasoundSensor(swiftBot, 10.0); //Initialises Ultrasound Sensor so that it can detect an object that is 10 cm from SwiftBot.
            logger = new LogFile("C:\\SwiftBot\\LogFiles\\log_1.txt");//Initialises the LogFile
            scanner = new Scanner(System.in);  // Initialises the scanner
        } catch (Exception e) {
            System.out.println("ERROR: SwiftBot initialisation failed!");
            System.exit(1); // Ensures the program does not continue if it fails initialisation.
        }
        // This is ANSI escape codes used for adding colours to the text in command line.
        final String GREEN = "\u001B[32m"; 
        final String RESET = "\u001B[0m";  // This reset the text back to its original colour
        final String RED = "\u001B[31m"; 

        // Display Welcome Message as a UI in command line
        System.out.println("=====================================================================================================");
        System.out.println(" Welcome to SwiftBot Task 8: Navigate");
        System.out.println("=====================================================================================================");
        System.out.println("Instructions for creating and encoding a QR code:");
        System.out.println();
        System.out.println("Command Format Guide:");
        System.out.println("---------------------------------------------------------");
        System.out.println("  - F: MOVE FORWARD    |  - B: MOVE BACKWARD");
        System.out.println("  - R: TURN RIGHT      |  - L: TURN LEFT");
        System.out.println("  - T: REPEAT MOVEMENTS|  - W: WRITE LOG FILE");
        System.out.println("---------------------------------------------------------");
        System.out.println();
        System.out.println("1. Basic Command Format:");
        System.out.println("   - (F/B/R/L),speed(1-100),duration(1-6)");
        System.out.println("   - Example: B,50,6 -> Move backward at speed 50 for 6 seconds");
        System.out.println();
        System.out.println("2. Multiple Commands Format:");
        System.out.println("   - Commands must be separated by a semicolon ';'");
        System.out.println("   - Example: F,50,2;R,60,1 -> Move forward, then turn right");
        System.out.println();
        System.out.println("3. Repeat Previous Movements (T Command):");
        System.out.println("   - Format: T,(number of repetitions)");
        System.out.println("   - Example: T,3 Repeat the last 3 movements");
        System.out.println("   - Note: T cannot be the first command or part of a sequence.");
        System.out.println();
        System.out.println("4. Writing Log File (W Command):");
        System.out.println("   - Format: W");
        System.out.println("   - Example: W Save movement history to a log file");
        System.out.println("   - Note: W does not require speed or duration values.");
        System.out.println("=====================================================================================================");

        

        System.out.print(GREEN + ".......          .........          ..........          .........            .........\n" +
                "       ..........          .........           .........          .........            .........\n" + RESET +
                "        ____0___\n" +
                "       |       o|\n" +
                "       |_______o|\n" +
                "            0   \n" +
                GREEN + "........           .........          ........            ........           .........\n" +
                "         ........            .........           .........           ........            ........." + RESET + "\n\n");

        while (true) { //Continues looping until the user inputs X 
            System.out.println("-> Press 'X' to exit, or press Enter to continue.");
            String userInput = scanner.nextLine().trim(); // Reads user input

            if (userInput.equalsIgnoreCase("X")) { //Checks if user inputs X/x (case-insensitive)
                // Displays Exit Message as UI in command line 
                System.out.println("=============================================================");
                System.out.println("Program Termination:");
                System.out.println("=============================================================");
                System.out.println("Thank you for using SwiftBot Task 8: Navigate!");
                System.out.println("The program has ended...");
                System.out.println("=============================================================");
                System.out.println(GREEN + ".......          .........          ..........          .........            .........\n" +
                        "       ..........          .........           .........          .........            .........\n" + RESET +
                        "                                                                   ____0___\n" +
                        "                                                                  |       o|\n" +
                        "                                                                  |_______o|\n" +
                        "                                                                       0   \n" +
                        GREEN + "........           .........          ........            ........           .........\n" +
                        "         ........            .........           .........           ........            ........." + RESET + "\n\n");

                scanner.close(); // Close scanner before exiting
                System.out.println("Scanner closed. Program exiting...");
                break;  // Exit the loop 
            }

            // Scan and decode QR code
            System.out.println("Please get the QR ready for scanning.");
            System.out.println("Press ENTER when SwiftBot is ready to scan.");
            scanner.nextLine(); // Ensure scanner is still open

            System.out.println("Scanning QR Code...");
            String decodedQRText = QRScanner.scanQR(swiftBot); /*Calls the scanQR method from the QRScanner class 
            Stores the return value (a String) in the variable decodedQR. So that it stores the decoded text from the scanned QR code.*/


            if (decodedQRText == null) {  //Checks if the decodedQR variable is null
                System.out.println("No QR code detected. Try again.");
                continue; // Restart the loop for another scan
            }
 
            System.out.println("QR Code Decoded: " + decodedQRText); //If successful, it will show the decodedQR code to user 
            
           
            // Validate QR code input before executing movement using the ValidateInput class
            if (!ValidateInput.validate(decodedQRText)) {
            	System.out.println("=================================================================");
                System.out.println(                       "Error Message: ");
                System.out.println("=================================================================");
                System.out.println("Reason:"
                		+ "-> Each input needs to separated by a commar (,)"
                		+ "-> Ex: F" + RED + "," + RESET + "50" + RED + ","+ RESET + "2");
                System.out.println("Please try again.");
                continue;  // Restart the loop without closing scanner
            }
            // Validate QR code commands before executing movement using the ValidateCommand class
            if (!ValidateCommand.validate(decodedQRText)) {
            	System.out.println("=================================================================");
                System.out.println(                       "Error Message: ");
                System.out.println("=================================================================");
                System.out.println("Reason:"
                		            + "-> Please separate each command with ';'"
                		            + "-> Ex: F,50,2" + RED + ";" + RESET + "R,60,1");
                System.out.println("Please try again.");
                continue;  // Restart the loop without closing scanner
            }
           // Validates if there is more than 10 commands in a single sequence
            if (decodedQRText.split(";").length > 10) {
                System.out.println("Invalid input! Only up to 10 commands are allowed in a sequence. Please try again.");
                continue;  // Restart the loop
            }

            System.out.println("Valid input! Now it will excecute the movements..."); // If of all the input is valid, it will start moving
            
            // Execute movement using CommandExecutor class
            CommandExecutor.executeMovement(decodedQRText, swiftBot, movementHistory, logger);
        }
    }
}
