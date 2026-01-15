
import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import java.util.ArrayList;
import com.example.demm.Card;

public class BaccaratGameLogicTest {

    private BaccaratGameLogic gameLogic;
    private ArrayList<Card> playerHand;
    private ArrayList<Card> bankerHand;

    @BeforeEach
    public void setUp() {
        gameLogic = new BaccaratGameLogic();
        playerHand = new ArrayList<>();
        bankerHand = new ArrayList<>();
    }

    @Test
    public void testWhoWonDraw() {
        playerHand.add(new Card("Diamonds", 5));
        bankerHand.add(new Card("Hearts", 5));

        String result = gameLogic.whoWon(playerHand, bankerHand);

        assertEquals("Draw", result);
    }

    @Test
    public void testWhoWonPlayerWins() {
        playerHand.add(new Card("Spades", 6));
        bankerHand.add(new Card("Clubs", 4));

        String result = gameLogic.whoWon(playerHand, bankerHand);

        assertEquals("Player", result);
    }

    @Test
    public void testWhoWonBankerWins() {
        playerHand.add(new Card("Diamonds", 3));
        bankerHand.add(new Card("Hearts", 7));

        String result = gameLogic.whoWon(playerHand, bankerHand);

        assertEquals("Banker", result);
    }

}
