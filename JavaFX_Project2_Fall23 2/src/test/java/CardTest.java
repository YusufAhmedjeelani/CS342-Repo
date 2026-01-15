import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;
import com.example.demm.Card;

public class CardTest {

    @Test
    public void testCardCreationWithDifferentValue() {
        Card card = new Card("Spades", 9);
        
        assertEquals("Spades", card.getSuite());
        assertEquals(9, card.getValue());
        assertEquals("9 of Spades.png", card.getCardImageView());
    }

    @Test
    public void testCardCreation() {
        Card card = new Card("Diamonds", 6);

        assertEquals("Diamonds", card.getSuite());
        assertEquals(6, card.getValue());
        assertEquals("6 of Diamonds.png", card.getCardImageView());
    }

    @Test
    public void testSettersAndGetters() {
        Card card = new Card("Hearts", 13);

        card.setSuite("Clubs");
        card.setValue(8);
        card.setCardImageView("8 of Clubs.png");

        assertEquals("Clubs", card.getSuite());
        assertEquals(8, card.getValue());
        assertEquals("8 of Clubs.png", card.getCardImageView());
    }

    @Test
    public void testCardCreationWithFaceCard() {
        Card card = new Card("Clubs", 12);

        assertEquals("Clubs", card.getSuite());
        assertEquals(12, card.getValue());
        assertEquals("Queen of Clubs.png", card.getCardImageView());
    }
}
