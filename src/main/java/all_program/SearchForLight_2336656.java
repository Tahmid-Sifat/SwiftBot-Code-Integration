package all_program;
import swiftbot.*;
import javax.imageio.ImageIO;
import java.awt.Color;
import java.awt.image.BufferedImage;
import java.io.File;
import java.io.FileWriter;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import java.util.Random;

public class SearchForLight_2336656 {
    private static final int BASE_SPEED = 30;
    private static final int MAX_SPEED = 80;
    private static final int MOVE_DURATION = 1000; // 1 second
    private static final int TURN_ANGLE = 30; 
    private static final int OBSTACLE_DISTANCE_THRESHOLD = 50; // cm
    private static boolean running = false;
    private static SwiftBotAPI API = new SwiftBotAPI();
    
    private static int initialThreshold = 0;
    private static int highestLightIntensity = 0;
    private static int lightDetections = 0;
    private static int totalDistance = 0;
    private static int obstaclesEncountered = 0;
    private static String movementLog = "";
    private static String obstacleImagesLog = "";
    private static long startTime;
    private static List<Integer> lightIntensityLog = new ArrayList<>();

    public static void main(String[] args) {
    	
    	System.out.println("SwiftBot Search for Light");
    	System.out.println("Press A on the SwiftBot to start the program");
        
        API.enableButton(Button.A, () -> {
            System.out.println("Button A Pressed - Starting");
            running = true;
            startTime = System.currentTimeMillis();
            startSearch();
        });

        API.enableButton(Button.X, () -> {
            System.out.println("Button X Pressed - Terminating");
            running = false;
            API.stopMove();
            promptLogDisplay();
        });
    }

    private static void startSearch() {
        initialThreshold = captureLightThreshold();
        System.out.println("Initial light threshold = " + initialThreshold);

        while (running) {
            int[] lightValues = captureAndAnalyzeImage();
            if (lightValues == null) continue;

            int leftIntensity = lightValues[0];
            int centerIntensity = lightValues[1];
            int rightIntensity = lightValues[2];

            System.out.printf("Light Intensities - Left: %d, Center: %d, Right: %d%n",
                    leftIntensity, centerIntensity, rightIntensity);

            if (centerIntensity == 0 && leftIntensity == 0 && rightIntensity == 0) {
                wanderRandomly();
                continue;
            }

            highestLightIntensity = Math.max(highestLightIntensity, Math.max(leftIntensity, Math.max(centerIntensity, rightIntensity)));
            lightDetections++;
            lightIntensityLog.add(highestLightIntensity);

            if (detectObstacle()) {
                handleObstacle(leftIntensity, centerIntensity, rightIntensity);
                continue;
            }

            moveTowardsLight(leftIntensity, centerIntensity, rightIntensity);
        }
    }

    private static int captureLightThreshold() {
        int[] lightValues = captureAndAnalyzeImage();
        if (lightValues == null) return 0;
        return (lightValues[0] + lightValues[1] + lightValues[2]) / 3;
    }

    private static int[] captureAndAnalyzeImage() {
        try {
            BufferedImage img = API.takeGrayscaleStill(ImageSize.SQUARE_720x720);
            if (img == null) {
                System.out.println("Image capture failed");
                return null;
            }

            int width = img.getWidth();
            int height = img.getHeight();
            int leftBrightness = 0, centerBrightness = 0, rightBrightness = 0;

            for (int x = 0; x < width; x++) {
                for (int y = 0; y < height; y++) {
                    int brightness = new Color(img.getRGB(x, y)).getRed();
                    if (x < width / 3) leftBrightness += brightness;
                    else if (x < 2 * width / 3) centerBrightness += brightness;
                    else rightBrightness += brightness;
                }
            }
            return new int[]{leftBrightness, centerBrightness, rightBrightness};
        } catch (Exception e) {
            System.out.println("Error processing image");
            return null;
        }
    }

    private static boolean detectObstacle() {
        try {
            double distance = API.useUltrasound();
            if (distance < OBSTACLE_DISTANCE_THRESHOLD) {
                System.out.printf("Obstacle detected at %.2f cm%n", distance);
                return true;
            }
        } catch (Exception e) {
            System.out.println("Ultrasound sensor error.");
        }
        return false;
    }

    private static void handleObstacle(int left, int center, int right) {
        System.out.println("Obstacle detected. Waiting 10 seconds...");
        API.fillUnderlights(new int[]{255, 0, 0});
        obstaclesEncountered++;

        try {
            BufferedImage obstacleImg = API.takeGrayscaleStill(ImageSize.SQUARE_720x720);
            File file = new File("Obstacle_" + obstaclesEncountered + ".png");
            ImageIO.write(obstacleImg, "png", file);
            obstacleImagesLog += "Obstacle " + obstaclesEncountered + " Image Saved: " + file.getAbsolutePath() + "\n";
        } catch (IOException e) {
            System.out.println("Failed to save obstacle image.");
        }

        for (int i = 10; i > 0; i--) {
            System.out.println("Time remaining: " + i + " seconds");
            try {
                Thread.sleep(1000);
            } catch (InterruptedException ignored) {}
        }

        if (!detectObstacle()) {
            System.out.println("Obstacle removed, resuming movement.");
            return;
        }

        int newDirection = (left > right) ? -TURN_ANGLE : TURN_ANGLE;
        if (left == right) newDirection = (new Random().nextBoolean()) ? -TURN_ANGLE : TURN_ANGLE;

        API.move(newDirection, -newDirection, MOVE_DURATION);
        movementLog += "Avoided obstacle, turned " + (newDirection < 0 ? "left" : "right") + "\n";
    }

    private static void moveTowardsLight(int left, int center, int right) {
        API.fillUnderlights(new int[]{0, 255, 0});
        int speed = BASE_SPEED + (Math.max(left, Math.max(center, right)) - initialThreshold) / 2;
        speed = Math.min(speed, MAX_SPEED);

        String movement;
        if (center >= left && center >= right) {
            API.move(speed, speed, MOVE_DURATION);
            movement = "Forward 15 cm";
        } else if (left > right) {
            API.move(-TURN_ANGLE, TURN_ANGLE, MOVE_DURATION);
            movement = "Left 30 degrees";
        } else {
            API.move(TURN_ANGLE, -TURN_ANGLE, MOVE_DURATION);
            movement = "Right 30 degrees";
        }
        movementLog += movement + "\n";
        totalDistance += 20;
    }

    private static void wanderRandomly() {
        int randomTurn = new Random().nextBoolean() ? -TURN_ANGLE : TURN_ANGLE;
        API.move(randomTurn, -randomTurn, MOVE_DURATION);
        movementLog += "Random wander\n";
    }

    private static void promptLogDisplay() {
        System.out.println("Press 'Y' to display log, or 'X' to exit.");
        
        API.disableButton(Button.Y);
        API.disableButton(Button.X);

        API.enableButton(Button.Y, SearchForLight_2336656::displayLog);
        API.enableButton(Button.X, () -> {
            System.out.println("Exiting program.");
            System.exit(0);
        });
    }

    private static void displayLog() {
        long duration = (System.currentTimeMillis() - startTime) / 1000;
        String log = String.format("Execution Log:\nDuration: %d sec\nTotal Distance: %d cm\nLight Detections: %s\nObstacles: %d\n%s\n%s", 
                        duration, totalDistance, lightIntensityLog, obstaclesEncountered, movementLog, obstacleImagesLog);
        System.out.println(log);
        saveLogToFile(log);
    }

    private static void saveLogToFile(String log) {
        try (FileWriter writer = new FileWriter("SwiftBotLog.txt")) {
            writer.write(log);
            System.out.println("Log saved.");
        } catch (IOException e) {
            System.out.println("Error saving log.");
        }
    }
}
