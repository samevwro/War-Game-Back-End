package WarCardGame;

public class Card {
	String number;
	String suit;
	int value;
	
	public void describe() {
		System.out.print("\n Number: " + number + " ");
		System.out.print("\n Suit: " + suit + " ");
		System.out.print("\n Value: " + value);
	}
	public Card(String number, String suit, int value) {
		this.number = number;
		this.suit = suit;
		this.value = value;
	}
	@Override
	public String toString() {
		return this.number + " of " + this.suit + ": Value " + this.value;
	}
	public int getValue(Card currentCard) {
		return currentCard.value;
	}
}
