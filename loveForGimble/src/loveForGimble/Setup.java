package loveForGimble;

import java.util.Scanner;

public class Setup {
    public static void main(String[] args) {
    	
    	
        Scanner scanner = new Scanner(System.in); // ✅ One shared Scanner
        
        TimeKeeper tk = new TimeKeeper();
        
        ScribbleDaycare daycare = new ScribbleDaycare();
        daycare.scanner = scanner;
        ScribbleHealthManager health = new ScribbleHealthManager(tk);
        CommandHandler handler = new CommandHandler(daycare, scanner, health);



        tk.addListener(daycare);
        tk.addListener(() -> {
            //System.out.println("Lambda Listener: tick happened");
        });

        
        
        
        System.out.println("Welcome to the Little Scribble Daycare!");
        
        System.out.println("Write \"help\" for a list of commands!");
        
        handler.run();

        scanner.close(); // Always close once done
    }
}
