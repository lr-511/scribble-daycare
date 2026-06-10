package loveForGimble;

import java.util.*;
import java.util.concurrent.CountDownLatch;
import java.util.regex.*;



/*to do: 
 * 
 * fix help command list
 * --make happyness related to other stats
 * --add mins and maxes to scibble stats
 * clearer tutorial/what to do: checking, score
 * --scribs get taken away if they have low health (bad for love score)
 * --you can find homes for scribs, higher health gives love score,
 * --low health takes it away (though less than having them taken)
 * add therapy for when scribble is sad
 * fix the command handler's reference to health manager  ???? i dont remember what this means
 * --look into events for health manager, so that ticks can report back on health conditions--
 * --make the observe function--
 * --make the observe function give warnings on scribs-- warnings on ticks instead
 * --make the game tick through time--
 * --add scribble states + implement!!--
 * --fix problem with ticks undoing care's effects / "current value" misrepresenting-- still not great tbh
 * --add "love score" - goes up for each scrib you care for-- obs still needs work but base is there
 * --make it so no 2 scribs with the same name - COMPLETED!!
*/


public class ScribbleDaycare implements TimeListener {
	
	
	


	
	
    private List<Scribble> scribbles = new ArrayList<>();
    private List<Scribble> scToRehome = new ArrayList<>();
    private final Random random = new Random();

    private List<String> allumni =  new ArrayList<String>();
    public static int hour = 9;
    public static int day = 1;
    public Scanner scanner;
    
    private boolean processingTick; // used so scribs arent removed from the list until after onTick()
    
    public Scribble adoptNewScribble() {
    	onTick(); onTick(); //pass two hours. is this the best way to do this? probably not, idk.
    	int age = random.nextInt(0, 4);
        int size = random.nextInt(1, 8);
        Scribble newScrib = new Scribble(age, size);

        System.out.println("Your new Scribble is " + age + " years old and " + size + " cm long!");

        renameScribble(newScrib, true);

        scribbles.add(newScrib);
        return newScrib;
        
        
    }

    public void renameScribble(Scribble scrib,boolean firstTimeNamed) {
    	if(!firstTimeNamed) System.out.println("Type 'done' to cancel");
    	
        System.out.println("Give your Scribble a name: ");
        String newName = scanner.nextLine().trim();
        String regex = "[a-zA-Z]";  // regex to check if string contains any letters
        Matcher mat =  Pattern.compile(regex).matcher(newName);
        if(newName.equalsIgnoreCase("done")) {
        	
        	if(firstTimeNamed) {
        		System.out.println("That name doesn't work.");
        		renameScribble(scrib, true);
        		return;
        	}else {
        		return;
        	}
        	
        }
        else if (newName.isBlank()) {
    		System.out.println("Name cannot be blank.");
    		renameScribble(scrib, firstTimeNamed);
    		return;
        }

        else if(!mat.find()) {
    		System.out.println("Name must contain at least one letter.");
    		renameScribble(scrib, firstTimeNamed);
    		return;
        }
        boolean nameIsUnique = true;
        for (Scribble s : scribbles) {
        	
        	if (s.name.equalsIgnoreCase(newName)) nameIsUnique = false;
        	
        }
        if(nameIsUnique) {
            scrib.name = newName;
            System.out.println("Hello, " + newName + "!");
        }else {
        	System.out.println("You already have a Scribble named \'"+newName+"\'!");
        	renameScribble( scrib, firstTimeNamed);
        }

    }



    public void listScribbles() {
    	if( scribbles.size() == 0) {
    		System.out.println("You have no scribbles yet!");
    	}
        for (int i = 0; i < scribbles.size(); i++) {
            Scribble s = scribbles.get(i);
            System.out.println((i + 1) + ". " + s.name + " — " + s.age + " yrs, " + s.size + " cm");
        }
    }

    public Scribble findScribble(String target) {
        try {
            int index = Integer.parseInt(target) - 1;
            if (index >= 0 && index < scribbles.size()) {
                return scribbles.get(index);
            }
        } catch (NumberFormatException ignored) {}

        return scribbles.stream()
                .filter(s -> s.name.equalsIgnoreCase(target))
                .findFirst()
                .orElse(null);
    }


    public int getScribbleCount() {
        return scribbles.size();
    }
    	

@Override
	public void onTick() {
	    hour++;
	    if (hour > 24) {
	    	hour = 1;
	    	day++;
	    }
	    
	    // Forward the tick to all Scribbles

	    for (Scribble scribble : scribbles) {
	    	//System.out.println(scribble.name + " can be checked: "+ scribble.canBeSelected);
	    	
	    	
	        if (scribble.needsToBeTaken) {
	        	scToRehome.add(scribble);
				//reHome(scribble);
			}
	        else {
		        scribble.onTick();
			}
	    }for (Scribble sc : scToRehome) {
	    	reHome(sc);
	    }scToRehome.clear();

    }
    
	public void reHome(Scribble sc){
		
		int homeScore = sc.calculateLoveScore() * 10;// calculated value based on health of scrib
		
		allumni.add(" "+sc.name + ", at " + sc.age + ", "+ sc.size + " cm. ("+(homeScore >0 ? "+" : "") +homeScore+")" );
		
		String message = (sc.name+" found a loving forever home. ");

		if(homeScore >0) {
			
			message += ( sc.name + " will miss you! Score gained: " + homeScore + ". ");
		}
		else {
			message += (sc.name + " will be better taken care of now. Score lost: " + homeScore + ". " );
		}
	
		System.out.println(message);
		ScoreKeeper.loveScore += homeScore;

		sc.canBeSelected = false;
		
		scribbles.remove(sc);

		//adonTick();
		
	}

	public void alumniList() {
		if (allumni.size() == 0) System.out.println("No scribbles have left yet.");
		else {
				System.out.println("		╔═*.·:·.✧ ✦ ✧.·:·.*═╗ ");
			for (String string : allumni) {
				System.out.println("		"+string);
				System.out.println("    		⋆﹥━━━━━━━━━━━━━━━﹤⋆");
			}
				System.out.println("		╚═*.·:·.✧ ✦ ✧.·:·.*═╝ ");
		}
	}
	
	

}

    

