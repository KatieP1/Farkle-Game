package edu.gonzaga.Farkle;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

// this class tests if the user's name is changed and number of points to end the game are changed

public class GeneralTest {

    // tests if a user's name is changed
    @Test
    public void testSetName(){
        Player player = new Player();

        // the "0" as an argument serves no use in this case, as the method is originally meant to be used for objects in a vector (with indexes)
        player.setPlayerName("Katie", 0); 

        // tests the player's name was actually changed in the case where the user inputted a String
        assertEquals("Katie", player.getPlayerName());

        player.setPlayerName("", 4);
        
        // tests there is a unique preset name in the case where the user doesn't input a String
        assertEquals("Colonel Mustard", player.getPlayerName());

    }

    // tests the number of points required to win the game is changed when prompted by the user
    @Test
    public void testEndPointsChanged(){
        Player player = new Player();

        // sets the required score to 500
        player.getMeld().setEndPoint(500);

        // makes sure the player rolls a hand that gets a score > 500 (a run of dice)
        for(int i = 0; i < 6; i++){
            player.getHand().getRandomDice()[i] = i + 1;
        }

        player.getMeld().calculateScore(player.getHand().getRandomDice());

        // needs to resetCurrentMeld() so the score is added (similar to how a score is added only when the player ends their turn)
        player.getMeld().resetCurrentMeld();

        // tests the player has met the end points
        assertEquals(true, player.getMeld().endPointsMet());
    }

}