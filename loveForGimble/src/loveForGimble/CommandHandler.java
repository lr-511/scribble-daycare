package loveForGimble;

import java.util.Scanner;
import java.util.Set;
import java.util.HashSet; // ADDED: For efficient command lookup

public class CommandHandler {
    private final Scanner scanner;
    private final ScribbleDaycare daycare;
    private final ScribbleHealthManager health;

    private final String daycareCommands =  "Commands: \n    "
            + "adopt        - add a new scribble to your daycare + 2 hr\n    "
    		+ "select [name] - chose the scribble to interact with\n    "
    		+ "list         - list all scribbles\n    "
    		+ "wait         - wait 1 hour (+1hr)\n  "
    		//+ "quit         - exit game\n  "
    		+ "While caring for scribble:\n    "
    		+ "rename   - rename this scribble\n    "
    		+ "feed     - increase fullness       + 1 hr\n    "
            + "bathe    - increase cleanliness    + 1 hr\n    "
    		+ "toilet   - increase relievedness   + 1 hr\n    "
    		+ "snuggle  - increase happiness      + 1 hr\n    "
    		//+ "play     - increase happiness more + 1 hr\n    "
    		+ "nap      - increase wakefulness    + 1 hr\n    "
    		+ "bedtime  - increase wakefulness    over time\n    "
    		+ "playtime - increase happiness      over time\n    "
    		+ "wait     - wait 1 hour             + 1hr\n    "
    		+ "rehome   - find a new loving home and say goodbye\n    "//not super happy with this description cuz its kinda long
    		+ "alumni   - list the scribbles who have moved on\n	"
    		+ "done     - finish caring for this scribble\n    "; 

    public CommandHandler(ScribbleDaycare daycare, Scanner scanner, ScribbleHealthManager health) {
        this.daycare = daycare;
        this.scanner = scanner;
        this.health = health;
       
    }

    public void run() {
        while (true) {
        	prompt();
            System.out.print("> ");
            String input = scanner.nextLine().trim(); 
            
            if (input.isEmpty()) continue; 

            handleDaycareCommand(input);

        }
    }

    public String getScannerLine() {
        return scanner.nextLine().trim();
    }

    private void prompt() {
    	int scrCount = daycare.getScribbleCount();

    	if (health.currentScrib == null) {
    		//System.out.println("\nWhat would you like to do?");
    		System.out.println("\nNo scribble selected - "+scrCount+" scribble"+(scrCount == 1 ? " - ":"s - ")+
    				ScoreKeeper.loveScore + " points - "+ ScribbleDaycare.hour + " o'clock - day "+ ScribbleDaycare.day);
    		}
    	else if(!health.currentScrib.canBeSelected) {
			health.currentScrib = null;//NOT THE PLACE TO DO THIS
			System.out.println("debug: thing happened");
			prompt();
    	}

    	else {
    		System.out.println("\nCaring for: "+health.currentScrib.name+" - "+scrCount+" scribble"+(scrCount == 1 ? " - ":"s - ")+
    				ScoreKeeper.loveScore + " points - "+ ScribbleDaycare.hour + " o'clock - day "+ ScribbleDaycare.day);
    	}
    }

    private void handleDaycareCommand(String input) {
        String[] parts = input.trim().toLowerCase().split("\\s+", 2);
        String command = parts[0];
        String argument = parts.length > 1 ? parts[1] : "";

        switch (command) {

            // ===== DAYCARE-LEVEL COMMANDS =====
            case "adopt" -> health.currentScrib = daycare.adoptNewScribble();

            case "check", "select","status" -> {

                if (argument.isEmpty()) {
                	if(health.currentScrib != null) {
                		health.currentScrib.seeStatus();
                	return;}
                    System.out.println("Usage: select [name or number]");
                    daycare.listScribbles();
                    return;
                }

                Scribble found = daycare.findScribble(argument);
                if (found != null) {
                    health.checkScrib(found);
                } else {
                    System.out.println("No Scribble named or numbered '" + argument + "'!");
                }
            }

            case "list" -> daycare.listScribbles();
            case "wait" -> health.tickOnCommand();
            case "help" -> System.out.println(daycareCommands);
            case "alumni" -> daycare.alumniList();
           case "quit", "exit" -> {           
        	   System.out.println("Goodbye!");
               System.exit(0);
           	}

            // ===== SCRIBBLE-LEVEL COMMANDS =====
            case "rename", "feed", "bathe", "toilet",
                 "pet","play", "nap", "bedtime", "playtime",
                  "rehome","snuggle","cuddle", "done","sleep","naptime" -> {

                if (health.currentScrib == null || !health.currentScrib.canBeSelected) {
                    System.out.println("You must check a Scribble first.");
                    return;
                }
                handleScribbleCommand(command);
            }

            default -> System.out.println("Unknown command. Type \"help\" for a list of commands.");
        }
    }
    private void handleScribbleCommand(String command) {
        switch (command) {
            case "stop" -> System.out.println("Use \"bedtime\" or \"playtime\" again to stop a scribble sleeping or playing.");
            case "rename" -> daycare.renameScribble(health.currentScrib, false);
            case "feed" -> health.feed();
            case "bathe" -> health.bathe();
            case "toilet" -> health.toilet();
            case "pet","snuggle","cuddle" -> health.pet();
            case "nap","naptime" -> health.nap();
            case "bedtime","bed","sleep" -> health.bedtime();
            case "playtime", "play" -> health.playtime();
            case "rehome" -> {
            	if (confirmRehome(health.currentScrib.name)) {
                	daycare.reHome(health.currentScrib);
            	}
            	else {
					System.out.println("Canceled.");
				}
            
            }
            case "done" -> {
                System.out.println("Returning to daycare...");
                health.currentScrib = null;
            }
        }
    }

    private boolean scribIsSelected() {
        if(health.currentScrib == null||!health.currentScrib.canBeSelected) {
            System.out.println("Select a Scribble with \"check [name or number]\".");
            return false;
        }
        return true;
    }
    
    private boolean confirmRehome(String scName) {
    	
    	System.out.println("Find "+ scName +" a new home? You'll gain or lose points based on their health,"
    			+" and you can't care for them anymore."
    			+"\n			[yes] to confirm, [no] to cancel.");
    	while(true) {
    		String input = scanner.nextLine();
    		if(input.equalsIgnoreCase("yes")) {
    			return true;
    		}
    		else if (input.equalsIgnoreCase("no")) {
    			return false;
    		}
    		else {
    			System.out.println("			[yes] to confirm, [no] to cancel.");
    		continue;
    		}
    		
    	}
    	
    }


}

