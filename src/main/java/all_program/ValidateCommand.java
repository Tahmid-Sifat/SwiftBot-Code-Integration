package all_program;
import swiftbot.SwiftBotAPI;

public final class ValidateCommand {
	/*This class ensures that all movement commands follow the correct format before being processed and executed 
	 * It uses regular expressions (REGEX) for valid commands
	 */
	// The class attribute REGEX validates multiple commands 
    private static final String COMMAND_REGEX = "^(?:[FBRLT],(100|[1-9][0-9]?),[1-6];?)+|T,[1-9][0-9]?|W$";
    public static boolean validate(String input) {
    	/*This method checks if the input is valid
    	 * Checks if it follows the correct format before SwiftBot executes it.
    	 * Return type: Boolean
       	 */
 
        if (input == null || input.isEmpty()) {// Check if the input is null or empty
            return false; //If the command is invalid
        }

        if (!input.matches(COMMAND_REGEX)) {//Ensures input follows the correct format
            return false; //If the command is invalid
        }
        if ((input.contains("F") && input.contains("B")) || (input.contains("R") && input.contains("L"))) {
            System.out.println("Error: Forward & Backward OR Left & Right cannot be used together in one sequence.");
            return false; //Checks if there is no retraction in multiple commands
        }
        if (input.contains(";") && input.contains("W")) {
            System.out.println("Error: 'W' cannot be used in a sequence of multiple commands.");
            return false;
        }

        // If the input passes both checks, return true (valid command format)
        return true; //If the command is valid
    }

}
