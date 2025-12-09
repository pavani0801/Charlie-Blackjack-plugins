package charlie.sim;
import charlie.card.Shoe01;
import charlie.card.Card;


/**
 * Class to run the Monte Carlo Simulation for the Royal Match
 * @author Pavani  Parasuramuni,Mathew
 */
public class RoyalMatch {


    /**
     * Main method for running Monte Carlo Simulations for Royal Match
     * @param args Command line arguments
     */
    public static void main(String[] args) {


        int numGames = 100000;
        int royalMatchCount = 0;


        // Initialize a 1-deck shoe
        Shoe01 shoe = new Shoe01();


        for (int game = 0; game < numGames; game++) {


            // Initializing a fresh, shuffled shoe
            shoe.init();


            // Draw cards (one for YOU, one for DEALER, one for YOU)
            Card yourFirstCard = shoe.next();
            Card dealerCard = shoe.next();
            Card yourSecondCard = shoe.next();


            // Check if YOU have a Royal Match (King and Queen of the same suit)
            if (isRoyalMatch(yourFirstCard, yourSecondCard)) {
                royalMatchCount++;


            }
        }


        // Calculate P, the probability of obtaining the Royal Match, and its odds.
        double probability = (double) royalMatchCount / numGames;
        double odds = (1 - probability) / probability;


        // Output the results
        System.out.printf("Royal Match prob = %8.5f odds = %3.0f:1", probability, odds);


    }


    /**
     * Helper function to check if a Royal Match has been obtained
     * @param card1 First card dealt to the player
     * @param card2 Second card dealt to the player
     * @return true if Royal Match obtained, false if not
     */
    private static boolean isRoyalMatch(Card card1, Card card2) {


        // A Royal Match is defined as having a King and Queen of the same suit
        return (card1.getRank() == Card.KING && card2.getRank() == Card.QUEEN ||
                card1.getRank() == Card.QUEEN && card2.getRank() == Card.KING) &&
                card1.getSuit() == card2.getSuit();


    }
}
