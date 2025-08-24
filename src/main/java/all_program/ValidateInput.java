package all_program;
import swiftbot.SwiftBotAPI;

public final class ValidateInput {
	/*This class ensures that all movement commands follow the correct format before being processed and executed 
	 * It uses regular expressions (REGEX) for valid commands
	 */
	// The class attribute REGEX validates the command
	private static final String REGEX = "^(?:[FBRLT],(100|[1-9][0-9]?),[1-6];?)+|T,[1-9][0-9]?|W$";

    public static boolean validate(String input) {
    	/*This method checks if the input is valid
    	 * Checks if it follows the correct format before SwiftBot executes it.
    	 * Return type: Boolean
       	 */
        if (input == null || input.isEmpty()) { //Checks if the input is null or empty
            System.out.println("Error: Input is not valid.");
            return false; // If the command is invalid
        }
        if (!input.matches(REGEX)) { //Ensures input follows the correct format
            System.out.println("Error: Invalid input format. Look back at the main menu for help.");
            System.out.println("Please try again.");
            return false;// If the command is invalid
        }
        if (input.contains(";") && input.contains("T,")) { //Checks if multiples commands have T in it
            System.out.println("Error: 'T' cannot be used in a sequence of multiple commands.");
            return false; // If the command is invalid
            
        }
        if (input.contains(";") && input.contains("W")) {
            System.out.println("Error: 'W' cannot be used in a sequence of multiple commands.");
            return false;
        }
        return true;// If the command is valid
    }
}
