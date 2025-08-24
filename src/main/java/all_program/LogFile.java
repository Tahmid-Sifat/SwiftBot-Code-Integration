package all_program;
import java.io.BufferedWriter;
import java.io.FileWriter;
import java.io.IOException;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.List;
import swiftbot.SwiftBotAPI;



public class LogFile {
	/*This class is responsible for the creation of the log file 
	 * It stores movement history and details when the "W" command is used.
	 */
	//These are class attributes 
    private String logFilePath; // Stores the file path to where the log file will be saved.
    private long startTime; // Records the starting time of the SwiftBot's execution for logging total execution time.

    // Colours the text for UI design in command line
    private static final String CYAN = "\u001B[36m";
    private static final String PURPLE= "\u001B[35m";
    private static final String ORANGE = "\u001B[38;5;214m";
    private static final String RESET = "\u001B[0m";

    /*Constructor: Initialises log file path and start time
     *Parameter: logFilePath
     */
    public LogFile(String logFilePath) {
        this.logFilePath = logFilePath;
        this.startTime = System.currentTimeMillis();
    }
    // Log file is only written if "W" command is used
    public void writeLogFile(List<String> movementHistory) {
    	/* Writes movement history
    	 * Writes the information to a log file only if the W command is used
    	 * Parameter: movementHistory
    	 */
    // Log file is written 
        long executionTime = (System.currentTimeMillis() - startTime) / 1000; // Converts execution Time from millisecs to secs
        String timestamp = new SimpleDateFormat("HH:mm:ss").format(new Date());

        try (BufferedWriter writer = new BufferedWriter(new FileWriter(logFilePath))) { //BufferedWriter is used to ensure the file writing is efficient
            writer.write("===== Display Log File =====\n");
            writer.write("Command History: " + movementHistory + "\n");
            writer.write("Total Execution Time: " + executionTime + " secs\n");
            writer.write("Log Time: " + timestamp + "\n");
        } catch (IOException e) {
            System.out.println("Error writing log file: " + e.getMessage()); //Catches any errors
        }

        //UI design implementation for LogFile (W)
        System.out.println("=============================================================");
        System.out.println("                     Display Log File:");
        System.out.println("=============================================================" + RESET);

        System.out.println("File path of saved Log File:");
        System.out.println("-"+logFilePath);

        System.out.println("\n- Details:");
        System.out.println("  - Command History -> " + PURPLE + movementHistory + RESET);
        System.out.println("  - Total execution time -> " + ORANGE + executionTime + " secs" + RESET);
        System.out.println("  - Current Log Time -> " + CYAN + timestamp + RESET);

        System.out.println("=============================================================");
    }
}
