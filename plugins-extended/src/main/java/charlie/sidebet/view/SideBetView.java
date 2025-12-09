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

package charlie.sidebet.view;



import charlie.card.Hid;
import charlie.plugin.ISideBetView;
import charlie.view.AMoneyManager;


import charlie.audio.SoundFactory;
import charlie.audio.Effect;
import charlie.view.sprite.Chip;
import charlie.view.sprite.ChipButton;


import java.awt.*;
import java.awt.Graphics2D;
import java.util.ArrayList;
import java.util.List;
import java.util.Random;


import org.apache.log4j.Logger;


/**
 * This class implements the side bet view
 * @author Matthew Ong, Pavani Ankitha Parasuramuni
 */
public class SideBetView implements ISideBetView {
    private final Logger LOG = Logger.getLogger(SideBetView.class);


    public final static int X = 400;
    public final static int Y = 200;
    public final static int DIAMETER = 50;


    protected Font font = new Font("Arial", Font.BOLD, 18);
    protected BasicStroke stroke = new BasicStroke(3);


    // See http://docs.oracle.com/javase/tutorial/2d/geometry/strokeandfill.html
    protected float dash1[] = {10.0f};
    protected BasicStroke dashed
            = new BasicStroke(3.0f,
            BasicStroke.CAP_BUTT,
            BasicStroke.JOIN_MITER,
            10.0f, dash1, 0.0f);


    protected List<ChipButton> buttons;
    protected int amt = 0;
    protected AMoneyManager moneyManager;


    protected List<Chip> chips = new ArrayList<>();
    protected Random rand = new Random();


    protected boolean isSideBetWin = false;
    protected boolean isSideBetPlaced = false;


    public SideBetView() {
        LOG.info("side bet view constructed");
    }


    /**
     * Sets the money manager.
     * @param moneyManager
     */
    @Override
    public void setMoneyManager(AMoneyManager moneyManager) {
        this.moneyManager = moneyManager;
        this.buttons = moneyManager.getButtons();
    }


    /**
     * Registers a click for the side bet.
     * This method gets invoked on right mouse click.
     * @param x X coordinate
     * @param y Y coordinate
     */
    @Override
    public void click(int x, int y) {
        int oldAmt = amt;


        int radius = DIAMETER / 2;


        // Test if any chip button has been pressed.
        for (ChipButton button : buttons) {
            if (button.isPressed(x, y)) {
                amt += button.getAmt();
                LOG.info("A. side bet amount " + button.getAmt() + " updated new amt = " + amt);


                // Base X and Y positions for the side bet chips
                int baseX = X + DIAMETER / 2 + 15;
                int baseY = Y + 5;


                // Calculate offset based on the number of chips
                int chipIndex = chips.size(); // Use the size of the chips list as the index for the next chip
                int placeX = baseX + (chipIndex * 15); // Offset each chip to the right
                int placeY = baseY + rand.nextInt(10) - 30; // Slight random Y position for natural look


                // Create and add a new Chip instance to the array list of chips
                Chip chip = new Chip(button.getImage(), placeX, placeY, button.getAmt());
                chips.add(chip);


                int width = button.getImage().getWidth(null);


                // Play the sound associated with the chip click
                SoundFactory.play(Effect.CHIPS_IN);
            }
        }
        // Check if click location (given by x and y) is within at-stake area
        if (Math.pow(x - X, 2) + Math.pow(y - Y, 2) <= Math.pow(radius, 2)) {
            if (oldAmt == amt) {
                amt = 0;
                chips.clear();
                LOG.info("B. side bet amount cleared");


                // Play the CHIPS_OUT sound effect
                SoundFactory.play(Effect.CHIPS_OUT);
            }
        }
    }


    /**
     * Informs view the game is over and it's time to update the bankroll for the hand.
     * @param hid Hand id
     */
    @Override
    public void ending(Hid hid) {
        double bet = hid.getSideAmt();


        // Set flag if there is a side bet placed
        isSideBetPlaced = !(bet == 0);


        // Determine if the side bet was won
        isSideBetWin = (bet > 0);


        LOG.info("side bet outcome = " + bet);


        // Update bankroll if a side bet was placed
        if (isSideBetPlaced) {
            moneyManager.increase(bet);
            LOG.info("new bankroll = " + moneyManager.getBankroll());
        }
    }


    /**
     * Informs view the game is starting.
     */
    @Override
    public void starting() {
        // Reset side bet flags
        isSideBetWin = false;
        isSideBetPlaced = false;
    }


    /**
     * Gets the side bet amount.
     * @return Bet amount
     */
    @Override
    public Integer getAmt() {
        return amt;
    }


    /**
     * Updates the view.
     */
    @Override
    public void update() {
    }


    /**
     * Renders the view.
     * @param g Graphics context
     */
    @Override
    public void render(Graphics2D g) {
        // Draw the at-stake place on the table
        g.setColor(Color.RED);
        g.setStroke(dashed);
        g.drawOval(X-DIAMETER/2, Y-DIAMETER/2, DIAMETER, DIAMETER);


        // Draw the at-stake amount
        g.setFont(font);
        g.setColor(Color.WHITE);
        g.drawString(""+amt, X-5, Y+5);


        // Set up font and color for the payout texts
        Font payoutFont = new Font("Arial", Font.BOLD, 14);  // Bold, 14pt font
        g.setFont(payoutFont);
        g.setColor(Color.YELLOW);  // Choose an appropriate color for visibility


        // Define the text for the payouts
        String super7Text = "SUPER 7 pays 3:1";
        String royalMatchText = "ROYAL MATCH pays 25:1";
        String exactly13Text = "EXACTLY 13 pays 1:1";


        // Define the positions to the right of the at-stake area
        int textX = X + DIAMETER / 2 + 20;  // Position text slightly to the right of the at-stake area
        int textY = Y - 75;  // Vertical alignment for the first line


        // Draw each payout string, adjusting the y-position for each one
        g.drawString(super7Text, textX, textY);
        g.drawString(royalMatchText, textX, textY + 20);  // 20 pixels below the previous line
        g.drawString(exactly13Text, textX, textY + 40);   // 40 pixels below the first line


        // Render chips at their initial random positions
        for (Chip chip : chips) {
            chip.render(g);
        }


        String winText = "WIN !";
        String loseText = "LOSE !";


        // Obtain the width and height of the text in the given font to properly size the background highlight
        FontMetrics fm = g.getFontMetrics(font);
        int winWidth = fm.charsWidth(winText.toCharArray(), 0, winText.length()) + 5;
        int loseWidth = fm.charsWidth(loseText.toCharArray(), 0, loseText.length()) + 5;
        int height = fm.getHeight();


        Color backgroundColor = null;
        String messageText = "";
        int messageWidth = 0;


        if (isSideBetPlaced) {
            // Determine the colors, widths, and text based on the side bet outcome
            backgroundColor = isSideBetWin ? new Color(116, 255, 4) : new Color(250, 58, 5);
            messageText = isSideBetWin ? winText : loseText;
            messageWidth = isSideBetWin ? winWidth : loseWidth;


            // Set background color and render the rectangle
            g.setColor(backgroundColor);
            g.fillRoundRect(X + 45, Y - 15, messageWidth, height, 5, 5);


            // Render the text
            g.setFont(font);
            g.setColor(isSideBetWin ? Color.BLACK : Color.WHITE);
            g.drawString(messageText, X + 45, Y - (20 - height));
        }


    }
}

