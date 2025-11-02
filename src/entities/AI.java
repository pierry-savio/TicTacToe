package entities;

import java.util.ArrayList;
import java.util.Random;

public class AI {
	
	private ArrayList<String[]> learnedBoardPlaces = new ArrayList<>();
	private ArrayList<Integer> learnedPlays = new ArrayList<>();
	
	public AI() {
	}
	
	public int generatePlay(TicTacToe ttt) {
		
		int play = 1;
		
		if (isThereALearnedPlay(ttt) != -1) {
			play = isThereALearnedPlay(ttt);
		}
		else {
			
			Random r = new Random();
			play = r.nextInt(1,10);
			
			while (ttt.isEmpty(play-1)==false) {
				play = r.nextInt(1,10);
			}
		}
		
		return play;
	}
	
	public int isThereALearnedPlay(TicTacToe ttt) {
		
		int x = -1;
		
		for(int i = 0; i<learnedPlays.size(); i++) {
			if (ttt.getBoardPlaces() != learnedBoardPlaces.get(i)) {
				x = -1;
			}
			else {
				return learnedPlays.get(i);
			}
		}
		return x;
	}
	
	public void learn(TicTacToe ttt, int play) {
		
		String[] previousBoard = ttt.getBoardPlaces();
		
		if (play<6) {
			previousBoard[play] = "_";
		}
		else {
			previousBoard[play] = " ";
		}
		
		learnedBoardPlaces.add(previousBoard);
		learnedPlays.add(play);
	}
}
