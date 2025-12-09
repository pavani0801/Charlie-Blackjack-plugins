package charlie.client;

import charlie.card.Card;
import charlie.message.Message;
import charlie.message.view.to.Deal;
import charlie.message.view.to.GameOver;
import charlie.message.view.to.GameStart;
import charlie.message.view.to.Shuffle;
import charlie.plugin.ITrap;
import org.apache.log4j.Logger;

/**
 * Monitors client-server messaging to do Card Counting.
 * @author pavani
 */
public class CountingTrap implements ITrap {

    protected double shoeSize;
    protected double runningCount;
    protected double trueCount;
    protected double betAmount;
    protected boolean shufflePending = false;

    Logger LOG = null;

    /**
     * Traps outbound client messages.
     * @param message client outbound message
     */
    @Override
    public void onSend(Message message) {

    }

    /**
     * Traps inbound messages and performs card counting.
     * @param message server's inbound message
     */
    @Override
    public void onReceive(Message message) {

        LOG = Logger.getLogger(CountingTrap.class);

        // Find what class the incoming message is an instance of- GameStart, GameOver, Deal, or Shuffle
        if (message instanceof GameStart) {

            GameStart gameStartMessage = (GameStart) message;

            shoeSize = gameStartMessage.shoeSize();

            // Reset running count on shuffle flag, set if there is inbound shuffle message.
            if (shufflePending) {
                runningCount = 0;
                shufflePending = false;
            }

        } else if (message instanceof Deal) {

            Deal dealMessage = (Deal) message;
            Card card = dealMessage.getCard();

            int value;
            if (card == null) {
                return;
            } else {
                value = card.value();
            }

            // Implementing the rules of the Hi-Lo Card Counting system.
            if (value >= 2 && value <= 6) {
                runningCount++;
            } else if (card.isAce() || card.isFace() || card.value()==10) {
                runningCount--;
                shoeSize--;
            }

            double decksRemaining = shoeSize / 52.0;
            trueCount = runningCount / decksRemaining;
            betAmount = Math.max(1, trueCount + 1);

            LOG.info(String.format("Shoe: %.1f, Running Count: %.0f, True Count: %.1f, Bet: %.0f",
                    shoeSize, runningCount, trueCount, betAmount));

        } else if (message instanceof Shuffle) {

            shufflePending = true;

        }
    }
}