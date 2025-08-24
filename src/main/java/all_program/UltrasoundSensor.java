package all_program;
import swiftbot.SwiftBotAPI;

public class UltrasoundSensor {
	/*This class represents a sensor module for the SwiftBot
     * It detects obstacles using an Ultrasound sensor and prevents movement if an object is within 10 cm of SwiftBot
     * It works with the SwiftBotAPI to continuously check the distance ahead and determine if SwiftBot can move 
	 */
	//These are the class attributes
    private SwiftBotAPI swiftBot; //The SwiftBotAPI is used to interact with the SwiftBot hardware.
    private double detectionThreshold; //This determines the distance threshold (in cm) before the SwiftBot detects the obstacle
    public UltrasoundSensor(SwiftBotAPI swiftBot, double threshold) {
    	/* The purpose for constructor to initialises the Ultrasound sensor with a SwiftBotAPI instance and a detection threshold.
    	 * Parameters:swiftBot and threshold
    	 */
        this.swiftBot = swiftBot;
        this.detectionThreshold = threshold;
    }

    public boolean detectObstacle() {
    	/* This method use the SwiftBot's ultrasound sensor to detect obstacles in front of it 
    	 * Continuously reads the distance using swiftBot.useUltrasound() in the background 
    	 *  If the distance is below the threshold(10 cm), it will stop and checks and waits for object to be remove
    	 *  If no obstacle is detected, it will continue moving.
    	 */
        try {
            while (true) { // This loop make sure that there is continuous monitoring of any obstacles in its pathway.
                double distance = swiftBot.useUltrasound();
                if (distance < detectionThreshold) {
                    System.out.println("Obstacle detected! Please remove the object.");
                    swiftBot.stopMove();
                    Thread.sleep(500); // Ensures that there is an delay after the SwiftBot stops
                } else {
                    System.out.println("Path is clear, SwiftBot can continue.");
                    return false; // Return type: boolean and this means that there isn't any objects in the way 
                }
            }
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
            System.err.println("Ultrasound detection interrupted: " + e.getMessage());// It manages interruptions in the detection while loop and ensures the thread is properly interrupted.
        } catch (Exception e) {
            System.err.println("ERROR: Ultrasound sensor failed: " + e.getMessage()); // Catches unexpected failures in the ultrasound sensor
        }
        
        return true; // Return type: boolean and this means that there is an object detected
    }
}
