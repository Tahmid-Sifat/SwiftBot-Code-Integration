package all_program;
import swiftbot.*;
import javax.imageio.ImageIO;
import java.awt.image.BufferedImage;
import java.io.File;
import java.util.Scanner;
import java.util.Random;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class MasterMind_Endi {
    private static String generatedColors;
    private static int maxAttempts = 6;
    private static int codeLength = 4;
    private static final int MIN_CODE_LENGTH = 3;
    private static final int MAX_CODE_LENGTH = 6;
    private static SwiftBotAPI swiftBot;
    private static int playerScore = 0;
    private static int computerScore = 0;
    private static boolean gameInProgress = false;
    private static final int[] RED_COLOR = { 255, 0, 0 };
    private static final int[] OFF = { 0, 0, 0 };

    public static void main(String[] args) throws InterruptedException {
        swiftBot = new SwiftBotAPI();
        displayWelcomeScreen();

        try {
            swiftBot.enableButton(Button.A, () -> {
                System.out.println("\nMASTERMIND SwiftBot");
                System.out.println("*********************");
                System.out.println("Default Mode:");
                swiftBot.disableButton(Button.A);
                try {
                    gameInProgress = true;
                    maxAttempts = 6;
                    codeLength = 4;
                    defaultMode();
                } catch (InterruptedException e) {
                    System.out.println("Game was interrupted: " + e.getMessage());
                }
            });

            swiftBot.enableButton(Button.B, () -> {
                System.out.println("\nMASTERMIND SwiftBot");
                System.out.println("*********************");
                System.out.println("Custom Mode:");
                swiftBot.disableButton(Button.B);
                try {
                    gameInProgress = true;
                    customMode();
                } catch (InterruptedException e) {
                    System.out.println("Game was interrupted: " + e.getMessage());
                }
            });

            swiftBot.enableButton(Button.X, () -> {
                if (gameInProgress) {
                    displayFinalScores();
                } else {
                    displayFinalScores();
                }
                try {
                    Thread.sleep(2000);
                } catch (InterruptedException e) {}
                System.exit(0);
                swiftBot.disableButton(Button.X);
            });

            swiftBot.enableButton(Button.Y, () -> {
                if (!gameInProgress) {
                    System.out.println("\nStarting a new game...");
                    displayScores();
                    try {
                        gameInProgress = true;
                        defaultMode();
                    } catch (InterruptedException e) {
                        System.out.println("Game was interrupted: " + e.getMessage());
                    }
                }
            });

        } catch (Exception e) {
            System.out.println("An error occurred: " + e.getMessage());
        }
    }

    private static boolean AlbanianLanguage = false;
    private static final String[][] languageStrings = {
        // English strings
        {
            "MASTERMIND SwiftBot",
            "Welcome to MasterMind Game",
            "Press A --> Default Mode",
            "Press B --> Custom Mode",
            "Type E --> English",
            "Type A --> Albanian",
            "Default Mode:",
            "Custom Mode:",
            "Game over! You've used all",
            "Attempts.",
            "The secret code was:",
            "Exit Game --> Press X",
            "Play Again --> Press Y",
            "Final Scores:",
            "Player Score:",
            "Computer Score:",
            "Congratulations! You won!",
            "The computer won. Better luck next time! :(",
            "Tie!",
            "Current Scores:",
            "Starting a new game...",
            "Enter the maximum number of attempts (1 or more):",
            "Please enter a positive number (1 or more).",
            "Please enter a valid number.",
            "Enter the code length (between 3-6):",
            "Please enter a number between",
            "and",
            "Starting game with",
            "attempts and code length of",
            "Using default settings:",
            "Generated a secret color code with",
            "colors.",
            "Try to guess the code! (The colors are: R, G, B, Y, P, O)",
            "You have",
            "attempts.",
            "Attempt",
            "Capturing colors with camera. Please show",
            "colors...",
            "Captured colors:",
            "Please enter exactly",
            "colors!",
            "Invalid colors! Use only R, G, B, Y, P, O.",
            "Your guess contains duplicate colors! Each color must be used only once.",
            "Result:",
            "Congratulations! You've cracked the code in",
            "Attempts!",
            "ERROR: Image is null",
            "Error saving image:",
            "Couldn't identify color. Please try again.",
            "Duplicate color detected",
            "Please show a different color.",
            "ERROR:",
            "ERROR!!"
        },
        // Albanian strings (ASCII-safe)
        {
            "MASTERMIND SwiftBot",
            "Miresevini ne lojen MasterMind",
            "Shtyp A --> Modo i Default",
            "Shtyp B --> Modo i Custom",
            "Shkruani E --> Anglisht",
            "Shkruani F --> Shqip",
            "Modo i Default:",
            "Modo i Custom:",
            "Loje e mbaruar! Keni perdorur te gjitha",
            "perpjekjet.",
            "Kodi sekret ishte:",
            "Dil nga loja --> Shtyp X",
            "Luaj perseri --> Shtyp Y",
            "Rezultatet perfundimtare:",
            "Rezultati i lojtarit:",
            "Rezultati i kompjuterit:",
            "Pergezime! Keni fituar!",
            "Kompjuteri fitoi. Fat me te mire heren tjeter! :(",
            "Barazim!",
            "Rezultatet aktuale:",
            "Pergatitja e nje loje te re...",
            "Shkruani numrin maksimal te perpjekjeve (1 ose me shume):",
            "Ju lutem shkruani nje numer pozitiv (1 ose me shume).",
            "Ju lutem shkruani nje numer te vlefshem.",
            "Shkruani gjatesine e kodit (mes 3-6):",
            "Ju lutem shkruani nje numer mes",
            "dhe",
            "Po fillojme lojen me",
            "perpjekje dhe gjatesine e kodit prej",
            "Po perdorim cilesimet e default:",
            "U krijua nje kod sekret me ngjyrat",
            "ngjyrave.",
            "Provo te gjesh kodin! (Ngjyrat jane: R, G, B, Y, P, O)",
            "Ju keni",
            "perpjekje.",
            "Perpjekje",
            "Po kapim ngjyrat me kamere. Ju lutem tregoni",
            "ngjyrat...",
            "Ngjyrat e kapura:",
            "Ju lutem shkruani saktesisht",
            "ngjyra!",
            "Ngjyra te pavlefshme! Perdorni vetem R, G, B, Y, P, O.",
            "Guess-i juaj permban ngjyra te perseritura! Cdo ngjyre duhet te perdoret vetem nje here.",
            "Rezultati:",
            "Pergezime! Keni zbuluar kodin ne",
            "perpjekje!",
            "GABIM: Imazhi eshte null",
            "Gabim gjate ruajtjes se imazhit:",
            "Nuk mund te identifikoja ngjyren. Ju lutem provoni perseri.",
            "U zbulua ngjyre e perseritur",
            "Ju lutem tregoni nje ngjyre tjeter.",
            "GABIM:",
            "GABIM!!"
        }
    };

    private static String getText(int stringIndex) {
        return languageStrings[AlbanianLanguage ? 1 : 0][stringIndex];
    }

    private static void displayWelcomeScreen() {
        System.out.println("\n" + getText(0));
        System.out.println("*********************");
        System.out.println(getText(1));
        System.out.println("\n" + getText(4));
        System.out.println("\n" + getText(5));
        
        Scanner scanner = new Scanner(System.in);
        boolean languageSelected = false;
        
        while (!languageSelected) {
            System.out.print("\nSelect language (E/A): ");
            String input = scanner.nextLine().trim().toUpperCase();
            
            if (input.equals("E")) {
                AlbanianLanguage = false;
                languageSelected = true;
                System.out.println("Language set to English");
            } else if (input.equals("A")) {
                AlbanianLanguage = true;
                languageSelected = true;
                System.out.println("Gjuha u vendos ne Shqip");
            } else {
                System.out.println("Invalid input. Please enter E or A.");
            }
        }
        
        System.out.println("\n" + getText(0));
        System.out.println("*********************");
        System.out.println(getText(1));
        System.out.println("\n" + getText(2));
        System.out.println("\n" + getText(3));
    }

    private static void displayScores() {
        System.out.println("\nCurrent Scores:");
        System.out.println("Player Score: " + playerScore);
        System.out.println("Computer Score: " + computerScore);
        System.out.println("*********************");
    }

    private static void sleepFor(long milliseconds) {
        try {
            Thread.sleep(milliseconds);
        } catch (InterruptedException e) {}
    }

    private static void displayFinalScores() {
        System.out.println("\n" + getText(13));
        System.out.println(getText(14) + playerScore);
        System.out.println(getText(15) + computerScore);

        if (playerScore > computerScore) {
            System.out.println(getText(16));
            swiftBot.move(100, -100, 3000);
        } else if (computerScore > playerScore) {
            System.out.println(getText(17));
            swiftBot.fillUnderlights(RED_COLOR);
            sleepFor(1000);
            swiftBot.fillUnderlights(OFF);
            sleepFor(1000);
            swiftBot.fillUnderlights(RED_COLOR);
            sleepFor(1000);
            swiftBot.fillUnderlights(OFF);
            sleepFor(1000);
            swiftBot.fillUnderlights(RED_COLOR);
        } else {
            System.out.println(getText(18));
        }
        System.out.println("*********************");
    }

    public static String generateColors(int input) {
        char[] validColors = { 'R', 'G', 'B', 'Y', 'P', 'O' };

        if (input > validColors.length) {
            System.out.println(getText(52));
            return null;
        }

        char[] colors = validColors.clone();

        for (int i = colors.length - 1; i > 0; i--) {
            int index = (int) (Math.random() * (i + 1));
            char temp = colors[i];
            colors[i] = colors[index];
            colors[index] = temp;
        }

        StringBuilder result = new StringBuilder();
        for (int i = 0; i < input; i++) {
            result.append(colors[i]);
        }

        return result.toString();
    }

    private static void customMode() throws InterruptedException {
        Scanner scanner = new Scanner(System.in);

        System.out.println("\nMASTERMIND SwiftBot - " + getText(7));
        System.out.println("*********************");

        boolean validAttempts = false;
        while (!validAttempts) {
            System.out.print(getText(21) + " ");
            try {
                int input = Integer.parseInt(scanner.nextLine().trim());
                if (input >= 1) {
                    maxAttempts = input;
                    validAttempts = true;
                } else {
                    System.out.println(getText(22));
                }
            } catch (NumberFormatException e) {
                System.out.println(getText(23));
            }
        }

        boolean validLength = false;
        while (!validLength) {
            System.out.print(getText(24) + " ");
            try {
                int input = Integer.parseInt(scanner.nextLine().trim());
                if (input >= MIN_CODE_LENGTH && input <= MAX_CODE_LENGTH) {
                    codeLength = input;
                    validLength = true;
                } else {
                    System.out.println(getText(25) + MIN_CODE_LENGTH + " " + getText(26) + " " + MAX_CODE_LENGTH + ".");
                }
            } catch (NumberFormatException e) {
                System.out.println(getText(23));
            }
        }

        System.out.println("\n " + getText(27) + " " + maxAttempts + " " + getText(28) + " " + codeLength);
        Thread.sleep(1500);
        playGame();
    }

    private static void defaultMode() throws InterruptedException {
        System.out.println("\nMASTERMIND SwiftBot - " + getText(6));
        System.out.println("*********************");
        System.out.println(getText(29) + " " + maxAttempts + " " + getText(28) + " " + codeLength);
        Thread.sleep(1500);
        playGame();
    }

    private static String captureColorSequence(int numColors) {
        StringBuilder colorSequence = new StringBuilder();

        System.out.println(getText(36) + " " + numColors + " " + getText(37));

        for (int i = 0; i < numColors; i++) {
            try {
                System.out.println(getText(36) + " " + (i + 1) + " of " + numColors + "...");
                Thread.sleep(3000);

                BufferedImage image = swiftBot.takeStill(ImageSize.SQUARE_720x720);

                if (image == null) {
                    System.out.println(getText(46));
                    i--;
                    continue;
                } else {
                    try {
                        ImageIO.write(image, "png", new File("/data/home/pi/colourImage" + i + ".png"));
                    } catch (Exception e) {
                        System.out.println(getText(47) + " " + e.getMessage());
                    }

                    char colorCode = identifyDominantColor(image);

                    if (colorCode == 'X') {
                        System.out.println(getText(48));
                        i--;
                        continue;
                    }

                    if (colorSequence.indexOf(String.valueOf(colorCode)) != -1) {
                        System.out.println(getText(49) + " " + colorCode + ". " + getText(50));
                        i--;
                        continue;
                    }

                    colorSequence.append(colorCode);
                    System.out.println(getText(38) + " " + colorCode);
                    Thread.sleep(2000);
                } 
            } catch (Exception e) {
                System.out.println(getText(51) + " " + e.getMessage());
                i--;
            }
        }

        return colorSequence.toString();
    }

    private static char identifyDominantColor(BufferedImage image) {
        int redCount = 0, greenCount = 0, blueCount = 0;
        int yellowCount = 0, pinkCount = 0, orangeCount = 0;

        for (int y = 0; y < image.getHeight(); y += 15) {
            for (int x = 0; x < image.getWidth(); x += 15) {
                int rgb = image.getRGB(x, y);
                int red = (rgb >> 16) & 0xFF;
                int green = (rgb >> 8) & 0xFF;
                int blue = rgb & 0xFF;

                if (red > 200 && green < 100 && blue < 100) {
                    redCount++;
                } else if (green > 200 && red < 100 && blue < 100) {
                    greenCount++;
                } else if (blue > 200 && red < 100 && green < 100) {
                    blueCount++;
                } else if (red > 200 && green > 200 && blue < 100) {
                    yellowCount++;
                } else if (red > 200 && blue > 150 && green > 100 && green < 180) {
                    pinkCount++;
                } else if (red > 200 && green > 100 && green < 180 && blue < 100) {
                    orangeCount++;
                }
            }
        }

        int maxCount = Math.max(redCount, Math.max(greenCount, Math.max(blueCount,
                Math.max(yellowCount, Math.max(pinkCount, orangeCount)))));

        if (maxCount == redCount && redCount > 0) {
            return 'R';
        } else if (maxCount == greenCount && greenCount > 0) {
            return 'G';
        } else if (maxCount == blueCount && blueCount > 0) {
            return 'B';
        } else if (maxCount == yellowCount && yellowCount > 0) {
            return 'Y';
        } else if (maxCount == pinkCount && pinkCount > 0) {
            return 'P';
        } else if (maxCount == orangeCount && orangeCount > 0) {
            return 'O';
        } else {
            return 'X';
        }
    }

    private static void playGame() throws InterruptedException {
        generatedColors = generateColors(codeLength);
        Scanner scanner = new Scanner(System.in);

        System.out.println("\nMASTERMIND SwiftBot");
        System.out.println("*********************");
        System.out.println(getText(30)+ " " + codeLength + " " + getText(31));
        System.out.println(getText(32) + " " + maxAttempts + " " + getText(33));

        System.out.println("(Secret code: " + generatedColors + ")");

        boolean hasWon = false;

        for (int attempt = 1; attempt <= maxAttempts; attempt++) {
            System.out.println("\nMASTERMIND SwiftBot");
            System.out.println("*********************");
            System.out.println("\n " + getText(34) + " " + attempt + "/" + maxAttempts + ":");

            System.out.println(getText(36) + " " + codeLength + " " + getText(37));
            String userGuess = captureColorSequence(codeLength);
            System.out.println(getText(38) + " " + userGuess);

            if (userGuess.length() != codeLength) {
                System.out.println(getText(39) + " " + codeLength + " " + getText(40));
                attempt--;
                continue;
            }

            boolean validInput = true;
            for (char c : userGuess.toCharArray()) {
                if ("RGBYPO".indexOf(c) == -1) {
                    validInput = false;
                    break;
                }
            }

            if (!validInput) {
                System.out.println(getText(41));
                attempt--;
                continue;
            }

            boolean hasDuplicates = false;
            for (int i = 0; i < userGuess.length(); i++) {
                for (int j = i + 1; j < userGuess.length(); j++) {
                    if (userGuess.charAt(i) == userGuess.charAt(j)) {
                        hasDuplicates = true;
                        break;
                    }
                }
                if (hasDuplicates) {
                    break;
                }
            }

            if (hasDuplicates) {
                System.out.println(getText(42));
                attempt--;
                continue;
            }

            String result = compareWithGeneratedColors(userGuess);
            System.out.println(getText(43) + " " + result);

            String allCorrect = "";
            for (int i = 0; i < codeLength; i++) {
                allCorrect += "+";
            }

            if (result.equals(allCorrect)) {
                System.out.println(getText(44) + " " + attempt + " " + getText(45));
                playerScore++;
                hasWon = true;
                break;
            }
        }

        if (!hasWon) {
            System.out.println("\n" + getText(8) + maxAttempts + getText(9));
            System.out.println(getText(10) + generatedColors);
            computerScore++;
        }

        gameInProgress = false;
        displayScores();

        System.out.println("\n" + getText(11));
        System.out.println("\n" + getText(12));
    }

    private static String compareWithGeneratedColors(String userGuess) {
        char[] secretCode = generatedColors.toCharArray();
        char[] guessCode = userGuess.toCharArray();
        StringBuilder result = new StringBuilder();
        boolean[] secretUsed = new boolean[codeLength];
        boolean[] guessUsed = new boolean[codeLength];

        for (int i = 0; i < codeLength; i++) {
            if (guessCode[i] == secretCode[i]) {
                result.append('+');
                secretUsed[i] = true;
                guessUsed[i] = true;
            }
        }

        for (int i = 0; i < codeLength; i++) {
            if (!guessUsed[i]) {
                for (int j = 0; j < codeLength; j++) {
                    if (!secretUsed[j] && guessCode[i] == secretCode[j]) {
                        result.append('-');
                        secretUsed[j] = true;
                        guessUsed[i] = true;
                        break;
                    }
                }
            }
        }

        while (result.length() < codeLength) {
            result.append('-');
        }

        return result.toString();
    }
}