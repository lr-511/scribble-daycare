package loveForGimble;

public class ScoreKeeper {

	public static int loveScore = 0;
	
	public static int score(int input) {

		//for calculating score. numbers and operations can be changed of course
		
		if(input <= 0) {
			return input*10 - 100; //lowest: -400 (if input is -30), highest: -100
		}
		else if(input <= 30) {//lowest: -98, highest: -40
			return (input*2)-100;
		}
		else if(input <= 60) {//lowest: -35, highest: 40
			return input - 20;
		}
		else if (input <= 90) {//lowest: 45, highest: 65
			return input/2 + 20;
		}
		else return input/2 + 50; //lowest: 95
	}
	
	
}
