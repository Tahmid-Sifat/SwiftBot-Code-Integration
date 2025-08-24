package all_program;
import java.awt.image.BufferedImage;
import swiftbot.SwiftBotAPI;
import swiftbot.*;

public class QRScanner {
	//This class is responsible for scanning QR codes using the SwiftBot's camera within a time limit, decoding them, and returning the decoded message.
	
    public static String scanQR(SwiftBotAPI swiftBot) {
    	/*Scans and decodes a QR code using the SwiftBot camera.
    	 *Parameter: swiftbot
    	 *Return type: String and null
    	 */
    	//These are class attributes 
        long startTime = System.currentTimeMillis(); //Stores the time when the scanning process begins.
        long endTime = startTime + 10000; // Stores the time at which the scanning process will stop around 10 seconds

        System.out.println("Starting 10 seconds timer to scan a QR code");

        try {
            while (System.currentTimeMillis() < endTime) { //Ensures that the scanning loop runs for up to 10 seconds before time out
                BufferedImage img = swiftBot.getQRImage(); //Captures an image from the SwiftBot's camera for QR code processing
                String decodedMessage = swiftBot.decodeQRImage(img);// Uses the SwiftBot API to decode the captured image and extract the QR message

                if (decodedMessage != null && !decodedMessage.isEmpty()) { //Checks if a valid QR code was found in the image
                    System.out.println("SUCCESS: QR code found");
                    System.out.println("Decoded message: " + decodedMessage);
                    return decodedMessage; // Return the scanned QR code if successful
                }

                // Checking to find the QR code
                Thread.sleep(1000);//Waits for 1 second before trying another scan 
                System.out.println("No QR Code found. Try adjusting distance and please try again.");
            }
        } catch (InterruptedException e) { //Handles any interruption that might happen during the QR code scanning process.
			Thread.currentThread().interrupt();
			System.err.println("Error during QR code detection: " + e.getMessage());
		}
        System.out.println("ERROR: No QR Code found in 10 seconds.");
        return null;
    }
}
