package charlie.sim;


import charlie.card.Shoe01;
import charlie.card.Card;


/**
 * Class to run the Monte Carlo Simulation for Exactly13
 * @author Matthew Ong, Pavani Ankitha Parasuramuni
 */
public class Exactly13 {


    /**
     * Main method for running Monte Carlo Simulations for Royal Match
     * @param args Command line arguments
     */
    public static void main(String[] args) {


        int numGames = 100000;
        int exactly13Count = 0;


        // Initialize a 1-deck shoe
        Shoe01 shoe = new Shoe01();


        for (int game = 0; game < numGames; game++) {


            // Initializing a fresh, shuffled shoe
            shoe.init();


            // Draw cards (one for YOU, one for DEALER, one for YOU)
            Card yourFirstCard = shoe.next();
            Card dealerCard = shoe.next();
            Card yourSecondCard = shoe.next();


            // Check if the two cards add up to exactly 13
            if (isExactly13(yourFirstCard, yourSecondCard)) {
                exactly13Count++;
            }
        }


        // Calculate P, the probability of obtaining Exactly13, and its odds.
        double probability = (double) exactly13Count / numGames;
        double odds = (1 - probability) / probability;


        // Output the results
        System.out.printf("Exactly 13 prob = %8.5f odds = %3.0f:1", probability, odds);


    }


    /**
     * Helper function to check if Exactly13 has been obtained
     * @param card1 First card dealt to the player
     * @param card2 Second card dealt to the player
     * @return true if Exactly13 obtained, false if not
     */
    private static boolean isExactly13(Card card1, Card card2) {


        int value1 = getCardValue(card1);
        int value2 = getCardValue(card2);


        // Check if the sum of their values is 13
        return value1 + value2 == 13;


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
