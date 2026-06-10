package loveForGimble;

import java.util.Random;
import java.util.Random.*;

public class Scribble{

	
	public String name;
	public int age;
	public int size;
	
	public enum act{
		playing,
		sleeping,
		normal
	}
	
	public act activity = act.normal;
	
	
	public int full = 50, clean = 50, wake = 50, relief = 50, happy = 50;
	public boolean needsToBeTaken = false;
	public boolean canBeSelected = true; //turns false when scribs have moved out
	//public boolean playing = false;
	//or use an enum/option for "state" like sleeping, playing, etc
	
	Random rand = new Random();
	public Scribble(int age, int size) {
		
		this.age = age;
		this.size = size;
		
		full = rand.nextInt(20,40);
		clean = rand.nextInt(10,60);
		wake = rand.nextInt(10,30);
		relief = rand.nextInt(20,80);
		happy = rand.nextInt(20,70);
	}
	
	public void seeStatus() {
		
		//Scrib really needs a bath!
		//Scrib needs the toilet!
		//Scrib might want some food!
		//...to play ...a nap! ...some love!
		
		// :D :) :| :/ :(
		int averageHealth = (full + clean + wake + relief + happy)/5;
		System.out.println("Average Health: " + averageHealth + " " + getEmoticon(averageHealth)) ;
		
		System.out.println("Fullness: "+ full+" "+ getEmoticon(full));
		System.out.println("Cleanliness: "+ clean+" "+ getEmoticon(clean));
		System.out.println("Wakefullness: "+ wake+" "+ getEmoticon(wake));
		System.out.println("Relievedness: "+ relief+" "+ getEmoticon(relief));
		System.out.println("Happiness: "+ happy+" "+ getEmoticon(happy));
		
		if( activity == act.sleeping) System.out.println("Currently asleep!");
		if( activity == act.playing) System.out.println("Currently playing!");
		
		
		
	}
	
	
	public static String getEmoticon(int value) {
	    if (value < 20) {        // 0-10
	        return ":(";
	    } else if (value < 40) { // 20-30
	        return ":/";
	    } else if (value < 60) { // 40-50
	        return ":|";
	    } else if (value < 80) { // 60-70
	        return ":)";
	    } else if (value >= 80) { // 80
	        return ":D";
	    } else {                 
	        return "";
	    }
	

		
	}

	public void onTick() {
    	//happen no matter what
 //if normal, all stats except this decrease by 2
    	
    	//if playing, make dirty/dirtier 
    	if(activity == Scribble.act.playing) {
    		happy += 20;
    		clean -= 5;
        	wake -= 6; 
        	full -= 5;
        	relief -= 3;
    	}
    	//if sleeping, do not make dirty, slower sad     	
    	else if(activity == Scribble.act.sleeping) {
    		if(happy < 20 || rand.nextInt(0,10) == 0) {
    			System.out.println(name + " had a nightmare and woke up scared!");
    			happy -= 20;
    		activity = Scribble.act.normal;
    		}
    		else {
	    		wake += 20;
	    		happy -= 1;
    		}
        	full -= 2;
        	relief -= 2;

    	}
    	else { //happens if normal
        	clean -= 4;
        	wake -= 5; 
        	happy -= 3;
        	full -= 4;
        	relief -= 3;
    	}
    	checkAfterTick();

	}
	private void checkAfterTick() {
		
		if(relief < -20 ||wake < -20 || full < -20 || clean < -30 || happy < -30) {
			needsToBeTaken = true;
		}
		else if(relief < -10 ||wake < -10 || full < -10 || clean < -20 || happy < -20) {
			System.out.println(name+ " could get taken away soon due to low health!");
		}
		//tbh could maybe make it more efficient by adding repeated strings but it's prolly not worth it
		if(relief <= 10) {
			
			if(activity == act.sleeping) {
				
				if(rand.nextInt(0,4) == 1) {
					//piss the bed
					activity = act.normal;
					System.out.println(name + " woke up after wetting the bed...");
					relief = 100;
					if (clean > 0) clean = 0;
					else clean -= 20;
					happy -= 30;
				}
				else {
					//wake up
					activity = act.normal;
					System.out.println(name + " woke up and needs to use the toilet!");
				}
				
				
				
				//wake up

			}
			else if( activity == act.playing) {
				//stop playing
				activity = act.normal;
				System.out.println(name + " stopped playing and needs to use the toilet!");
			}
			else { //if normal mode 
				
				System.out.println(name + " needs to use the toilet!");
			}
			
		}
		if(full <= 10) {
			if(activity == act.sleeping) {
				//wake up
				activity = act.normal;
				System.out.println(name + " woke up and needs to eat something!");
			}
			else if( activity == act.playing) {
				//stop playing
				activity = act.normal;
				System.out.println(name + " stopped playing and needs to eat something!");
			}
			else { //if normal mode 
				
				System.out.println(name + " needs to eat something!");
			}
		}
		if(wake <= 10) {
			if(activity == act.sleeping); //if sleeping, ignore wake value
			else if( activity == act.playing) {
				//stop playing
				activity = act.normal;
				System.out.println(name + " stopped playing and needs to sleep!");
			}
			else { //if normal mode 
				
				System.out.println(name + " needs to sleep!");
			}
		}
		if (clean <= 10) {
			System.out.println(name + " needs a bath!");
		}
		if(happy <= 10) {
			if(activity == act.playing); //if playing, ignore happy value
			else if( activity == act.sleeping) {
				//stop playing
				activity = act.normal;
				System.out.println(name + " woke up and is super sad!");
			}
			else { //if normal mode 
				
				System.out.println(name + " is super sad!");
			}
		}

		ScoreKeeper.loveScore += calculateLoveScore();

	}
	
	public int calculateLoveScore() {
		return ScoreKeeper.score(relief) + ScoreKeeper.score(full) + ScoreKeeper.score(happy) + ScoreKeeper.score(wake) + ScoreKeeper.score(clean);
	}

}
