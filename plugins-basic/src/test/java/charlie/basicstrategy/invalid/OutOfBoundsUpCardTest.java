package charlie.basicstrategy.invalid;

import charlie.client.Advisor;
import charlie.card.Card;
import charlie.card.Hand;
import charlie.card.Hid;
import charlie.dealer.Seat;
import charlie.plugin.IAdvisor;
import charlie.util.Play;
import org.junit.Test;
import static org.junit.Assert.*;

/**
 * Tests a dealer up card with a higher rank than 11
 * @author Matthew Ong,Pavani
 */
public class OutOfBoundsUpCardTest {
    @Test
    public void test() {
        // Generate an initially empty hand
        Hand myHand = new Hand(new Hid(Seat.YOU));

        // Put two cards in hand: 2+10
        Card card1 = new Card(2, Card.Suit.CLUBS);
        Card card2 = new Card(10, Card.Suit.DIAMONDS);

        myHand.hit(card1);
        myHand.hit(card2);

        Card upCard = new Card(14, Card.Suit.HEARTS);

        // Construct advisor and test it.
        IAdvisor advisor = new Advisor();

        Play advice = advisor.advise(myHand, upCard);
        // Validate the advice.
        assertEquals(advice, Play.NONE);
    }
}