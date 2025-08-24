
package all_program;

import java.awt.image.BufferedImage;
import java.io.FileWriter;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

import swiftbot.Button;
import swiftbot.SwiftBotAPI;

public class DRAW_SHAPEnew {

    private static List<String> drawnShapes = new ArrayList<>(); // To store drawn shapes for logging
    private static final int DRAW_SPEED = 60; // Speed for drawing shapes (60% of max speed)
    private static final int DRAW_SPEEDL = 85; // Speed for drawing shapes (85% of max speed)
    private static final double VELOCITY = 26.0; // Velocity at speed (80, 80) in cm/s, from the speed test
    static SwiftBotAPI swiftBot;
    private static boolean terminateCheck = false; // Flag to check if termination is asked for

    public static void main(String[] args) {
        try {
        	System.out.println("***************************************************************************************************");
            swiftBot = new SwiftBotAPI(); // The swiftbots API
            System.out.println("_      __    __                   __       __  __       ___                  ______                                                 \n"
            		+ "| | /| / /__ / /______  __ _  ___ / /____  / /_/ /  ___ / _ \\_______ __    __/ __/ /  ___ ____  ___ ___  _______  ___ ________ ___ _ \n"
            		+ "| |/ |/ / -_) / __/ _ \\/  ' \\/ -_) __/ _ \\/ __/ _ \\/ -_) // / __/ _ `/ |/|/ /\\ \\/ _ \\/ _ `/ _ \\/ -_) _ \\/ __/ _ \\/ _ `/ __/ _ `/  ' \\\n"
            		+ "|__/|__/\\__/_/\\__/\\___/_/_/_/\\__/\\__/\\___/\\__/_//_/\\__/____/_/  \\_,_/|__,__/___/_//_/\\_,_/ .__/\\__/ .__/_/  \\___/\\_, /_/  \\_,_/_/_/_/\n"
            		+ "                                                                                        /_/      /_/            /___/                \n"
            		+ "");
            System.out.println("***************************************************************************************************");

            // Let the X button to terminate the program
            swiftBot.disableButton(Button.X); // Disable the button before enabling
            swiftBot.enableButton(Button.X, () -> {
                swiftBot.disableButton(Button.X); // Disable the button after press
                System.out.println("\n| >>>>> X button pressed. Initiating termination...  <<<<< | \n");
                terminateCheck = true; // Set termination flag
                terminateProgram(); // Call termination process
            });

            Scanner scanner = new Scanner(System.in); 
            System.out.println("SwiftBot Shape Drawer Program");
            System.out.println("******************************");

            while (!terminateCheck) { // Continue until termination is requested
                System.out.println("Please scan a QR code to draw a shape.");
                String qrCode = scanQRCode(); // Use SwiftBot API to scan QR code, calling the scan QR method

                if (qrCode.equalsIgnoreCase("exit")) { // Making it case insensitive
                    System.out.println("Exiting program...");
                    System.out.println("********************");
                    break;
                }

                if (validateQRCode(qrCode)) { // Validating QR code
                    drawShapes(qrCode);

                    // Ask the user if they want to scan another QR code or exit
                    System.out.println("Press 1 to scan another QR code or 2 to exit.");
                    int choice = scanner.nextInt();
                    if (choice == 2) {
                        System.out.println("Exiting program...");
                        System.out.println("********************");
                        break;
                    } else if (choice != 1) {
                        System.out.println("Invalid choice. Exiting program...");
                        System.out.println("***********************************");
                        break;
                    }
                } else {
                    System.out.println("Invalid QR code. Please try again.");
                    System.out.println("************************************");
                }
            }

            // Log the results before exiting
            logResults();
        } catch (Exception e) {
            System.err.println("Error initializing SwiftBot: " + e.getMessage());
            System.out.println("************************************************");
            e.printStackTrace();
        } finally {
            if (swiftBot != null) {
                try {
                    swiftBot.disableUnderlights(); // Ensure underlights are turned off
                    swiftBot.move(0, 0, 0); // Ensure the bot stops moving - threading
                } catch (Exception e) {
                    System.err.println("Error cleaning up SwiftBot: " + e.getMessage());
                    System.out.println("***********************************************");
                }
            }
        }
    }

    // Method to scan QR code using SwiftBot API
    private static String scanQRCode() {
        while (true) { // While loop
            try {
                System.out.println("QR code is being scanned");
                System.out.println("*********************");
                BufferedImage img = swiftBot.getQRImage(); // Capture image from SwiftBot camera
                if (img == null) {
                    System.out.println("Error: Unable to capture image. Please check the camera.");
                    System.out.println("*********************************************************");
                    continue; // Retry scanning, validation 2
                }

                String QRin = swiftBot.decodeQRImage(img); // Decode the QR code with built-in SwiftBot method
                if (QRin.isEmpty()) {
                    System.out.println("No QR code detected. Please try again.");
                    System.out.println("**************************************");
                    continue; // Retry scanning
                }

                System.out.println("QR code has been scanned succesfully: " + QRin);
                System.out.println("***************************");
                return QRin; // Return the decoded QR code
            } catch (Exception e) {
                System.err.println("Error scanning QR code: " + e.getMessage());
                System.out.println("******************************************");
                System.out.println("Please try again.");
                System.out.println("******************");
            }
        }
    }

    // Method to validate QR code
    private static boolean validateQRCode(String qrCode) {
        try {
            String[] shapes = qrCode.split("&");
            if (shapes.length > 5) {
                System.out.println("Error: Maximum of 5 shapes allowed per QR code.");
                System.out.println("************************************************");
                return false;
            }

            for (String shape : shapes) { // For each loop (learn this)
                String[] parts = shape.split("-"); // Splitting the string we scanned using split method
                if (parts.length < 2) {
                    System.out.println("Error: Invalid shape format.");
                    System.out.println("****************************");
                    return false;
                }

                char shapeType = parts[0].toUpperCase().charAt(0); // Again making it case insensitive
                if (shapeType != 'S' && shapeType != 'T') {
                    System.out.println("Error: Invalid shape type. Use 'S' for square or 'T' for triangle.");
                    System.out.println("******************************************************************");
                    return false;
                }

                if (shapeType == 'S' && parts.length != 2) {
                    System.out.println("Error: Square requires exactly one side length.");
                    System.out.println("************************************************");
                    return false; // Validation 3
                }

                if (shapeType == 'T' && parts.length != 4) {
                    System.out.println("Error: Triangle requires three side lengths.");
                    System.out.println("*********************************************");
                    return false; // Validation 4
                }

                // Validate side lengths
                for (int i = 1; i < parts.length; i++) {
                    try {
                        int length = Integer.parseInt(parts[i]);
                        if (length < 15 || length > 85) {
                            System.out.println("Error: Side length must be between 15 and 85 cm.");
                            System.out.println("*************************************************");
                            return false;
                        }
                    } catch (NumberFormatException e) {
                        System.out.println("Error: Side length must be a valid integer.");
                        System.out.println("*******************************************");
                        return false;
                    }
                }

                // Additional validation for triangles
                if (shapeType == 'T') {
                    int a = Integer.parseInt(parts[1]); // Converting char to int
                    int b = Integer.parseInt(parts[2]);
                    int c = Integer.parseInt(parts[3]);
                    if (!isValidTriangle(a, b, c)) {
                        System.out.println("Error: Invalid triangle side lengths.");
                        System.out.println("**************************************");
                        return false; // Checking if it's a valid triangle, if not, then making the flag false
                    }
                }
            }

            return true;
        } catch (Exception e) {
            System.err.println("Error validating QR code: " + e.getMessage());
            System.out.println("*******************************************");
            return false;
        }
    }

    // Method to check if triangle sides are valid
    private static boolean isValidTriangle(int a, int b, int c) {
        return (a + b > c) && (a + c > b) && (b + c > a); // Checking if it's a valid triangle or not
    }

    // Method to draw shapes
    private static void drawShapes(String qrCode) {
        try {
            int[] color = {0, 255, 0}; // Green color
            swiftBot.fillUnderlights(color);
            String[] shapes = qrCode.split("&"); // Split method again 
            for (String shape : shapes) { // For each loop again 
                String[] parts = shape.split("-");
                char shapeType = parts[0].toUpperCase().charAt(0);

                if (shapeType == 'S') {
                    int sideLength = Integer.parseInt(parts[1]);
                    drawSquare(sideLength);
                } else if (shapeType == 'T') {
                    int a = Integer.parseInt(parts[1]);
                    int b = Integer.parseInt(parts[2]);
                    int c = Integer.parseInt(parts[3]);
                    drawTriangle(a, b, c);
                }
            }
            swiftBot.disableUnderlights();
        } catch (Exception e) {
            System.err.println(" Error drawing shapes: " + e.getMessage());
            System.out.println("*****************************************");
        }
    }

    // Method to draw a square
    private static void drawSquare(int sideLength) {
        try {
            System.out.println("Drawing a square with side length: " + sideLength + " cm");
            System.out.println("********************************************************");

            // Calculate time required to move the given distance
            int time = (int) ((sideLength / VELOCITY) * 1000); // Convert to milliseconds

            for (int i = 0; i < 4; i++) {
                swiftBot.move(DRAW_SPEED, DRAW_SPEEDL, time); // Move forward
                swiftBot.move(100, -100, 400); // Turn 90 degrees with 100% speed and adjusted time
            }
            blinkUnderlight(3); // Blink underlight after shapes drawn
        } catch (Exception e) {
            System.err.println("Error drawing square: " + e.getMessage());
            System.out.println("****************************************");
        }

        drawnShapes.add("Square: " + sideLength + " cm");
    }

    // Method to draw a triangle
    private static void drawTriangle(int a, int b, int c) {
        try {
            System.out.println("Drawing a triangle with sides: " + a + ", " + b + ", " + c + " cm");
            System.out.println("******************************************************************");

            // Calculate time required for each side
            int timeA = (int) ((a / VELOCITY) * 1000); // Convert to milliseconds
            int timeB = (int) ((b / VELOCITY) * 1000); // Convert to milliseconds
            int timeC = (int) ((c / VELOCITY) * 1000); // Convert to milliseconds

            swiftBot.move(DRAW_SPEED, DRAW_SPEEDL, timeA); // Move side A
            swiftBot.move(100, -100, 400); // Turn angle between A and B with 100% speed and adjusted time
            swiftBot.move(DRAW_SPEED, DRAW_SPEEDL, timeB); // Move side B
            swiftBot.move(100, -100, 650); // Turn angle between B and C with 100% speed and adjusted time
            swiftBot.move(DRAW_SPEED, DRAW_SPEEDL, timeC); // Move side C
            swiftBot.move(100, -100, 400); // Turn angle between C and A with 100% speed and adjusted time
            blinkUnderlight(3); // Blink underlight to indicate completion
        } catch (Exception e) {
            System.err.println("Error drawing triangle: " + e.getMessage());
            System.out.println("******************************************");
        }

        drawnShapes.add("Triangle: " + a + ", " + b + ", " + c + " cm");
    }

    // Method to blink underlight
    private static void blinkUnderlight(int times) {
        try {
            int[] color = {0, 255, 0}; // Green color
            for (int i = 0; i < times; i++) {
                swiftBot.fillUnderlights(color);
                Thread.sleep(500);
                swiftBot.disableUnderlights();
                Thread.sleep(500);
            }
        } catch (Exception e) {
            System.err.println("Error blinking underlight: " + e.getMessage());
            System.out.println("*******************************************");
        }
    }

    // Method to log results
    private static void logResults() { // We will create the file inside the swiftbot file
        try (FileWriter writer = new FileWriter("/data/home/pi/Shape_log/shape_log.txt")) {
            // Using Java file writer
            for (String shape : drawnShapes) {
                writer.write(shape + "\n");
            }
            System.out.println("Log file saved at: /data/home/pi/Shape_log/shape_log.txt");
            System.out.println("*********************************************************");
        } catch (IOException e) {
            System.err.println("Error saving log file: " + e.getMessage());
            System.out.println("****************************************");
        }
    }

    // Method to handle termination
    private static void terminateProgram() {
        // Log the results before exiting
        logResults();

        // Display summary statistics
        System.out.println("\n=== Summary Statistics ===");
        System.out.println("Total Shapes Drawn: " + drawnShapes.size());
        if (!drawnShapes.isEmpty()) {
            System.out.println("Details of Each Shape:");
            for (String shape : drawnShapes) {
                System.out.println(shape);
            }
        }

        System.out.println("\nLog file saved at: /data/home/pi/Shape_log/shape_log.txt");
        System.out.println("Exiting program...");
        System.exit(0); // Terminate the program
    }
}