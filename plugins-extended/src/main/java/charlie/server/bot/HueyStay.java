package charlie.server.bot;

import charlie.card.Card;
import charlie.card.Hand;
import charlie.card.Hid;
import charlie.dealer.Dealer;
import charlie.dealer.Seat;
import charlie.plugin.IBot;
import java.util.Random;
import java.util.List;

/**
 * Creates a Huey bot to play alongside the player in Charlie.
 * Only uses the stay method to perform STAY plays.
 */
public class HueyStay implements IBot, Runnable {
    protected final int MAX_THINKING = 5;
    protected Seat mine;
    protected Hand myHand;
    protected Dealer dealer;
    protected Random ran = new Random();

    /**
     * Gets the bot's hand.
     * @return Hand
     */
    @Override
    public Hand getHand() {
        return myHand;
    }

    /**
     * Sets the dealer for the Bot.
     * @param dealer Dealer
     */
    @Override
    public void setDealer(Dealer dealer) {
        this.dealer = dealer;
    }

    /**
     * Sits the bot in a seat.
     * @param seat Seat
     */
    @Override
    public void sit(Seat seat) {
        this.mine = seat;
        Hid hid = new Hid(seat);
        hid.setAmt(5.0);
        this.myHand = new Hand(hid);
    }

    @Override
    public void startGame(List<Hid> list, int i) {
        // No implementation
    }

    @Override
    public void endGame(int i) {
        // No implementation
    }

    @Override
    public void deal(Hid hid, Card card, int[] ints) {
        // No implementation
    }

    @Override
    public void insure() {
        // No implementation
    }

    @Override
    public void bust(Hid hid) {
        // No implementation
    }

    @Override
    public void win(Hid hid) {
        // No implementation
    }

    @Override
    public void blackjack(Hid hid) {
        // No implementation
    }

    @Override
    public void charlie(Hid hid) {
        // No implementation
    }

    @Override
    public void lose(Hid hid) {
        // No implementation
    }

    @Override
    public void push(Hid hid) {
        // No implementation
    }

    @Override
    public void shuffling() {
        // No implementation
    }

    /**
     * Tells the bot to begin its play.
     * @param hid Hand id
     */
    @Override
    public void play(Hid hid) {
        // Only play when it is the bot's turn
        if (hid.getSeat() != mine) {
            return;
        }
        new Thread(this).start();
    }

    @Override
    public void split(Hid hid, Hid hid1) {
        // No implementation
    }

    /**
     * Run method for worker thread.
     * Invoked by Thread.start().
     */
    @Override
    public void run() {
        // Have the bot wait a random amount of time before submitting a play
        int thinking = ran.nextInt(MAX_THINKING * 1000);
        try {
            Thread.sleep(thinking);
        } catch (InterruptedException e) {
            throw new RuntimeException(e);
        }
        dealer.stay(this, myHand.getHid());
    }
}
