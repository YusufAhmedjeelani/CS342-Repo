import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import com.example.demm.Card;

import java.util.ArrayList;

public class BaccaratDealerTest {

    private BaccaratDealer dealer;

    @BeforeEach
    public void setUp() {
        dealer = new BaccaratDealer();
        dealer.generateDeck();
    }

    @Test
    public void testGenerateDeck() {
        assertEquals(52, dealer.getDeckSize());
    }

    @Test
    public void testShuffleDeck() {
        ArrayList<Card> originalDeck = new ArrayList<>(dealer.deck);
        dealer.shuffleDeck();
        assertNotEquals(originalDeck, dealer.deck);
    }

    @Test
    public void testDealHand() {
        ArrayList<Card> dealerHand = dealer.dealHand();
        assertEquals(2, dealerHand.size());
        assertEquals(50, dealer.getDeckSize());
    }

    @Test
    public void testDrawOne() {
        Card drawnCard = dealer.drawOne();
        assertNotNull(drawnCard);
        assertEquals(51, dealer.getDeckSize());
    }

    @Test
    public void testDealHandAfterShuffle() {
        dealer.shuffleDeck();
        ArrayList<Card> dealtHand1 = dealer.dealHand();
        dealer.shuffleDeck();
        ArrayList<Card> dealtHand2 = dealer.dealHand();
        assertNotEquals(dealtHand1, dealtHand2);
    }

    @Test
    public void testDeckEmpty() {
        for (int i = 0; i < 27; i++) {
            dealer.drawOne();
        }
        assertEquals(25, dealer.getDeckSize());
    }
}
