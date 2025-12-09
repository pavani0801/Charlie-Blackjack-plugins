package charlie.client;
import charlie.card.Card;
import charlie.card.Hand;
import charlie.util.Play;

/**
 * This class subclasses BasicStrategy and defines the rules that
 * all Charlie bots must follow during play. As bots cannot split,
 * BotBasicStrategy explicitly handles split plays by
 * consulting similar sections 1 and 2 of the rules table
 */
public class BotBasicStrategy extends BasicStrategy {

    /**
     * Gets the advised play for the bot from the parent BasicStrategy
     * Checks for and converts all SPLIT plays
     * @param myHand Hand player hand
     * @param upCard Dealer up-card
     * @return the bot's play
     */
    @Override
    public Play getPlay(Hand myHand, Card upCard) {
        // Get the initial suggested play from parent BasicStrategy
        Play play = super.getPlay(myHand, upCard);

        if (play != Play.SPLIT) {
            return play;
        }

        // If the suggested play is SPLIT, divert control to sections 1 and 2
        if (myHand.getValue() >= 12) {
            return doSection1(myHand, upCard);
        } else if (myHand.getValue() > 4) {
            return doSection2(myHand, upCard);
        } else {
            return Play.HIT;
        }
    }
}