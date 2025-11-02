package application;

import java.util.Scanner;

import entities.AI;
import entities.TicTacToe;

public class Program {

	public static void main(String[] args) {
		
		Scanner sc = new Scanner(System.in);
		AI ai = new AI();
		
		System.out.print("Número de partidas: ");
		int matches = sc.nextInt();
		
		System.out.println();
		
		System.out.println("Modo de jogo: ");
		System.out.println("1 - Contra um amigo");
		System.out.println("2 - Contra uma IA");
		System.out.println("3 - Ensinar uma IA (beta)");
		System.out.print("Modo: ");
		int mode = sc.nextInt();
		
		//Matches loop
		for (int i = 0; i<matches; i++) {
			if (mode==1) {
				newFriendMatch(sc, i+1);
			}
			else if (mode==2) {
				newAiMatch(sc, i+1, ai);
			}
			else if (mode==3) {
				newTeachAiMatch(sc, i+1, ai);
			}
		}
		sc.close();
	}

	public static void newFriendMatch(Scanner sc, int match) {
		TicTacToe ttt = new TicTacToe();
		
		while (ttt.getGameStatus()=="GOING") {
			
			clearScreen();
			System.out.println("PARTIDA #"+match+": ");
			System.out.println();
			System.out.println(ttt);
			System.out.println("Status: "+ttt.getGameStatus());
			System.out.println("Jogador: "+ttt.getPlayerTurn());
			System.out.print("Jogada: ");
			int play = sc.nextInt();
			ttt.addPlay(play);
		}
		
		clearScreen();
		System.out.println("PARTIDA #"+match+": ");
		System.out.println();
		System.out.println(ttt);
		System.out.println("Status: "+ttt.getGameStatus());
		System.out.println("Pressione enter para proseguir");
		sc.nextLine();
		sc.nextLine();
	}
	
	public static void newAiMatch(Scanner sc, int match, AI ai) {
		TicTacToe ttt = new TicTacToe();
		
		while (ttt.getGameStatus()=="GOING") {
			
			clearScreen();
			System.out.println("PARTIDA #"+match+": ");
			System.out.println();
			System.out.println(ttt);
			System.out.println("Status: "+ttt.getGameStatus());
			System.out.println("Jogador: "+ttt.getPlayerTurn());
			System.out.print("Jogada: ");
			int play;
			
			if (ttt.getPlayerTurn() == "X") {
				play = sc.nextInt();
			}
			else {
				play = ai.generatePlay(ttt);
				System.out.println("Jogada gerada: "+play);
			}
			
			ttt.addPlay(play);
		}
		
		clearScreen();
		System.out.println("PARTIDA #"+match+": ");
		System.out.println();
		System.out.println(ttt);
		System.out.println("Status: "+ttt.getGameStatus());
		System.out.println("Pressione enter para proseguir");
		sc.nextLine();
		sc.nextLine();
	}
	
	public static void newTeachAiMatch(Scanner sc, int match, AI ai) {
		TicTacToe ttt = new TicTacToe();
		
		while (ttt.getGameStatus()=="GOING") {
			
			clearScreen();
			System.out.println("PARTIDA #"+match+": ");
			System.out.println();
			System.out.println(ttt);
			System.out.println("Status: "+ttt.getGameStatus());
			System.out.println("Jogador: "+ttt.getPlayerTurn());
			System.out.print("Jogada: ");
			int play;
			
			if (ttt.getPlayerTurn() == "X") {
				play = sc.nextInt();
				ttt.addPlay(play);
			}
			else {
				play = ai.generatePlay(ttt);
				System.out.println("Jogada gerada: "+play);
				ttt.addPlay(play);
				clearScreen();
				System.out.println(ttt);
				System.out.println();
				System.out.println("Foi uma boa jogada?");
				System.out.print("s/n: ");
				sc.nextLine();
				String goodPlay = sc.nextLine();
				
				if (goodPlay.equals("s")) {
					ai.learn(ttt, play);
				}
			}
		}
		
		clearScreen();
		System.out.println("PARTIDA #"+match+": ");
		System.out.println();
		System.out.println(ttt);
		System.out.println("Status: "+ttt.getGameStatus());
		System.out.println("Pressione enter para proseguir");
		sc.nextLine();
		sc.nextLine();
	}
	
	public static void clearScreen() {
		for (int i = 0; i<30; i++) {
			System.out.println();
		}
	}
}
