package entities;

import entities.ennu.GameStatus;

public class TicTacToe {

	private String[] boardPlaces;
	private GameStatus gameStatus;
	private int playerTurn;
	
	public TicTacToe() {
		boardPlaces = new String[9];
		
		for(int i = 0; i<boardPlaces.length; i++) {
			if (i<6) {
				boardPlaces[i] = "_";
			}
			else {
				boardPlaces[i] = " ";
			}
		}
		gameStatus = GameStatus.valueOf("GOING");
		playerTurn = 1;
	}
	
	public String[] getBoardPlaces() {
		return boardPlaces;
	}
	
	public void addPlay(int place) {
		
		place-=1;
		
		if (isEmpty(place)) {
			if(playerTurn==1) {
				boardPlaces[place]="X";
			}
			else if(playerTurn==2) {
				boardPlaces[place]="O";
			}
		}
		
		changePlayerTurn();
	}
	
	public String getGameStatus() {
		
		String gameStatus;
		
		//X_WIN
		if (boardPlaces[0] == "X" && 
			boardPlaces[1] == "X" &&
			boardPlaces[2] == "X"){
			gameStatus = "X_WIN";
		}
		else if (boardPlaces[3] == "X" && 
				boardPlaces[4] == "X" &&
				boardPlaces[5] == "X") {
			gameStatus = "X_WIN";
		}
		else if (boardPlaces[6] == "X" && 
				boardPlaces[7] == "X" &&
				boardPlaces[8] == "X") {
			gameStatus = "X_WIN";
		}
		else if (boardPlaces[0] == "X" && 
				boardPlaces[3] == "X" &&
				boardPlaces[6] == "X") {
			gameStatus = "X_WIN";
		}
		else if (boardPlaces[1] == "X" && 
				boardPlaces[4] == "X" &&
				boardPlaces[7] == "X") {
			gameStatus = "X_WIN";
		}
		else if (boardPlaces[2] == "X" && 
				boardPlaces[5] == "X" &&
				boardPlaces[8] == "X") {
			gameStatus = "X_WIN";
		}
		else if (boardPlaces[0] == "X" && 
				boardPlaces[4] == "X" &&
				boardPlaces[8] == "X") {
			gameStatus = "X_WIN";
		}
		else if (boardPlaces[2] == "X" && 
				boardPlaces[4] == "X" &&
				boardPlaces[6] == "X") {
			gameStatus = "X_WIN";
		}//O
		else if (boardPlaces[0] == "O" && 
				boardPlaces[1] == "O" &&
				boardPlaces[2] == "O"){
			gameStatus = "O_WIN";
		}
		else if (boardPlaces[3] == "O" && 
				boardPlaces[4] == "O" &&
				boardPlaces[5] == "O") {
			gameStatus = "O_WIN";
		}
		else if (boardPlaces[6] == "O" && 
				boardPlaces[7] == "O" &&
				boardPlaces[8] == "O") {
			gameStatus = "O_WIN";
		}
		else if (boardPlaces[0] == "O" && 
				boardPlaces[3] == "O" &&
				boardPlaces[6] == "O") {
			gameStatus = "O_WIN";
		}
		else if (boardPlaces[1] == "O" && 
				boardPlaces[4] == "O" &&
				boardPlaces[7] == "O") {
			gameStatus = "O_WIN";
		}
		else if (boardPlaces[2] == "O" && 
				boardPlaces[5] == "O" &&
				boardPlaces[8] == "O") {
			gameStatus = "O_WIN";
		}
		else if (boardPlaces[0] == "O" && 
				boardPlaces[4] == "O" &&
				boardPlaces[8] == "O") {
			gameStatus = "O_WIN";
		}
		else if (boardPlaces[2] == "O" && 
				boardPlaces[4] == "O" &&
				boardPlaces[6] == "O") {
			gameStatus = "O_WIN";
		}
		else if (isThereAnyEmptyPlace()) {
			gameStatus = "GOING";
		}
		else {
			gameStatus = "TIED";
		}
		
		this.gameStatus = GameStatus.valueOf(gameStatus);
		
		return this.gameStatus.toString();
	}
	
	public String getPlayerTurn() {
		if (playerTurn==1) {
			return "X";
		}
		else {
			return "O";
		}
	}
	
	public boolean isThereAnyEmptyPlace() {
		for (int i = 0; i<9; i++) {
			if (isEmpty(i)==true) {
				return true;
			}
		}
		return false;
	}
	
	public boolean isEmpty(int place) {
		
		if (place>-1 && place<9) {
			if (boardPlaces[place]==" "||boardPlaces[place]=="_") {
				return true;
			}
			else {
				return false;
			}
		} 
		else {
			return false;
		}
	}
	
	public void changePlayerTurn(){
		if (playerTurn == 1) {
			playerTurn = 2;
		}
		else if (playerTurn == 2) {
			playerTurn = 1;
		}
	}
	
	public String toString() {
		StringBuilder sb = new StringBuilder();
		sb.append(boardPlaces[0]+"|"+boardPlaces[1]+"|"+boardPlaces[2]+ "\n");
		sb.append(boardPlaces[3]+"|"+boardPlaces[4]+"|"+boardPlaces[5]+ "\n");
		sb.append(boardPlaces[6]+"|"+boardPlaces[7]+"|"+boardPlaces[8]);
		
		return sb.toString();
	}
}
