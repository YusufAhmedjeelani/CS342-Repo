import com.example.demm.Card;
import java.util.ArrayList;

public class BaccaratGameLogic {

    public String whoWon(ArrayList<Card> hand1, ArrayList<Card> hand2) {
        int sum1 = handTotal(hand1);
        int sum2 = handTotal(hand2);

        if (sum1 > sum2) {
            return "Player";
        }
        if (sum2 > sum1) {
            return "Banker";
        }
        return "Draw";
    }

    public int handTotal(ArrayList<Card> hand) {
        int total = 0;
        for (Card card : hand) {
            int cardValue = card.getValue();
            if (cardValue == 14) {
                total += 1;
            } else if (cardValue < 10) {
                total += cardValue;
            }
        }
        return total % 10;
    }

    public boolean evaluateBankerDraw(ArrayList<Card> hand, Card playerCard) {
        int sum = handTotal(hand);
        if (sum >= 7) {
            return false;
        }

        if (playerCard == null) {
            return sum <= 5;
        }

        int playerCardValue = playerCard.getValue();
        switch (sum) {
            case 3:
                return playerCardValue != 8;
            case 4:
                return playerCardValue > 1 && playerCardValue < 8;
            case 5:
                return playerCardValue > 4 && playerCardValue < 8;
            case 6:
                return playerCardValue == 6 || playerCardValue == 7;
            default:
                return sum <= 2;
        }
    }

    public boolean evaluatePlayerDraw(ArrayList<Card> hand) {
        return handTotal(hand) <= 5;
    }
}
