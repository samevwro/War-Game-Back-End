package WarCardGame;

import java.util.ArrayList;
import java.util.List;
import java.util.Random;

public class Deck {
	
	private List<Card> Deck = new ArrayList<Card>();
	private List<Card> TempDeck = new ArrayList<Card>();
	
	String[] suits = {"Spades", "Diamonds", "Hearts", "Clubs"};
	String[] number = {"2", "3", "4", "5", "6", "7", "8", "9", "10", "Jack", "Queen", "King", "Ace"};
	
	public Deck() {
		for(int i = 0; i < suits.length; i++) {
			for(int j = 0; j < number.length; j++) {
				TempDeck.add(new Card(number[j], suits[i], (j + 2)));
			}}}
	
	public void shuffleDeck() {
		for(int i = 0; i < 52; i++) {
			Random random = new Random(); 
			int randomIndex = random.nextInt(TempDeck.size());
			Deck.add(TempDeck.get(randomIndex));
			TempDeck.remove(randomIndex);
		}}
	
	public List<Card> drawHand(){
		List<Card> tempHand = new ArrayList<Card>();
		for(int i = 0; i < 26; i++) {
			tempHand.add(Deck.get(0));
			Deck.remove(0);
			}
		return tempHand;
	}
	public void deckSize() {
		System.out.println(Deck.size());
	}
	
	public void clearDeck() {
		Deck.clear();
		TempDeck.clear();
	}
}
