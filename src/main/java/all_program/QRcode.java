// Parent class 

package all_program;
import java.awt.image.BufferedImage;
import java.util.Scanner;
import swiftbot.SwiftBotAPI;

public class QRcode
{ 
	// this is the super / parent 
    protected SwiftBotAPI swiftBot; // "protected" means only the child classes can use this variable 
    
    public QRcode (SwiftBotAPI swiftBot) {
        this.swiftBot = swiftBot;
    }

    // Method to scan and process QR codes
    public String[] ScanQRcode() {
        final String GREEN = "\033[32m"; // Green text
        final String RESET = "\033[0m"; // Reset to default colour

        Scanner in = new Scanner(System.in);
        System.out.println("\nPlease press 1 to scan the QR code and 2 to exit ");
        System.out.println("^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^");        
        
        int In = in.nextInt();
        long startTime = System.currentTimeMillis();
        long endTime = startTime + 10000; // 10 seconds in milliseconds

        if (In == 1) {
            while (System.currentTimeMillis() <= endTime) {
                System.out.println(GREEN + "\nPlease scan the QR code...\n\n" + RESET);
                int[] colours = {20, 255, 230};
                swiftBot.fillUnderlights(colours); // Turn on underlights for scanning

                // Capture and decode the QR code
                BufferedImage img = swiftBot.getQRImage();
                String decodedMessage = swiftBot.decodeQRImage(img);

                if (decodedMessage.isEmpty()) {
                	System.out.println("\n+_+_+_+_+_+_+_+_+_+_+_+_+_+_+_+_+_+_+_+_+_+_+_+_+_+_+_+_+_+_+_+_+_+_+_+_+_+");
	                System.err.println("+ Couldn't find any QR code. Please make sure it is in the right position.+");
	                System.out.println("+_+_+_+_+_+_+_+_+_+_+_+_+_+_+_+_+_+_+_+_+_+_+_+_+_+_+_+_+_+_+_+_+_+_+_+_+_+\n");
	                
	                continue ; // Skip to the next iteration if no QR code is found
                }

                System.out.println("\n\nThe QR contains: " + decodedMessage + "\n");
                String[] parts = decodedMessage.split(":"); // Split the decoded message into parts

                // Validate each part of the QR code
                boolean isValid = true;
                
                for (int i = 0; i < parts.length; i++) {
                    String part = parts[i];
                    
                    if (part.length() < 1 || part.length() > 2 || !part.toUpperCase().matches("[0-9A-F]{2}")) {
                    	System.out.println("\n+_+_+_+_+_+_+_+_+_+_+_+_+_+_+_+_+_+_+_+_+_+_+_+_+_+_+_+_+_+_+_+_+_+_+_+_+_+_+_+_+_+_+_+_+_+_+");
	                    System.err.println("+" + part + " is not a valid hexadecimal value. It must be exactly 2 characters (0-9, A-F). +");
	                    System.out.println("+_+_+_+_+_+_+_+_+_+_+_+_+_+_+_+_+_+_+_+_+_+_+_+_+_+_+_+_+_+_+_+_+_+_+_+_+_+_+_+_+_+_+_+_+_+_+\n");
	                    
	                    isValid = false;
                        
	                    break; // Exit the loop if any part is invalid
                    }
                }

                if (isValid) {
                    swiftBot.disableUnderlights(); // Turn off underlights after scanning
                    return parts; // Return the array of valid hexadecimal values
               
                } else {
                	System.out.println("\n+_+_+_+_+_+_+_+_+_+_+_+_+_+_+_+_+_+_+_+");
	                System.err.println("+ Invalid QR code. Please scan again. +");
	                System.out.println("+_+_+_+_+_+_+_+_+_+_+_+_+_+_+_+_+_+_+_+\n");
	                
	                break; // Exit the loop if the QR code is invalid
                }
            }
            
        } else if (In == 2) {
            System.err.println("!!!!! Exiting program... !!!!!");
            System.exit(0); // Exit the program if the user presses 2
       
        } else {
        	System.out.println("\n+_+_+_+_+_+_+_+_+_+_+_+_+_+_+_+_+_+_+_+_+_+");
	        System.err.println("+ Wrong button pressed, please try again. +");
	        System.out.println("+_+_+_+_+_+_+_+_+_+_+_+_+_+_+_+_+_+_+_+_+_+\n");
            
	        return ScanQRcode(); // Recursively call the method if the user presses an invalid button
        }

        in.close();
        return null; // Return null if the loop times out or an invalid QR code is scanned
    }
}


