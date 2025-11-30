package edu.gonzaga.Farkle;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

// this class tests a straight, 3 pair, full house combo, and a farkle

class HandTest {
    // tests a straight
    @Test
    public void testGetStraight(){

        Player player = new Player();

        //set the dice to a straight
        for(int i = 0; i < 6; i ++){
            player.getHand().getRandomDice()[i] = i + 1;
        }

        // tests that the dice was actually changed
        for(int i = 0; i < 6; i++){
            assertEquals(i + 1, player.getHand().getRandomDice()[i]);
        }

        // tests if the score is calculated correctly
        assertEquals(1000, player.getMeld().calculateScore(player.getHand().getRandomDice()));

    }

    // tests a 3 pair
    @Test
    public void testGetThreePair(){

        Player player = new Player();

        int[] threePair = {2, 2, 3, 3, 4, 4};

        // sets all dice to 3 pairs (2, 2, 3, 3, 4, 4)
        for(int i = 0; i < 6; i++){
            player.getHand().getRandomDice()[i] = threePair[i];
        }
        // tests that the dice was actually changed
        for(int i = 0; i < 6; i++){
            assertEquals(threePair[i], player.getHand().getRandomDice()[i]);
        }

        // tests if the score is calculated correctly
        assertEquals(750, player.getMeld().calculateScore(player.getHand().getRandomDice()));
    }

    // tests a full house combo
    @Test
    public void testFullHouseCombo(){

        Player player = new Player();

        int[] fullHouseCombo = {2, 2, 3, 3, 3, 4};

        // sets the dice to have a triplet and a pair (of different value)
        for(int i = 0; i < 6; i++){
            player.getHand().getRandomDice()[i] = fullHouseCombo[i];
        }

        // tests that the dice was actually changed
        for(int i = 0; i < 6; i++){
            assertEquals(fullHouseCombo[i], player.getHand().getRandomDice()[i]);
        }

        // tests if the score is calculated correctly
        assertEquals(1500, player.getMeld().calculateScore(player.getHand().getRandomDice()));
        
    }

    // tests a farkle
    @Test
    public void testGetFarkle(){
        Player player = new Player();

        int[] farkleArray = {2, 2, 3, 3, 4, 6};

        // sets all dice to a hand that is a farkle
        for(int i = 0; i < 6; i++){
            player.getHand().getRandomDice()[i] = farkleArray[i];
        }

        // tests that the dice was actually changed
        for(int i = 0; i < 6; i++){
            assertEquals(farkleArray[i], player.getHand().getRandomDice()[i]);
        }

        // tests if the score is calculated correctly
        assertEquals(0, player.getMeld().calculateScore(player.getHand().getRandomDice()));

        // tests if there is a farkle
        assertEquals(true, player.getMeld().hasFarkled(player.getMeld().getDiceNumberCount(player.getHand().getRandomDice())));
    }
}

