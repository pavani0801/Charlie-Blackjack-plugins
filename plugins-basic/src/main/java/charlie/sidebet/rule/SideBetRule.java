/*
 Copyright (c) 2014 Ron Coleman

 Permission is hereby granted, free of charge, to any person obtaining
 a copy of this software and associated documentation files (the
 "Software"), to deal in the Software without restriction, including
 without limitation the rights to use, copy, modify, merge, publish,
 distribute, sublicense, and/or sell copies of the Software, and to
 permit persons to whom the Software is furnished to do so, subject to
 the following conditions:

 The above copyright notice and this permission notice shall be
 included in all copies or substantial portions of the Software.

 THE SOFTWARE IS PROVIDED "AS IS", WITHOUT WARRANTY OF ANY KIND,
 EXPRESS OR IMPLIED, INCLUDING BUT NOT LIMITED TO THE WARRANTIES OF
 MERCHANTABILITY, FITNESS FOR A PARTICULAR PURPOSE AND
 NONINFRINGEMENT. IN NO EVENT SHALL THE AUTHORS OR COPYRIGHT HOLDERS BE
 LIABLE FOR ANY CLAIM, DAMAGES OR OTHER LIABILITY, WHETHER IN AN ACTION
 OF CONTRACT, TORT OR OTHERWISE, ARISING FROM, OUT OF OR IN CONNECTION
 WITH THE SOFTWARE OR THE USE OR OTHER DEALINGS IN THE SOFTWARE.
 */

package charlie.sidebet.rule;
import charlie.card.Card;
import charlie.card.Hand;
import charlie.plugin.ISideBetRule;
import org.apache.log4j.Logger;


/**
 * This class implements side bet rules for the
 * Super 7, Exactly 13, and Royal Match side bets
 * @author Matthew Ong, Pavani Ankitha Parasuramuni
 */
public class SideBetRule implements ISideBetRule {
    private final Logger LOG = Logger.getLogger(SideBetRule.class);


    private final Double PAYOFF_SUPER7 = 3.0;


    private final Double PAYOFF_ROYAL_MATCH = 25.0;


    private final Double PAYOFF_EXACTLY_13 = 1.0;


    /**
     * Apply rule to the hand and return the payout if the rule matches
     * and the negative bet if the rule does not match.
     * @param hand Hand to analyze.
     * @return Payout amount: <0 lose, >0 win, =0 no bet
     */
    @Override
    public double apply(Hand hand) {
        Double bet = hand.getHid().getSideAmt();
        LOG.info("side bet amount = "+bet);


        if(bet == 0)
            return 0.0;


        LOG.info("side bet rule applying hand = "+hand);


        // All side bet checks
        if(isSuper7(hand)) {
            LOG.info("side bet SUPER 7 matches");
            return bet * PAYOFF_SUPER7;
        }


        if (isSuitedRoyalMatch(hand)) {
            LOG.info("side bet SUITED ROYAL MATCH matches");
            return bet * PAYOFF_ROYAL_MATCH;
        }


        if (isExactly13(hand)) {
            LOG.info("side bet EXACTLY 13 matches");
            return bet * PAYOFF_EXACTLY_13;
        }


        LOG.info("side bet rule no match");


        return -bet;
    }


    /**
     * Checks if the hand matches the Super 7 condition (first card is 7)
     * @param hand Hand to check
     * @return True if the first card is a 7, false otherwise
     */
    private boolean isSuper7(Hand hand) {
        Card card = hand.getCard(0);
        return card.getRank() == 7;
    }


    /**
     * Checks if the hand matches the Suited Royal Match rule
     * (first two cards are a King and Queen of the same suit)
     * @param hand Hand to check
     * @return True if the first two cards form a Suited Royal Match, false otherwise
     */
    private boolean isSuitedRoyalMatch(Hand hand) {
        // Ensure the hand has at least two cards in the hand
        if (hand.size() < 2)
            return false;


        Card firstCard = hand.getCard(0);
        Card secondCard = hand.getCard(1);


        // A Royal Match is defined as having a King and Queen of the same suit
        return ((firstCard.getRank() == Card.KING && secondCard.getRank() == Card.QUEEN) ||
                (firstCard.getRank() == Card.QUEEN && secondCard.getRank() == Card.KING)) &&
                firstCard.getSuit() == secondCard.getSuit();
    }


    /**
     * Checks if the sum of the first two cards equals exactly 13.
     * @param hand Hand to check
     * @return True if the sum of the first two cards is exactly 13, false otherwise
     */
    private boolean isExactly13(Hand hand) {
        // Ensure the hand has at least two cards in the hand
        if (hand.size() < 2)
            return false;


        Card firstCard = hand.getCard(0);
        Card secondCard = hand.getCard(1);


        // Calculate the sum of the values (Ace is 1)
        int sum = getCardValue(firstCard) + getCardValue(secondCard);


        return sum == 13;
    }


    /**
     * Helper function to get the value of each card
     * @param card The card whose value we want
     * @return the card's value
     */
    private static int getCardValue(Card card) {
        // Aces count as 1, face cards as 10, and others given by rank
        if (card.isAce()) {
            return 1;
        } else if (card.isFace()) {
            return 10;
        } else {
            return card.getRank();
        }
    }
}



