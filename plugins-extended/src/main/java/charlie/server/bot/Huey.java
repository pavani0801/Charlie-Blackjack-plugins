package charlie.server.bot;

import charlie.card.Card;
import charlie.card.Hand;
import charlie.card.Hid;
import charlie.client.BotBasicStrategy;
import charlie.dealer.Dealer;
import charlie.dealer.Seat;
import charlie.plugin.IBot;
import charlie.util.Play;
import java.util.Random;
import java.util.List;

/**
 * Creates the Huey bot to play alongside
 * RealPlayer in Charlie
 */
public class Huey extends HueyStay {
    Card upCard = null;
    boolean isMyTurn = false;

    BotBasicStrategy botBs = new BotBasicStrategy();

    /**
     * {@inheritDoc}
     */
    @Override
    public void deal(Hid hid, Card card, int[] ints) {
        // All incoming cards visible, but card going to dealer is the up-card
        if (hid.getSeat() == Seat.DEALER) {
            this.upCard = card;
        }

        // If the bot hits, and it is still the bot's turn
        if (hid.getSeat() == mine && isMyTurn) {
            play(hid);
        }
    }

    /**
     * {@inheritDoc}
     */
    @Override
    public void play(Hid hid) {
        if (hid.getSeat() != mine) {
            isMyTurn = false;
            return;
        }
        isMyTurn = true;

        new Thread(this).start();
    }

    /**
     * {@inheritDoc}
     */
    @Override
    public void run() {
        // Wait a random amount of time before submitting a play
        int thinking = ran.nextInt(MAX_THINKING * 1000);
        try {
            Thread.sleep(thinking);
        } catch (InterruptedException e) {
            throw new RuntimeException(e);
        }

        // Get the play from BotBasicStrategy and have the worker thread make the play with dealer
        Play play = this.botBs.getPlay(this.myHand, this.upCard);

        switch (play) {
            case Play.HIT:
                dealer.hit(this, myHand.getHid());
                break;
            case Play.STAY:
                dealer.stay(this, myHand.getHid());
                break;
            case Play.DOUBLE_DOWN:
                dealer.doubleDown(this, myHand.getHid());
                break;
            case Play.SPLIT:
                // Bots cannot split, but keeping this code to know where system fails
                dealer.split(this, myHand.getHid());
                break;
        }
    }
}
