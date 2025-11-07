package WarCardGame;

import java.util.ArrayList;
import java.util.List;

public class Player {

	private List<Card> playersHand = new ArrayList<Card>();
	private String playerName = "";
	private int score = 0;
	
	//Need to pass Deck.retriveHand() method into to populate hand
	public Player(String name) {
		this.playerName = name;
	}
	
	public String playerName() {
		return playerName;
	}
	
	public void getHand(List<Card> hand) {
		playersHand.addAll(hand);
	}
	
	public void WonThisRound() {
		score += 1;
	}
	
	public Card flipNextCard() {
		return playersHand.get(0);
	}
	
	public void removeFlipedCard() {
		playersHand.remove(0);
	}
	
	public int playerScore() {
		return score;
	}
	
	public void describe(){
		System.out.println(playerName);
		System.out.println(playersHand);
	}
	//Debugging method
	public int cardsInHand() {
		return playersHand.size();
	}
}
