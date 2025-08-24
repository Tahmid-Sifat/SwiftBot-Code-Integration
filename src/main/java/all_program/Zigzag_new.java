package all_program;
import swiftbot.*; //import swiftbot api into project
import java.util.Arrays;
import java.util.Random;
import java.io.BufferedReader;
import java.awt.image.BufferedImage;
import java.io.File;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.text.SimpleDateFormat;
import java.util.Date;


public class Zigzag_new {
    static SwiftBotAPI API;
    static int numZigzag=0;
    static String LanguageSelected = "en";
    public static int speed_generator(){// generate the percentage of the speed the bot uses 1 is equal to 1%
        Random rand = new Random();
           return rand.nextInt(81) + 20; // Generates a number between 20 and 100 as any number lower than 20 doesnt provide enough power to the wheel to move 
           
      }
      public static double time_formula(int value_1, int speed) {//figure out how long the bot needs to move for
        double calculatedSpeed= (3000 *speed)/10000;//calculate the speed needed
        double time = (double) value_1 / calculatedSpeed;// does division as a double so time doesn't equal to 0 milli second
        double time2 = time * 1000;// Convert to milliseconds
        return time2; 
    }
    public static void zigZagmovement(int value_1, int value_2, int speed){//method for he bots movement
        int[] green = new int[] { 0, 255, 0 }; //set value for green underlight
        int[] blue = new int[] { 0, 0, 255 };//set value for blue underlight
      int[] yellow = new int [] {255,255,0};
        int leftWheelVelocity= speed;//set wheel velocity to random speed
        int rightWheelVelocity= speed;
        
        double time3 = time_formula(value_1, speed);

        
        try {
            for (int i = 0; i < value_2; i++) {
                API.move(leftWheelVelocity, rightWheelVelocity, (int) Math.round(time3));
                try {
                    Thread.sleep(1000); // Wait for the robot to finish moving before the next turn
                } catch (InterruptedException e) {
                    System.out.println("Sleep interrupted: " + e.getMessage());
                }
                // Alternate underlight color based on whether index is divisible by 2
                if (i % 2 == 0) {
                    // Set underlight to green if i is even
                   
                    API.setUnderlight(Underlight.FRONT_LEFT, green);
                    API.setUnderlight(Underlight.FRONT_RIGHT, green);
                    API.setUnderlight(Underlight.MIDDLE_LEFT, green);
                    API.setUnderlight(Underlight.MIDDLE_RIGHT, green);
                    API.setUnderlight(Underlight.BACK_LEFT, green);
                    API.setUnderlight(Underlight.BACK_RIGHT, green);
    
                    // Turn left if i is even
                   
                    API.move(100, 0, 700); // Left turn (apply power to left wheel)
                    API.setUnderlight(Underlight.FRONT_LEFT, yellow);
                    API.setUnderlight(Underlight.MIDDLE_LEFT, yellow);//set under lights to yellow when turning
                    API.setUnderlight(Underlight.BACK_LEFT, yellow); 
                    API.setUnderlight(Underlight.BACK_RIGHT, yellow);
             

        
                } 
               
                else {
                    // Set underlight to blue if i is odd
                    
                    API.setUnderlight(Underlight.FRONT_LEFT, blue);
                    API.setUnderlight(Underlight.FRONT_RIGHT, blue);
                    API.setUnderlight(Underlight.MIDDLE_LEFT, blue);
                    API.setUnderlight(Underlight.MIDDLE_RIGHT, blue);
                    API.setUnderlight(Underlight.BACK_LEFT, blue);
                    API.setUnderlight(Underlight.BACK_RIGHT, blue);
    
                    // Turn right if i is odd
                   
                    API.move(0, 100, 700); // Right turn (apply power to right wheel)
                    API.setUnderlight(Underlight.FRONT_RIGHT, yellow);
                    API.setUnderlight(Underlight.MIDDLE_RIGHT, yellow);
                    API.setUnderlight(Underlight.BACK_RIGHT, yellow);
                    
                }
    
                
               
               
            }
    
        } catch (Exception e) {
            e.printStackTrace();
            System.out.println("ERROR: Error while controlling the underlights or moving the robot");
            System.exit(5);
        }
        }
        public static void reverseZigZagmovement(int value_1, int value_2, int speed){//method for the bots movement going backwards
            int[] green = new int[] { 0, 255, 0 }; //set value for green underlight
            int[] blue = new int[] { 0, 0, 255 };//set value for blue underlight
          int[] yellow = new int [] {255,255,0};
            int leftWheelVelocity= speed;//set wheel velocity to random speed
            int rightWheelVelocity= speed;
            
            double time3 = time_formula(value_1, speed);
    
            
            try {
                for (int i = 0; i < value_2; i++) {
                    API.move(leftWheelVelocity, rightWheelVelocity, (int) Math.round(time3));
                    try {
                        Thread.sleep(1000); // Wait for the robot to finish moving before the next turn
                    } catch (InterruptedException e) {
                        System.out.println("Sleep interrupted: " + e.getMessage());
                    }
                    // Alternate underlight color based on whether index is divisible by 2
                    if (i % 2 == 0) {
                        // Set underlight to green if i is even
                       
                        API.setUnderlight(Underlight.FRONT_LEFT, green);
                        API.setUnderlight(Underlight.FRONT_RIGHT, green);
                        API.setUnderlight(Underlight.MIDDLE_LEFT, green);
                        API.setUnderlight(Underlight.MIDDLE_RIGHT, green);
                        API.setUnderlight(Underlight.BACK_LEFT, green);
                        API.setUnderlight(Underlight.BACK_RIGHT, green);
        
                        // Turn left if i is even
                       
                        API.move(0, 100, 700); // right turn (apply power to left wheel)
                         API.setUnderlight(Underlight.BACK_RIGHT, yellow);
                 	 API.setUnderlight(Underlight.FRONT_RIGHT, yellow);
                        API.setUnderlight(Underlight.MIDDLE_RIGHT, yellow);
                        API.setUnderlight(Underlight.BACK_RIGHT, yellow);
                        

    
            
                    } 
                  
                    
                    
                    else {
                        // Set underlight to blue if i is odd
                        
                        API.setUnderlight(Underlight.FRONT_LEFT, blue);
                        API.setUnderlight(Underlight.FRONT_RIGHT, blue);
                        API.setUnderlight(Underlight.MIDDLE_LEFT, blue);
                        API.setUnderlight(Underlight.MIDDLE_RIGHT, blue);
                        API.setUnderlight(Underlight.BACK_LEFT, blue);
                        API.setUnderlight(Underlight.BACK_RIGHT, blue);
        
                        // Turn right if i is odd
                       
                        API.move(100, 0, 700); // left turn 
                       API.setUnderlight(Underlight.FRONT_LEFT, yellow);
                        API.setUnderlight(Underlight.MIDDLE_LEFT, yellow);//set under lights to yellow when turning
                        API.setUnderlight(Underlight.BACK_LEFT, yellow); 
                    }
        
                    
                }   
                   
                
        
            } catch (Exception e) {
                e.printStackTrace();
                System.out.println("ERROR: Error while controlling the underlights or moving the robot");
                System.exit(5);
            }
        
    

    }
    public static double straightLineDistance(int value_1, int value_2){// calculate straight lin distance
        return (value_1 *value_2)/Math.sqrt(2);//SLD formula

    }
    public static int executeZigzag(int value_1, int value_2, int speed){//movement
        System.out.println(value_1 + " "+ value_2);
        zigZagmovement(value_1, value_2, speed);//first movement
        API.move(0, 100, 700);//turns 90 agin does a full 180 in total
        reverseZigZagmovement(value_1, value_2, speed);//second movement 
        numZigzag++;
        
        API.disableUnderlights(); //turns off underlights
        LogFileCreator(value_1,value_2,speed);// crete log file after movements
        buttonPressed();
        return numZigzag;

        
    }
    
    public static void buttonPressed(){
        if (LanguageSelected.equals("en")){
            System.out.println("would you like to scan a new qr code y or x");
        }
        else if (LanguageSelected.equals("In")){
            System.out.println("apakah anda ingin memindai kode qr baru y atau x");
        }
        else{
            System.out.println("would you like to scan a new qr code y or x");
        }
        
        try{ API.disableButton(Button.X);
            API.disableButton(Button.Y);
    
            API.enableButton(Button.X, () -> {
                
              
               analyzeLogFiles(numZigzag);
               API.disableButton(Button.X);
               System.exit(0);
            });
            API.enableButton(Button.Y, () -> {
				
                testQRCodeDetection();
				API.disableButton(Button.Y);
			});
           
        }
         catch (Exception e) {
            System.out.println("ERROR occurred when setting up buttons.");
            e.printStackTrace();
            System.exit(5);}
    }
    public static int LogFileCreator(int value_1, int value_2, int speed){
  double sLD = straightLineDistance(value_1, value_2);
  double time3 = time_formula(value_1, speed);
    double totaltime = time3 *value_2;
   int totalLength=(value_1*value_2);
   try {// text file generator
    // Generate a unique filename using timestamp
    String timestamp = new SimpleDateFormat("yyyyMMdd_HHmmss").format(new Date());// time stamp used as the name of the file
    String fileName = "logfile_" + timestamp + ".txt"; 
    
    File myObj = new File(fileName);
    if (myObj.createNewFile()) {
        System.out.println("File created: " + myObj.getName());
    } else {
        System.out.println("File already exists.");
    }

    // Writing data to the file
    try (FileWriter myWriter = new FileWriter(fileName)) {
        myWriter.write("Total Length: " + totalLength + "\n");
        myWriter.write("Total Time: " + totaltime + " ms\n");
        myWriter.write("Straight Line Distance: " + sLD + "\n");
        myWriter.write("Value 1: " + value_1 + "\n");
        myWriter.write("Value 2: " + value_2 + "\n");
        myWriter.write("Speed: " + speed + "\n");

        
        return 1;
    }
} catch (IOException e) {
    System.out.println("An error occurred.");
    e.printStackTrace();}
    return 0;
}
public static void analyzeLogFiles(int numZigzag) {
    File folder = new File("."); // Current directory
    File[] files = folder.listFiles((dir, name) -> name.startsWith("logfile_") && name.endsWith(".txt"));// create a file with a directory

    if (files == null || files.length == 0) {// if no log file found exit the method
        System.out.println("No log files found.");
        return;
    }

    double longestSLD = Double.MIN_VALUE;// store largest value
    double shortestSLD = Double.MAX_VALUE;// store the smallesyt SLD
    String longestFile = "";//store the name of teh file
    String shortestFile = "";
    int longVal1 = 0, longVal2 = 0, shortVal1 = 0, shortVal2 = 0;

    for (File file : files) {//go through each file
        try (BufferedReader reader = new BufferedReader(new FileReader(file))) {// goes through file line by line
            String line;
            double sLD = 0;
            int val1 = 0, val2 = 0;

            while ((line = reader.readLine()) != null) {
                if (line.startsWith("Straight Line Distance: ")) {// extract all values
                    sLD = Double.parseDouble(line.split(": ")[1]);
                } else if (line.startsWith("Value 1: ")) {
                    val1 = Integer.parseInt(line.split(": ")[1]);
                } else if (line.startsWith("Value 2: ")) {
                    val2 = Integer.parseInt(line.split(": ")[1]);
                }
            }

            // Compare SLD values
            if (sLD > longestSLD) {//update to the biggest SLD
                longestSLD = sLD;// new longest distance
                longestFile = file.getName();//new longest name
                longVal1 = val1;
                longVal2 = val2;
            }
            if (sLD < shortestSLD) {// same thing but for smallest value
                shortestSLD = sLD;
                shortestFile = file.getName();
                shortVal1 = val1;
                shortVal2 = val2;
            }
        } catch (IOException e) {
            System.out.println("Error reading file: " + file.getName());
            e.printStackTrace();
        }
    }

    // Display results
    if (LanguageSelected.equals("en") ){
        System.out.println("\n--- Journey Analysis ---");
        System.out.println("Total Zigzags Scanned: " + numZigzag);
        System.out.println("Longest Journey: " + longestSLD + " (File: " + longestFile + ")");
        System.out.println("  - Value 1: " + longVal1 + ", Value 2: " + longVal2);
        System.out.println("Shortest Journey: " + shortestSLD + " (File: " + shortestFile + ")");
        System.out.println("  - Value 1: " + shortVal1 + ", Value 2: " + shortVal2);
    }
    else if (LanguageSelected.equals("In")){
        System.out.println("\n--- Analisis Perjalanan ---");
        System.out.println("Total Zigzag yang Dipindai: " + numZigzag);
        System.out.println("Perjalanan Terpanjang: " + longestSLD + " (File: " + longestFile + ")");
        System.out.println("  - Nilai 1: " + longVal1 + ", Nilai 2: " + longVal2);
        System.out.println("Perjalanan Terpendek: " + shortestSLD + " (File: " + shortestFile + ")");
        System.out.println("  - Nilai 1: " + shortVal1 + ", Nilai 2: " + shortVal2);
    }
    else{
        System.out.println("\n--- Journey Analysis ---");
        System.out.println("Total Zigzags Scanned: " + numZigzag);
        System.out.println("Longest Journey: " + longestSLD + " (File: " + longestFile + ")");
        System.out.println("  - Value 1: " + longVal1 + ", Value 2: " + longVal2);
        System.out.println("Shortest Journey: " + shortestSLD + " (File: " + shortestFile + ")");
        System.out.println("  - Value 1: " + shortVal1 + ", Value 2: " + shortVal2);


    }
}
public static void testQRCodeDetection() {
    long endTime = System.currentTimeMillis() + 10000; // 10 seconds timer
    if (LanguageSelected.equals("en")){
        System.out.println("Scanning QR code for 10 seconds...");
    }
    else if (LanguageSelected.equals("In"))
    {
        System.out.println("Memindai kode QR selama 10 detik...");
    }
    else{
        System.out.println("Scanning QR code for 10 seconds...");
    }
    

    try {
        while (System.currentTimeMillis() < endTime) {
            BufferedImage img = API.getQRImage();
            String decodedMessage = API.decodeQRImage(img);

            if (!decodedMessage.isEmpty()) {
                if (LanguageSelected.equals("en") ){
                    System.out.println("SUCCESS: QR code found!");
                    System.out.println("Decoded message: " + decodedMessage);
                }
                else if (LanguageSelected.equals("In")){
                    System.out.println("SUKSES: Kode QR ditemukan!");
                    System.out.println("pesan yang diterjemahkan: " + decodedMessage);
                }
                else{ 
                    System.out.println("SUCCESS: QR code found!");
                    System.out.println("Decoded message: " + decodedMessage);

                }

                int[] extractedValues = extractValuesFromQR(decodedMessage);
                if (extractedValues != null) {
                    executeZigzag(extractedValues[0], extractedValues[1],speed_generator());
                    return;
                } else {
                     if (LanguageSelected.equals("en") ){
                        System.out.println("PLease scan a new qr code");
                     }
                     else if (LanguageSelected.equals("In")){
                        System.out.println("Silakan pindai kode qr baru");
                     }
                     else{
                        System.out.println("PLease scan a new qr code");
                     }

                }
                return;
            }
            Thread.sleep(1000);
        }
        if (LanguageSelected.equals("en") ){
            System.out.println("QR code scan timed out.");
        }
        else if (LanguageSelected.equals("In")){
            System.out.println("Waktu pemindaian kode QR habis.");
        }
        else{
            System.out.println("QR code scan timed out.");
        }

    } catch (Exception e) {
        System.out.println("ERROR: Unable to scan QR code.");
    }
}

// Extract values from QR code
public static int[] extractValuesFromQR(String message) {
    try {
        String[] parts = message.split(":");
        boolean errorFound = false; 
        if (parts.length == 2) {
            int value_1 = Integer.parseInt(parts[0].trim());// turn vvalues to integer and splits them into 2 parts 
            int value_2 = Integer.parseInt(parts[1].trim());
        

            if (value_1 < 15 || value_1 > 85) {
                if (LanguageSelected.equals("en") ){
                    System.out.println("value_1 need to be between 15 or 85 ");
                }
                else if (LanguageSelected.equals("In")){
                    System.out.println("nilai_1 harus berada di antara 15 atau 85");
                }
                else{
                    System.out.println("value_1 need to be between 15 or 85 ");
                }
                errorFound = true; // Mark that an error occurred
            }
             if (value_2%2 !=0 && value_2<=12){
                if (LanguageSelected.equals("en") ){
                    System.out.println("value_2 need to be divisible by 2 and less than or equal to 12 ");
                }
                else if (LanguageSelected.equals("In")){
                    System.out.println("nilai_2 harus habis dibagi 2 dan kurang dari atau sama dengan 12");
                }
                else{
                    System.out.println("value_2 need to be divisible by 2 and less than or equal to 12 ");
                }
                errorFound = true; // Mark that an error occurred
            }
            if (errorFound) {
                return null;
            }
            return new int[] { value_1, value_2 };
        }
        else if (parts.length!=2){
            if (LanguageSelected.equals("en") ){
                System.out.println("Not enough values");
            }
            else if (LanguageSelected.equals("In")){
                System.out.println("Nilai tidak cukup");
            }
            else {
                System.out.println("Not enough values");
            }

        }
    } catch (NumberFormatException e) {
        System.out.println("ERROR: Could not parse values.");
    }
    return null;
}
public static void languageSelector(){// select other language outputs
    System.out.println("Please select a language");
    System.out.println("A.English");
    System.out.println("B.Indonesian");
    try{
        API.disableButton(Button.A);// disable all previous function s
        API.disableButton(Button.B);

        API.enableButton(Button.A, () -> {//enable 
            LanguageSelected = "en";
           System.out.println("Language set to english");
           testQRCodeDetection();
            API.disableButton(Button.A);// disable
            
         });
         API.enableButton(Button.B, () -> {
                
              
            LanguageSelected= "In";
          System.out.println("Bahasa diatur ke Indonesia.");
          testQRCodeDetection();
            API.disableButton(Button.B);
            
         }); 
         // Wait for a language to be selected
         while (LanguageSelected.equals("en") == false && LanguageSelected.equals("in") == false) {
             Thread.sleep(100); // Wait a bit before checking again
         }
    }  catch (Exception e) {
        System.out.println("ERROR occurred when setting up buttons.");
        e.printStackTrace();
        System.exit(5);}
        
}
   
   public static void main(String[] args) {
   API = new SwiftBotAPI();
   languageSelector();
   
   }
}