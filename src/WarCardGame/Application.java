package WarCardGame;

import java.util.Scanner;

public class Application {

	public static void main(String[] args) {
		
		Scanner s = new Scanner(System.in);
		int tiedTurns = 0;
		//Creating the new deck and players
		Deck deck1 = new Deck();
		
		//this is to ask the user to input the player names
		System.out.println("Input player 1 name:");
		Player P1 = new Player(s.nextLine());
		
		System.out.println("Input player 2 name:");
		Player P2 = new Player(s.nextLine());
		s.close();
		//This method shuffles the deck 
		deck1.shuffleDeck();
		
		//This then takes half the deck and gives it to the players hand
		P1.getHand(deck1.drawHand());
		P2.getHand(deck1.drawHand());
		
		//The for loop where the game his 
		for(int i = 0; i < 26; i++) {
			
			if(P1.flipNextCard().value > P2.flipNextCard().value) {
				System.out.println(P1.playerName() + "'s card: " + P1.flipNextCard() + " || " + P2.playerName() + "'s card: " + P2.flipNextCard());
				System.out.println(P1.playerName() + " wins this round!");
				System.out.println();
				System.out.println(P1.playerName() + "'s points: " + P1.playerScore() + " || " + P2.playerName() + "'s points: " + P2.playerScore());
				System.out.println("----------------------End of Round------------------------");
				System.out.println();
				P1.WonThisRound();
				P1.removeFlipedCard();
				P2.removeFlipedCard();
			}
			else if(P1.flipNextCard().value < P2.flipNextCard().value) {
				System.out.println(P1.playerName() + "'s card: " + P1.flipNextCard() + " || " + P2.playerName() + "'s card: " + P2.flipNextCard());
				System.out.println(P2.playerName() + " wins this round!");
				System.out.println();
				System.out.println(P1.playerName() + "'s points: " + P1.playerScore() + " || " + P2.playerName() + "'s points: " + P2.playerScore());
				System.out.println("----------------------End of Round------------------------");
				System.out.println();
				P2.WonThisRound();
				P1.removeFlipedCard();
				P2.removeFlipedCard();
			}
			else {
				System.out.println(P1.playerName() + "'s card: " + P1.flipNextCard() + " || " + P2.playerName() + "'s card: " + P2.flipNextCard());
				System.out.println("It's a tie, no one gets a point");
				System.out.println();
				System.out.println(P1.playerName() + "'s points: " + P1.playerScore() + " || " + P2.playerName() + "'s points: " + P2.playerScore());
				System.out.println("----------------------End of Round------------------------");
				System.out.println();
				tiedTurns += 1;
				P1.removeFlipedCard();
				P2.removeFlipedCard();
			}
		}
	if(P1.playerScore() > P2.playerScore()) {
		System.out.println(P1.playerName() + " WINS!!");
		System.out.println(P1.playerName() + "'s points: " + P1.playerScore() + " || " + P2.playerName() + "'s points: " + P2.playerScore());
		System.out.println("Turns tied: " + tiedTurns);
	}else if(P1.playerScore() < P2.playerScore()) {
		System.out.println(P2.playerName() + " WINS!!");
		System.out.println(P1.playerName() + "'s points: " + P1.playerScore() + " || " + P2.playerName() + "'s points: " + P2.playerScore());
		System.out.println("Turns tied: " + tiedTurns);
	}
	else {
		System.out.println("The game was a draw");
		System.out.println(P1.playerName() + "'s points: " + P1.playerScore() + " || " + P2.playerName() + "'s points: " + P2.playerScore());
		System.out.println("Turns tied: " + tiedTurns);
	}
	}}
