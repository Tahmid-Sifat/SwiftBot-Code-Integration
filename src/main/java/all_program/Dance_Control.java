// Child class

package all_program;

import java.io.FileWriter;

import swiftbot.SwiftBotAPI;

public class Dance_Control extends QRcode{
	
	    public Dance_Control(SwiftBotAPI swiftBot) {
	        super(swiftBot); // Call the constructor of the parent class (RobotController)
	    }

	    // Method to set LED colours based on hexadecimal input
	    public void Decimal(String hex) {
	    	
	        final String BLUE = "\033[34m"; // Blue text
	        final String YELLOW = "\033[33m"; // Yellow text
	        final String GREEN = "\033[32m"; // Green text
	        final String RESET = "\033[0m"; // Reset to default colour
	        final String RED = "\033[31m"; // Red text

	        System.out.println(BLUE + "\n _     _       _     _");
	        System.out.println("| |   (_)__ _ | |__ | |_ ___");
	        System.out.println("| |   | / _` || '_ \\| __/ __|");
	        System.out.println("| |___| | (_| || | | | |_\\__ \\");
	        System.out.println("|_____|_|\\__, ||_| |_|\\__|___/\n\n" + RESET);

	        System.out.println(YELLOW + "+--------------------------------+");
	        System.out.println("+    Defining the light colour   +");
	        System.out.println("+--------------------------------+" + RESET);

	        // Convert hexadecimal to decimal 
	        int decimal = DecimalConversion(hex);
	        System.out.println("\nDecimal equivalent:\n" + decimal);

	        // Set red, green, and blue values based on decimal conversion
	        int red = decimal;
	        if (red > 255) {
	            red = 255; // Keep red value at 255 because colour values cannot exceed 255
	        }
	        
	        int green = 7;
	        int blue = Math.max(red, green);
	        if (blue > 255) {
	            blue = 255; // Keep the red value at 255 because colour values cannot exceed 255
	        }

	        System.out.println("\n[================================]");
	        System.out.println("[    Red lights are being set    ]");
	        System.out.println("[================================]");

	        System.out.println(RED + "\nRed value:" + red + RESET);

	        System.out.println(YELLOW + "\n**********************************" + RESET);

	        System.out.println("\n[==================================]");
	        System.out.println("[    Green lights are being set    ]");
	        System.out.println("[==================================]");

	        System.out.println(GREEN + "\n Green value:" + green + RESET);

	        System.out.println(YELLOW + "\n**********************************" + RESET);

	        System.out.println("\n[===============================]");
	        System.out.println("[    Blue value is being set    ]");
	        System.out.println("[===============================]");

	        System.out.println(BLUE + "\n Green value:\n" + blue + RESET);

	        // Set underlight colours
	        int[] colours = {red, green, blue};
	        swiftBot.fillUnderlights(colours);
	    }

	    // Method to control robot movements based on binary input
	    public void Binary(String part, int speed) {
	    	
	        final String BLUE = "\033[34m"; // Blue text
	        final String RESET = "\033[0m"; // Reset to default colour
	        final String GREEN = "\033[32m"; // Green text
	        final String YELLOW = "\033[33m"; // Yellow text

	        System.out.println(BLUE + "                                              _");
	        System.out.println("\n _ __ ___   _____   _____ _ __ ___  ___ _ __ | |_ ___");
	        System.out.println("| '_ ` _ \\ / _ \\ \\ / / _ \\ '_ ` _ \\/ _ \\ '_ \\| __/ __|");
	        System.out.println("| | | | | | (_) \\ V /  __/ | | | | |  __/ | | | |_\\__ \\");
	        System.out.println("|_| |_| |_|\\___/ \\_/ \\___|_| |_| |_|\\___|_| |_|\\__|___/\n\n" + RESET);

	        System.out.println("+-------------------------+");
	        System.out.println("     Movement Duration     ");
	        System.out.println("+-------------------------+");

	        // Convert hexadecimal to binary
	        String binary = BinaryConversion(part);
	        int duration = 0;

	        // Set duration based on the length of the hexadecimal input
	        if (part.length() == 1) {
	            duration = 1000; // 1 second for single-digit hex values

	            System.out.println(YELLOW + "\n>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>" + RESET);
	            System.out.println("*    The duration of the movement is    *");
	            System.out.println("*            set to 1 second            *");
	            System.out.println(YELLOW + "<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<" + RESET);

	        } else if (part.length() == 2) {
	            duration = 500; // 0.5 second for two-digit hex values

	            System.out.println(YELLOW + "\n >>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>" + RESET);
	            System.out.println("*    The duration of the movement is    *");
	            System.out.println("*          set to 1 Second              *");
	            System.out.println(YELLOW + "<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<" + RESET);
	        }

	        System.out.println("\n >>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>");
	        System.out.println("*          Duration = " + duration + " milliseconds         *");
	        System.out.println("<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<\n");

	        // Control robot movements based on binary input
	        String B = binary;
	        for (int i = 0; i < B.length(); i++) {
	            char index = B.charAt(i); // Access the character at the i-th position in the string B
	            
	            // move forward if the input = 1
	            if (index == '1') {
	                System.out.println(GREEN + "\nMoving forward for " + duration + " milliseconds..." + RESET);
	                swiftBot.move(speed, speed, duration);
	                
	            // Spins if the input = 0
	            } else if (index == '0') {
	                System.out.println(GREEN + "\nSpinning for " + duration + " milliseconds..." + RESET);
	                swiftBot.move(speed, -speed, duration);
	            
	            }
	        }
	    }

	    // Method to set robot speed based on octal input
	    public void Octal(String part) {
	    	
	        final String BLUE = "\033[34m"; // Blue text
	        final String RESET = "\033[0m"; // Reset to default colour
	        final String YELLOW = "\033[33m"; // Yellow text

	        System.out.println(BLUE + "\n ____                      _ ");
	        System.out.println("/ ___| _ __   ___  ___  __| |");
	        System.out.println("\\___ \\| '_ \\ / _ \\/ _ \\/ _` |");
	        System.out.println(" ___) | |_) |  __/  __/ (_| |");
	        System.out.println("|____/| .__/  ___|____|_____|");
	        System.out.println("      |_|                    \n\n" + RESET);

	        System.out.println("+-------------------------+");
	        System.out.println("+    Defining the speed   +");
	        System.out.println("+-------------------------+");

	        // Convert hexadecimal to octal
	        int octal = OctalConversion(part);
	        int speed;
	        int limit = 100; // maximum limit

	        // Set speed based on octal value
	        if (octal < 50) {
	            speed = octal + 50; // Increase speed for small octal values

	            System.out.println(YELLOW + "\n............................." + RESET);
	            System.out.println(".    Speed is increasing    .");
	            System.out.println(YELLOW + "............................." + RESET);

	        } else if (octal > limit) {
	            speed = limit; // Cap speed at the maximum limit
	            System.out.println(YELLOW + "\n................................................" + RESET);
	            System.out.println(".    Your speed has reached the maximum speed   .");
	            System.out.println(YELLOW + "................................................" + RESET);
	         
	        } else {
	            speed = octal; // Use the octal value as speed
	        }

	        System.out.println("\n*********** The current speed is: " + speed + "***********");

	        // Pass the calculated speed to the Binary method
	        Binary(part, speed);
	    }

	    // Method to terminate the program and log hexadecimal values
	    public void termination(String[] hexValues) {
	        final String GREEN = "\033[32m"; // Green text
	        final String BLUE = "\033[34m"; // Blue text
	        final String RESET = "\033[0m"; // Reset to default colour

	     // Termination UI ASCII art
	        System.out.println(BLUE + "\n");
	        System.out.println("\n");
	        System.out.println(" _____ _ _ _ ");
	        System.out.println("|_ _| (_) | | (_) ");
	        System.out.println(" | | ___ _ __ _ __ ___ _ _ __ __ _| |_ _ ___ _ __ ");
	        System.out.println(" | |/ _ \\ '__| '_ ` _ \\| | '_ \\ / _` | __| |/ _ \\| '_ \\ ");
	        System.out.println(" | | __/ | | | | | | | | | | | (_| | |_| | (_) | | | |");
	        System.out.println(" \\_/\\___|_| |_| |_| |_|_|_| |_|\\__,_|\\__|_|\\___/|_| |_|");
			System.out.println("\n" + RESET);
			
	        System.out.println("Hexadecimal value is being sorted...");

	        // Sort hexadecimal values in ascending order
	        for (int i = 0; i < hexValues.length - 1; i++) {
	            for (int j = i + 1; j < hexValues.length; j++) {
	                if (DecimalConversion(hexValues[i]) > DecimalConversion(hexValues[j])) {
	                    String values = hexValues[i];
	                    hexValues[i] = hexValues[j];
	                    hexValues[j] = values;
	                }
	            }
	        }

	        // Log hexadecimal values to a file
	        try {
	            String Filepath = "/data/home/pi/DanceFile/Robot_Dance_LogFile";
	            FileWriter writer = new FileWriter(Filepath);

	            for (int i = 0; i < hexValues.length; i++) {
	                writer.write(hexValues[i]);
	            }
	            writer.close();

	            System.out.println(GREEN + "\n ::::::> The file is saved in <:::::: \n" + Filepath + RESET);

	            System.out.println("\n >>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>");
	            System.out.println("*           Goodbye, Thanks!           *");
	            System.out.println("<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<");
	            System.exit(0);
	            
	        } catch (Exception e) {
	            System.err.println("\n !!!! Error in termination !!!!");
	        }
	    }

	    // Helper method to convert hexadecimal to decimal
	    private int DecimalConversion(String hex) {
	        int D = 0;
	        int P = 0;

	        for (int i = hex.length() - 1; i >= 0; i--) {
	            char c = hex.charAt(i);
	            int input = 0;
	            if (c >= '0' && c <= '9') {
	                input = c - '0';
	            } else if (c >= 'A' && c <= 'F') {
	                input = 10 + (c - 'A');
	            } else if (c >= 'a' && c <= 'f') {
	                input = 10 + (c - 'a');
	            }

	            D += input * Math.pow(16, P);
	            P++;
	        }

	        return D;
	    }

	    // Helper method to convert decimal to binary
	    private String BinaryConversion(String part) {
	        int decimal = DecimalConversion(part);
	        String binary = "";

	        if (decimal == 0) {
	            binary = "0";
	        } else {
	            while (decimal > 0) {
	                int remainder = decimal % 2;
	                binary = remainder + binary;
	                decimal /= 2;
	            }
	        }

	        System.out.println("\nBinary equivalent: " + binary);
	        return binary;
	    }

	    // Helper method to convert decimal to octal
	    private int OctalConversion(String part) {
	        int decimal = DecimalConversion(part);
	        int octal = 0;
	        int place = 1;

	        if (decimal == 0) {
	            octal = 0;
	        } else {
	            while (decimal > 0) {
	                int remainder = decimal % 8;
	                octal += remainder * place;
	                decimal /= 8;
	                place *= 10;
	            }
	        }

	        System.out.println("\nOctal equivalent: " + octal);
	        return octal;
	    }

}
