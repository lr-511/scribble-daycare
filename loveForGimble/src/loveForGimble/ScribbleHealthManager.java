package loveForGimble;
import java.util.*;

import loveForGimble.Scribble.act;
public class ScribbleHealthManager {

	
	Scribble currentScrib;
	public boolean inDaycareMode = true;
	public ScribbleHealthManager(TimeKeeper tk) {this.tk = tk;}
	private final TimeKeeper tk;

	
	
	public void checkScrib(Scribble target) {
		if(!target.canBeSelected) return;
    	System.out.println("How're you doing, "+ target.name+"?");
    	currentScrib = target;
    	currentScrib.seeStatus();
    } 
	
	
	
	public void feed() {
		activityCheck();
		currentScrib.full += 30;
		currentScrib.relief -= 4;
		tk.tick();

		System.out.println("Fed "+ currentScrib.name+"! Current fullnes: "+
		currentScrib.full + " " + Scribble.getEmoticon(currentScrib.full));

	}
	
	public void bathe() {
		activityCheck();
		currentScrib.clean += 80;
		tk.tick();
		System.out.println("Helped "+ currentScrib.name+" have a bath! Current cleanliness: "+
		currentScrib.clean + " " + Scribble.getEmoticon(currentScrib.clean));

	}
	
	public void toilet() {
		activityCheck();
		currentScrib.relief = 100;
		tk.tick();
		//relief should not ever be more than 10
		System.out.println(""+ currentScrib.name+" used the toilet! Current relievedness: "+
		currentScrib.relief + " " + Scribble.getEmoticon(currentScrib.relief));

	}
	
	public void pet() {
		activityCheck();
		currentScrib.happy += 30;
		currentScrib.clean -= 2;
		tk.tick();
		System.out.println("Pet "+ currentScrib.name+"! Current hapiness: "+
		currentScrib.happy + " " + Scribble.getEmoticon(currentScrib.happy));

	}

	public void nap() {
		activityCheck();
		currentScrib.wake += 40;
		currentScrib.full -= 1;
		tk.tick();
		System.out.println("Tucked "+ currentScrib.name+" in for a nap! Current wakefullness: "+
		currentScrib.wake + " " + Scribble.getEmoticon(currentScrib.wake));

	}


	
	public void bedtime() {
		
		if(currentScrib.activity == act.sleeping) {
			//if sleeping, stop
			currentScrib.activity = Scribble.act.normal;
			System.out.println(currentScrib.name+" has been woken up.");

		}
		else {
			//if not sleeping, start
			currentScrib.activity = Scribble.act.sleeping;
			System.out.println("Tucked "+ currentScrib.name+ " in for bedtime! They'll sleep until woken up.");
			
		}
	}
	
	public void playtime() {
		if(currentScrib.activity == act.playing) {
			//if playing, stop
			currentScrib.activity = Scribble.act.normal;
			System.out.println(currentScrib.name+" has stopped playing.");

		}
		else {
			//if not playing, start
			currentScrib.activity = Scribble.act.playing;
			System.out.println("Let "+currentScrib.name+" play! They'll play until stopped.");
			
		}

	}
	
	private void activityCheck() {
		if(currentScrib.activity == act.sleeping) {
			bedtime(); //wake up (may pose a problem as this is the method for the bedtime command,
						//if bedtime is changed, that will affect this...
		}
		else if(currentScrib.activity == act.playing) {
			playtime(); //same possible problem as with bedtime
			}
	}

	public void therapy() {
		
	}
	

	public void tickOnCommand() {
		tk.tick();
	}
	 
}
