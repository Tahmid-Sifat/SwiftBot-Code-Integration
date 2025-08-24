//Main class

package all_program;
import java.util.concurrent.atomic.AtomicBoolean;
import swiftbot.Button;
import swiftbot.SwiftBotAPI;

public class Main_Dance {

    public static void main(String[] args) {
    	
    	
        // Initialise SwiftBot API
        SwiftBotAPI swiftBot = new SwiftBotAPI();

        // Create an instance of Dance_Control
        Dance_Control danceControl = new Dance_Control(swiftBot);
        
        final String BLUE = "\033[1;94m"; // Blue text
    	final String RESET = "\033[0m"; // Reset to default colour
    	final String YELLOW = "\033[33m"; // Yellow text
        
        System.out.println(BLUE + " \n_    _      _                          ");
        System.out.println("| |  | |    | |                         ");
        System.out.println("| |  | | ___| | ___ ___  _ __ ___   ___ ");
        System.out.println("| |/\\| |/ _ \\ |/ __/ _ \\| '_ ` _ \\ / _ \\");
        System.out.println("\\  /\\  /  __/ | (_| (_) | | | | | |  __/");
        System.out.println(" \\/  \\/ \\___|_|\\___\\___/|_| |_| |_|\\___|\n\n" + RESET);
        
        
        // Main loop to handle multiple QR code scans
        while (true) {
            // Step 1: Scan the QR code and get hexadecimal values
            String[] hexValues = danceControl.ScanQRcode();

            // Step 2: Process each hexadecimal value
            for (int i = 0; i < hexValues.length; i++) {
                String hex = hexValues[i]; { // remember to change the loop
                    if (hex != null) {
                    	
                        // Set LED colours based on hexadecimal value
                        danceControl.Decimal(hex);

                        // Set robot speed and control movements based on hexadecimal value
                        danceControl.Octal(hex);
                    }
                }
            }
            
            swiftBot.disableUnderlights();
            
            System.out.println("\n+_+_+_+_+_+_+_+_+_+_+_+_+_+_+_+_+_+_+_+_+_+_+_+_+_+_+_+_+_+_+_+_+_+_+_+_+_+_+_+_+_+_");
            System.out.println("+ Would you like to enter another hexadecimal number? Enter Y for yes and X for no +");
            System.out.println("+_+_+_+_+_+_+_+_+_+_+_+_+_+_+_+_+_+_+_+_+_+_+_+_+_+_+_+_+_+_+_+_+_+_+_+_+_+_+_+_+_+_");

            AtomicBoolean buttonX = new AtomicBoolean(false); // Tracks if button X is pressed
            AtomicBoolean buttonY = new AtomicBoolean(false); // Tracks if button Y is pressed

            // Enable button X to exit the program
            swiftBot.disableButton(Button.X);
            swiftBot.enableButton(Button.X, () -> {
                swiftBot.disableButton(Button.X);
                
                System.out.println("\n-->Button X Pressed.<--");
                buttonX.set(true);
            });

            // Enable button Y to scan a new QR code
            swiftBot.disableButton(Button.Y);
            swiftBot.enableButton(Button.Y, () -> {
                swiftBot.disableButton(Button.Y);
               
               
                System.out.println("\n-->Button Y Pressed.<--");
                buttonY.set(true);
            });

            // Wait for user input (10 seconds timeout)
            long startTime = System.currentTimeMillis();
            boolean decision = false;

            while (System.currentTimeMillis() - startTime < 10000) {
                if (buttonX.get()) {
                	System.out.println("\n>>>>>>>>>> EXITING PROGRAM <<<<<<<<<<");
                    // Terminate the program if button X is pressed
                    danceControl.termination(hexValues);
                    return; // Exit the program
                    
                } else if (buttonY.get()) {
                	System.out.println("\n{{{{{{{{ Scan another QR code for a different sequence of movements }}}}}}}}");
                    decision = true;
                    break;
                } 
            } 
            
            if (!decision) {
            	System.err.println("\n\n!! WARNING !!\n\n");
                System.out.println("=====================================================");
                System.out.println(YELLOW + "No button pressed. Redoing the same dance movement..." + RESET);
                System.out.println("======================================================");
                

                // Redo the dance movement using the same hexValues
                for (String hex : hexValues) {
                    if (hex != null) {
                        danceControl.Decimal(hex); // Set LED colours
                        danceControl.Octal(hex);   // Set robot speed and movements
                    }
                }
            }
        }
    }
}
        