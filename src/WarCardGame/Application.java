package WarCardGame;

public class Application {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		boolean game = true;
		int tiedTurns = 0;
		
		while(game == true) {
			
			Deck deck1 = new Deck();
			Player P1 = new Player();
			Player P2 = new Player();
			
			deck1.populateDeck();
			deck1.shuffleDeck();
			
			P1.getHand(deck1.RetriveHand());
			P2.getHand(deck1.RetriveHand());
			
			if(P1.getCurrentCard(0).value > P2.getCurrentCard(0).value) {
				
			}
		}
	
	}}
