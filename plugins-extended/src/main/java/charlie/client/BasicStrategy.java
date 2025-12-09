package charlie.client;

import charlie.card.Card;
import charlie.card.Hand;
import charlie.util.Play;
import org.apache.log4j.Logger;

/**
 * This class defines the rules of the Blackjack Basic Strategy
 * @author Matthew Ong, Pavani Ankitha Parasuramuni
 */
public class BasicStrategy {
    // These help make table formatting compact to look like the pocket card.
    public final static Play P = Play.SPLIT;
    public final static Play H = Play.HIT;
    public final static Play S = Play.STAY;
    public final static Play D = Play.DOUBLE_DOWN;

    // Clear indexing for the rule arrays
    public final static int ACE_COLUMN_INDEX = 9; // Ace in table corresponds to index 9
    public final static int FACE_COLUMN_INDEX = 10 - 2;

    Logger LOG = null;

    /** Rules for section 1; see Instructional Services (2000) pocket card */
    Play[][] section1Rules = {
            /*         2  3  4  5  6  7  8  9  T  A  */
            /* 21 */ { S, S, S, S, S, S, S, S, S, S },
            /* 20 */ { S, S, S, S, S, S, S, S, S, S },
            /* 19 */ { S, S, S, S, S, S, S, S, S, S },
            /* 18 */ { S, S, S, S, S, S, S, S, S, S },
            /* 17 */ { S, S, S, S, S, S, S, S, S, S },
            /* 16 */ { S, S, S, S, S, H, H, H, H, H },
            /* 15 */ { S, S, S, S, S, H, H, H, H, H },
            /* 14 */ { S, S, S, S, S, H, H, H, H, H },
            /* 13 */ { S, S, S, S, S, H, H, H, H, H },
            /* 12 */ { H, H, S, S, S, H, H, H, H, H }
    };

    /** Rules for section 2; see Instructional Services (2000) pocket card */
    Play[][] section2Rules = {
            /*         2  3  4  5  6  7  8  9  T  A  */
            /* 11 */ { D, D, D, D, D, D, D, D, D, H },
            /* 10 */ { D, D, D, D, D, D, D, D, H, H },
            /*  9 */ { H, D, D, D, D, H, H, H, H, H },
            /*  8 */ { H, H, H, H, H, H, H, H, H, H },
            /*  7 */ { H, H, H, H, H, H, H, H, H, H },
            /*  6 */ { H, H, H, H, H, H, H, H, H, H },
            /*  5 */ { H, H, H, H, H, H, H, H, H, H }
    };

    /** Rules for section 3; see Instructional Services (2000) pocket card */
    Play[][] section3Rules = {
            /*          2  3  4  5  6  7  8  9  T  A  */
            /* A10 */ { S, S, S, S, S, S, S, S, S, S },
            /*  A9 */ { S, S, S, S, S, S, S, S, S, S },
            /*  A8 */ { S, S, S, S, S, S, S, S, S, S },
            /*  A7 */ { S, D, D, D, D, S, S, H, H, H },
            /*  A6 */ { H, D, D, D, D, H, H, H, H, H },
            /*  A5 */ { H, H, D, D, D, H, H, H, H, H },
            /*  A4 */ { H, H, D, D, D, H, H, H, H, H },
            /*  A3 */ { H, H, H, D, D, H, H, H, H, H },
            /*  A2 */ { H, H, H, D, D, H, H, H, H, H }
    };

    /** Rules for section 4; see Instructional Services (2000) pocket card */
    Play[][] section4Rules = {
            /*            2  3  4  5  6  7  8  9  T  A  */
            /*   A,A */ { P, P, P, P, P, P, P, P, P, P },
            /* 10,10 */ { S, S, S, S, S, S, S, S, S, S },
            /*   9,9 */ { P, P, P, P, P, S, P, P, S, S },
            /*   8,8 */ { P, P, P, P, P, P, P, P, P, P },
            /*   7,7 */ { P, P, P, P, P, P, H, H, H, H },
            /*   6,6 */ { P, P, P, P, P, H, H, H, H, H },
            /*   5,5 */ { D, D, D, D, D, D, D, D, H, H },
            /*   4,4 */ { H, H, H, P, P, H, H, H, H, H },
            /*   3,3 */ { P, P, P, P, P, P, H, H, H, H },
            /*   2,2 */ { P, P, P, P, P, P, H, H, H, H },
    };

    /**
     * Validation check before passing the hand and the up card to getPlay()
     * @param hand the player's hand
     * @param upCard the dealer's up card
     * @return true if valid, false otherwise
     */
    protected boolean isValid(Hand hand, Card upCard) {
        return isValid(hand) && isValid(upCard);
    }

    /**
     * Overloaded method checking only the player hand
     * @param hand the player's hand
     * @return true if hand is valid, false otherwise
     */
    protected boolean isValid(Hand hand) {
        LOG = Logger.getLogger(BasicStrategy.class);

        if (hand == null) {
            LOG.info("Received null hand");
            return false;
        }

        if (hand.size() < 2) {
            LOG.info("Received hand size less than 2 cards");
            return false;
        }

        if (hand.getValue() < 1 || hand.getValue() > 21) {
            LOG.info("Received out of bounds hand value");
            return false;
        }

        if (hand.isBlackjack()) {
            LOG.info("Received won hand (Blackjack)");
            return false;
        }

        if (hand.isCharlie() || hand.size() == 5) {
            LOG.info("Received won hand (Charlie)");
            return false;
        }

        return true;
    }

    /**
     * Overloaded method checking only the dealer up card
     * @param upCard the dealer's up card
     * @return true if the up card is valid, false otherwise
     */
    protected boolean isValid(Card upCard) {
        LOG = Logger.getLogger(BasicStrategy.class);

        if (upCard == null) {
            LOG.info("Received null dealer up card");
            return false;
        }

        if (upCard.getRank() < 1 || upCard.getRank() > 13) {
            LOG.info(("Invalid up card rank"));
            return false;
        }

        return true;
    }

    /**
     * Gets the play for player's hand vs. dealer up-card.
     * @param hand Hand player hand
     * @param upCard Dealer up-card
     * @return Play based on basic strategy
     */
    public Play getPlay(Hand hand, Card upCard) {
        if (!isValid(hand, upCard)) {
            return Play.NONE;
        }

        Card card1 = hand.getCard(0);
        Card card2 = hand.getCard(1);

        if(hand.isPair()) {
            return doSection4(hand,upCard);
        }
        else if(hand.size() == 2 && (card1.getRank() == Card.ACE || card2.getRank() == Card.ACE)) {
            return doSection3(hand,upCard);
        }
        else if(hand.getValue() >=5 && hand.getValue() < 12) {
            return doSection2(hand,upCard);
        }
        else if(hand.getValue() >= 12)
            return doSection1(hand,upCard);

        return Play.NONE;
    }

    /**
     * Does section 1 processing of the basic strategy, 12-21 (player) vs. 2-A (dealer)
     * @param hand Player's hand
     * @param upCard Dealer's up-card
     */
    protected Play doSection1(Hand hand, Card upCard) {
        int value = hand.getValue();

        // Section 1 only supports hands between 12 and 21
        if (value < 12 || value > 21) {
            return Play.NONE;
        }

        ////// Get the row in the table.

        // Subtract 21 since the player's hand starts at 21, and we're working
        // our way down through section 1 from index 0.
        int rowIndex = 21 - value;

        if (rowIndex >= section1Rules.length) {
            return Play.NONE;
        }

        Play[] row = section1Rules[rowIndex];

        ////// Get the column in the table

        // Subtract 2 since the dealer's up-card starts at 2
        int colIndex = upCard.getRank() - 2;

        if (upCard.isFace()) {
            colIndex = FACE_COLUMN_INDEX;
        }
        else if(upCard.isAce()) {
            colIndex = ACE_COLUMN_INDEX;
        }

        // At this row, col we have the correct play defined.
        Play play = row[colIndex];

        return play;
    }

    /**
     * Does section 2 processing of the basic strategy, 5-11 (player) vs. 2-A (dealer)
     * @param hand Player's hand
     * @param upCard Dealer's up-card
     */
    protected Play doSection2(Hand hand, Card upCard) {
        int value = hand.getValue();

        // Section 2 only supports hands between 5 and 11
        if (value < 5 || value > 11) {
            return Play.NONE;
        }

        ////// Get the row in the table.

        // Subtract 11 since the player's hand starts at 11, and we're working
        // our way down through section 2 from index 0.
        int rowIndex = 11 - value;

        if (rowIndex >= section2Rules.length) {
            return Play.NONE;
        }

        Play[] row = section2Rules[rowIndex];

        ////// Get the column in the table

        // Subtract 2 since the dealer's up-card starts at 2
        int colIndex = upCard.getRank() - 2;

        if (upCard.isFace()) {
            colIndex = FACE_COLUMN_INDEX;
        }
        else if(upCard.isAce()) {
            colIndex = ACE_COLUMN_INDEX;
        }

        // At this row, col we have the correct play defined.
        Play play = row[colIndex];

        // Double down only allowed when hand has two cards
        if (play == Play.DOUBLE_DOWN && hand.size() > 2) {
            return Play.HIT;
        }

        return play;
    }

    /**
     * Does section 3 processing of the basic strategy. Only deals with hands that
     * are soft totals, containing between 13 (Ace+2) and 21 (Ace+10)
     * @param hand Player's hand
     * @param upCard Dealer's up-card
     */
    protected Play doSection3(Hand hand, Card upCard) {
        // Section 3 only supports hands between 13 (A,2) and 21 (A,10)
        if (hand.getValue() < 13 || hand.getValue() > 21) {
            return Play.NONE;
        }

        // Assign value to the rank of the card that is NOT the ACE
        int value;
        if (hand.getCard(0).getRank() == Card.ACE) {
            value = hand.getCard(1).value();
        } else {
            value = hand.getCard(0).value();
        }

        ////// Get the row in the table.

        // Calculate the row index based on the player's non-ACE card value.
        // In the above section4Rules table, A-10 begins at index 0, descends to A-2 at index 8
        int rowIndex = 10 - value;

        if (rowIndex >= section3Rules.length) {
            return Play.NONE;
        }

        Play[] row = section3Rules[rowIndex];

        ////// Get the column in the table

        // Subtract 2 since the dealer's up-card starts at 2
        int colIndex = upCard.getRank() - 2;

        if (upCard.isFace()) {
            colIndex = FACE_COLUMN_INDEX;
        }
        else if(upCard.isAce()) {
            colIndex = ACE_COLUMN_INDEX;
        }

        // At this row, col we have the correct play defined.
        Play play = row[colIndex];

        return play;
    }

    /**
     * Does section 4 processing of the basic strategy.
     * Processes hands with pairs (e.g. A,A; 8,8)
     * @param hand Player's hand
     * @param upCard Dealer's up-card
     */
    protected Play doSection4(Hand hand, Card upCard) {
        if (!hand.isPair()) {
            return Play.NONE;
        }

        // Get the card rank of the first card in the pair
        Card pairCard = hand.getCard(0);

        ////// Get the row in the table

        // Table is ordered with pairs Ace to 2, aces beginning at row index 0
        // Face Cards = value 10 are at row index 1
        int rowIndex;
        if (pairCard.getRank() == Card.ACE) {
            rowIndex = 0;
        }
        else if (pairCard.isFace()) {
            rowIndex = 1;
        }
        else {
            rowIndex = 11 - pairCard.value();
        }

        if (rowIndex >= section4Rules.length) {
            return Play.NONE;
        }

        Play[] row = section4Rules[rowIndex];

        ////// Get the column in the table

        // Subtract 2 since the dealer's up-card starts at 2
        int colIndex = upCard.getRank() - 2;

        if (upCard.isFace()) {
            colIndex = FACE_COLUMN_INDEX;
        }
        else if(upCard.isAce()) {
            colIndex = ACE_COLUMN_INDEX;
        }

        // At this row, col we have the correct play defined.
        Play play = row[colIndex];

        return play;
    }
}