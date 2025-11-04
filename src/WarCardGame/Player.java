package WarCardGame;

import java.util.ArrayList;
import java.util.List;

public class Player {

	private List<Card> playersHand = new ArrayList<Card>();
	private List<Card> currentCard = new ArrayList<Card>();
	
	//Need to pass Deck.retriveHand() method into to populate hand
	public void getHand(List<Card> hand) {
		playersHand.addAll(hand);
	}
	
	public void clearHand() {
		currentCard.clear();
	}
	
	public List<Card> getNextCard() {
		currentCard.add(playersHand.get(0));
		playersHand.remove(0);
		return currentCard;
	}
	
	public int cardsInHand() {
		return playersHand.size();
	}
	
	public void addCards(List<Card> hand) {
		playersHand.addAll(hand);
	}
	
	public Card getCurrentCard(int index){
		return currentCard.get(index);
	}
	public List<Card> getHand(){
		return playersHand;
	}
}
