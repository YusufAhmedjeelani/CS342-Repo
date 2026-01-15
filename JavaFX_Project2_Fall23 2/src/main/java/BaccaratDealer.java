import java.util.ArrayList;
import java.util.Collections;
import com.example.demm.Card;

public class BaccaratDealer {
    ArrayList<Card> deck;
    private String[] SUITS = { "Hearts", "Diamonds", "Clubs", "Spades" };

    private int[] CARD_VALUES = { 2, 3, 4, 5, 6, 7, 8, 9, 10, 11, 12, 13, 14 };

    private int deckSize = 0;
    public int getDeckSize() {
        return deckSize;
    }
    public BaccaratDealer() {
        deck = new ArrayList<Card>();
    }
    public void setDeckSize(int deckSize) {
        this.deckSize = deckSize;
    }

    public void generateDeck() {
        deck.clear(); 
        for (int suit = 0; suit < 4; suit++) {
            for (int value = 0; value < 13; value++) {
                Card card = new Card(SUITS[suit], CARD_VALUES[value]);
                deck.add(card);
            }
        }
        deckSize = deck.size(); 
    }


    public ArrayList<Card> dealHand() {
        ArrayList<Card> dealerHand = new ArrayList<>();
        shuffleDeck();
        for (int i = 1; i >= 0; i--) {
            dealerHand.add(deck.get(i));
            deck.remove(i);
            deckSize--;
        }
        return dealerHand;
    }


    public Card drawOne() {
        if (deckSize > 0) {
            deckSize--;
            return deck.remove(0);
        } else {
            generateDeck();
            shuffleDeck();
            deckSize = deck.size(); 
            return deck.remove(0); 
        }
    }


    public void shuffleDeck() {
        Collections.shuffle(deck);

    }

    public int deckSize() {
        return deckSize;
    }
}
