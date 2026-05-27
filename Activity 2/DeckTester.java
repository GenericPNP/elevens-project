package elevens;
/**
 * This is a class that tests the Deck class.
 */
public class DeckTester {

	/**
	 * The main method in this class checks the Deck operations for consistency.
	 *	@param args is not used.
	 */
	public static void main(String[] args) {
		
		String[] deck1Ranks = {"A", "B", "C"};
		String[] deck1Suits = {"Giaraffes", "Lions"};
		int[] deck1Values = {2, 1, 6};
		
		String[] deck2Ranks = {"J", "5", "7"};
		String[] deck2Suits = {"Turtles", "Bears"};
		int[] deck2Values = {10, 6, 7};
		
		String[] deck3Ranks = {"8", "A", "4"};
		String[] deck3Suits = {"Monkeys", "Owls"};
		int[] deck3Values = {8, 1, 4};
		
		Deck deck1 = new Deck(deck1Ranks, deck1Suits, deck1Values);
		Deck deck2 = new Deck(deck2Ranks, deck2Suits, deck2Values);
		Deck deck3 = new Deck(deck3Ranks, deck3Suits, deck3Values);
		
		
		/*
		System.out.println(deck1.size());
		System.out.println(deck1.deal());
		System.out.println(deck1.size());
		*/
		
		//System.out.println(deck1.toString());
		//System.out.println(deck2.toString());
		//System.out.println(deck3.toString());
		
		int[] a1 = {1, 2, 3, 4};
		int[] a2 = {4, 3, 2, 1};
		
		System.out.println("Permutations?: "+Shuffler.arePermutations(a1, a2));
		
	}
}