package all_program;

import java.util.List;
import java.util.ListIterator;
import swiftbot.*;

public class CommandExecutor {
   /* This class is responsible for processing and executing movement commands received from the QR code scanner.
    * It processes the decoded QR command, validates the input, and controls the SwiftBot's movement based on those commands.
    * Also it controls commands such as writing logs (W) and repeating previous movements (T).
    */
    public static void executeMovement(String decodedQR, SwiftBotAPI swiftBot, List<String> movementHistory, LogFile logger) {
    	/*This method validates command format and speed and duration limits
    	 * Processes movement command string and executing those commands
    	 * Manages writing logs and repetition for commands W and T
    	 * Parameters:decodedQR, SwiftBotAPI, movementHistory and logger
    	 */
    	
        String[] commands = decodedQR.split(";"); // This splits each commands by using ";" 

        for (int i = 0; i < commands.length; i++) { // This checks if each input is separated by ","
            String command = commands[i];
            String[] parts = command.split(","); 
            
          //Ensures other commands(F, B, R, L) have the correct number of parts
            if (parts.length < 1) {  
                System.out.println("Invalid command format: " + command);
                continue;
            }
            String action = parts[0].trim();
            
         // W command writes the log to a file.
            if ("W".equals(action)) {
                System.out.println("Executing 'W': Writing a log file");
                logger.writeLogFile(movementHistory);
                continue; // Skip further validation
            }
        
            if (!"W".equals(action) && !"T".equals(action) && parts.length != 3) {
                System.out.println("Invalid command format: " + command);
                continue;
            }

         // T command allows for repetition of past movements.
            if ("T".equals(action)) {  
                if (movementHistory.isEmpty()) { //If the movementHistory is empty means that there isn't any movements to retrace
                    System.out.println("Error: 'T' cannot be the first command! No previous movements to repeat.");
                    continue;
                }
                // For T command parts[1] means number of repetitions so the format should be, Example: T,2
                try {
                    int repeatCount = Integer.parseInt(parts[1].trim()); // This reads and executes the number of repetition
                    
                 // Ensures that the number of movements to retrace cannot exceed the number of the movements that the SwiftBot has executed so far. 
                    if (repeatCount > movementHistory.size()) {
                        System.out.println("Error: Cannot repeat " + repeatCount + " movements, only " + movementHistory.size() + " executed moves found.");
                        continue;
                    }
                    repeatPreviousMovements(repeatCount, movementHistory, swiftBot);
                    
                } catch (NumberFormatException e) { //Catches error for invalid input 
                    System.out.println("Invalid repeat count for 'T' command.");
                } catch (InterruptedException e) { // Handles external interruptions by by re-interrupting the thread 
                    System.out.println("Error: Movement repetition interrupted.");
                    Thread.currentThread().interrupt();
                }
                continue;
            }   

            try {
                int speed = Integer.parseInt(parts[1].trim()); // This ensure that the first integer/value is speed
                int duration = Integer.parseInt(parts[2].trim()); // Ensuring that the second integer/ value is duration

                if (speed < 1 || speed > 100) { // This makes sure that the speed is between 1 to 100
                    System.out.println("Error: Speed must be between 1 and 100. You entered: " + speed);
                    continue;
                }
                if (duration < 1 || duration > 6) { //This makes sure that the duration is between 1 to 6
                    System.out.println("Error: Duration must be between 1 and 6. You entered: " + duration);
                    continue;
                }

                moveBot(action, speed, duration, swiftBot); //This makes the SwiftBot move
                movementHistory.add(command); // This adds the command to movementHistory list
            } catch (NumberFormatException e) {
                System.out.println("Invalid number format: " + command); // This handles any errors 
            }
        }
    }

    // "T" Command Logic - Uses ListIterator for Reverse Traversal
    private static void repeatPreviousMovements(int repeatCount, List<String> movementHistory, SwiftBotAPI swiftBot) throws InterruptedException {
    	/*Repeats a specified number of previous movement commands using a ListIterator to go back through the movement history
    	 *Parameters:repeatCount, movementHistory and swiftBot
    	 */
        int count = 0; // Initialises the count to start as 0

        // Using ListIterator to iterate backwards so that it can execute in the correct order
        ListIterator<String> iterator = movementHistory.listIterator(movementHistory.size());

     // Loop through movement history in reverse using ListIterator
        while (iterator.hasPrevious() && count < repeatCount) {  
            // Get the previous movement command from history
            String prevCommand = iterator.previous();
            
            // Split the command into its components: action, speed, duration
            String[] parts = prevCommand.split(",");

            // Skip T commands to prevent infinite loops of repetition
            if (prevCommand.startsWith("T,")) {
                continue; // Moves to the next previous command without executing
            }

            try {
                // Parse speed and duration from the command string
                int speed = Integer.parseInt(parts[1].trim()); // Extract speed value
                int duration = Integer.parseInt(parts[2].trim()); // Extract duration value
                
                // Execute the movement command
                moveBot(parts[0].trim(), speed, duration, swiftBot);
                
                // Increment the count of repeated movements to prevent infinite loops
                count++;
            } catch (NumberFormatException e) {
                // Handle errors if speed or duration are not valid numbers
                System.out.println("Error: Invalid number format in command: " + prevCommand);
            }
        }
    }

    private static void moveBot(String action, int speed, int duration, SwiftBotAPI swiftBot) {
    	/*Executes a movement command based on the action, speed, and duration
    	 *Parameters: action, speed, duration and swiftBot
    	 */
        int timelength = duration * 1000; // // Convert duration from seconds to milliseconds       
        //This switch-case determines which movement command to execute. 
        switch (action) {
            case "F":
                System.out.println("Moving forward: Speed = " + speed + ", Duration = " + timelength + " ms");
                swiftBot.move(speed, speed, timelength);
                break;
            case "B":
                System.out.println("Moving backward: Speed = " + speed + ", Duration = " + timelength + " ms");
                swiftBot.move(-speed, -speed, timelength);
                break;
            case "R":
                System.out.println("Turning right: Speed = " + speed + ", Duration = " + timelength + " ms");
                turnBot(speed, -speed, timelength, swiftBot);
                break;
            case "L":
                System.out.println("Turning left: Speed = " + speed + ", Duration = " + timelength + " ms");
                turnBot(-speed, speed, timelength, swiftBot);
                break;
            default:
                System.out.println("Invalid command: " + action);
        }
        swiftBot.stopMove();
    }

    private static void turnBot(int leftSpeed, int rightSpeed, int timelength, SwiftBotAPI swiftBot) {
        // Move the SwiftBot with different left and right wheel speeds to turn
        swiftBot.move(leftSpeed, rightSpeed, timelength);
        
        try {
            // Wait for the turn to complete
            Thread.sleep(timelength);
        } catch (InterruptedException e) {
            System.out.println("Error: Turn interrupted.");
            Thread.currentThread().interrupt();
        }

        // Stop the SwiftBot to prevent continuous spinning
        swiftBot.stopMove();
    }
}
