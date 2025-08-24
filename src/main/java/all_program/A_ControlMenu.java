package all_program;
 
import java.util.Scanner;

public class A_ControlMenu {
    public static void main(String[] args) throws InterruptedException {
        // Color codes for UI
        final String BLUE = "\033[34m";
        final String GREEN = "\033[32m";
        final String YELLOW = "\033[33m";
        final String RED = "\033[31m";
        final String CYAN = "\033[36m";
        final String PURPLE = "\033[35m";
        final String RESET = "\033[0m";
        final String BOLD = "\033[1m";
         
        Scanner scanner = new Scanner(System.in);
        int choice;

        do {
             
            System.out.print("\033[H\033[2J");
            System.out.flush();

            // Display the menu header
            System.out.println(YELLOW + BOLD + "==============================================");
            System.out.println("|           SWIFTBOT PROGRAM LAUNCHER          |");
            System.out.println("==============================================" + RESET);

            // Menu options with different colors and boxes
            System.out.println( "+--------------------------------------------+");
            System.out.println("| 1. RUN DANCE PROGRAM                       |");
            System.out.println("+--------------------------------------------+" );

            System.out.println(GREEN + BOLD + "+============================================+");
            System.out.println("| 2. RUN OBJECT DETECTION                   |");
            System.out.println("+============================================+" + RESET);

            System.out.println(CYAN + BOLD + "+********************************************+");
            System.out.println("| 3. RUN NAVIGATE                           |");
            System.out.println("+********************************************+" + RESET);

            System.out.println(RED + BOLD + "+--------------------------------------------+");
            System.out.println("| 4. RUN ZIGZAG MOVEMENT                    |");
            System.out.println("+--------------------------------------------+" + RESET);

            System.out.println(PURPLE + BOLD + "+============================================+");
            System.out.println("| 5. RUN SEARCH FOR LIGHT                   |");
            System.out.println("+============================================+" + RESET);

            System.out.println(YELLOW + BOLD + "+********************************************+");
            System.out.println("| 6. RUN MASTERMIND GAME                    |");
            System.out.println("+********************************************+" + RESET);

            System.out.println(BLUE + BOLD + "+--------------------------------------------+");
            System.out.println("| 7. RUN SHAPE DRAWING                      |");
            System.out.println("+--------------------------------------------+" + RESET);

            System.out.println(RED + BOLD + "+============================================+");
            System.out.println("| 8. EXIT                                   |");
            System.out.println("+============================================+" + RESET);

            System.out.print("\n" + BOLD + "Enter your choice (1-8): " + RESET);
            
            // Get user input
            choice = scanner.nextInt();

            // Execute the selected program
            switch (choice) {
                case 1:
                    Main_Dance.main(new String[0]);
                    break;
                case 2:
                    ObjectDetect_Main.main(new String[0]);
                    break;
                case 3:
                    SwiftBotCodeMain.main(new String[0]);
                    break;
                case 4:
                    Zigzag_new.main(new String[0]);
                    break;
                case 5:
                    SearchForLight_2336656.main(new String[0]);
                    break;
                case 6:
                    MasterMind_Endi.main(new String[0]);
                    break;
                case 7:
                    DRAW_SHAPEnew.main(new String[0]);
                    break;
                case 8:
                    System.out.println(RED + BOLD + "\n+============================================+");
                    System.out.println("|           Exiting program...            |");
                    System.out.println("+============================================+" + RESET);
                    break;
                default:
                    System.out.println(RED + BOLD + "\n+============================================+");
                    System.out.println("|    Invalid choice! Please enter 1-8.    |");
                    System.out.println("+============================================+" + RESET);
                    Thread.sleep(1000);
            }

            // Only show continue prompt if user didn't choose to exit
            if (choice != 8 && choice >= 1 && choice <= 7) {
                System.out.println(GREEN + BOLD + "\n+--------------------------------------------+");
                System.out.println("| Would you like to run another program?   |");
                System.out.println("| 1. Return to menu                        |");
                System.out.println("| 2. Exit                                  |");
                System.out.println("+--------------------------------------------+" + RESET);
                System.out.print(BOLD + "Enter your choice (1-2): " + RESET);
                
                int continueChoice = scanner.nextInt();
                if (continueChoice == 2) {
                    System.out.println(RED + BOLD + "\n+============================================+");
                    System.out.println("|           Exiting program...            |");
                    System.out.println("+============================================+" + RESET);
                    choice = 8; // Exit the loop
                }
            }

        } while (choice != 8);

        scanner.close();
    }
}