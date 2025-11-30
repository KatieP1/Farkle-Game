package edu.gonzaga.Farkle;

import java.util.Arrays;
import java.util.Vector;

public class Meld {
    private int[] meld = {0,0,0,0,0,0};
    private int[] currentMeld = {0,0,0,0,0,0};
    private int[] meldNumberCount = {0,0,0,0,0,0};
    private int score = 0;
    private int currentScore = 0;
    private boolean hasChangedMeld = false;
    private boolean hotHand = false;
    private Vector<Integer> totalMeld = new Vector <Integer> ();
    private int endPoint = 10000;
    private boolean isFarkle = true;

    public void resetScore(){
        score = 0;
    }

    public int getScore(){
        return score;
    }

    public void resetCurrentScore(){
        currentScore = 0;
    }

    public int getCurrentScore(){
        return currentScore;
    }

    public int[] getCurrentMeld(){
        return currentMeld;
    }

    public void resetCurrentMeld(){
        currentScore = currentScore + score;
        Arrays.fill(currentMeld, 0);
    }

    public boolean getHotHand(){
        return hotHand;
    }

    public void resetHotHand(){
        hotHand = false;
    }

    public int[] getDiceNumberCount(int[] inputtedArray){

        for(int i = 0; i < 6; i++){
            if(inputtedArray[i] != 0){
                meldNumberCount[inputtedArray[i] - 1]++;
            }
        }

        int[] tempArray = new int[6];

        for(int i = 0; i < 6; i ++){
            tempArray[i] = meldNumberCount[i];
        }

        Arrays.fill(meldNumberCount, 0);

        return tempArray;
    }

    public void addDiceToMeld(int[] dieArray, int index){
        meld[index] = dieArray[index];
        currentMeld[index] = dieArray[index];
        dieArray[index] = 0;

        totalMeld.add(meld[index]);
    }

    public void removeDiceFromMeld(int[] dieArray, int index){
        dieArray[index] = meld[index];
        dieArray[index] = currentMeld[index];
        meld[index] = 0;
        currentMeld[index] = 0;

        totalMeld.remove(totalMeld.lastElement());
    }

    public boolean hasFarkled(int[] inputtedArray){
        isFarkle = true;
        boolean isEmpty = true;
        
        for(int i = 0; i < 6; i++){
            if(inputtedArray[i] != 0){isEmpty = false;}
        }

        if(isEmpty){isFarkle = false;}

        if(inputtedArray[0] != 0 || inputtedArray[4] != 0){
            isFarkle = false;
        }

        int pairCount = 0;
        for(int i = 0; i < 6; i++){
            if(inputtedArray[i] == 2){
                pairCount++;
            }
        }
        if(pairCount == 3){
            isFarkle = false;
        }

        int[] runOfDice = {1, 1, 1, 1, 1, 1};
        if(Arrays.equals(inputtedArray, runOfDice)){
            isFarkle = false;
        }

        for(int i = 1; i < 6; i++){
            if(inputtedArray[i] >= 3){
                isFarkle = false;
            }
        }

        return isFarkle;
    }

    public int calculateScore(int[] inputtedArray){

        resetScore();

        int [] copyOfArray = getDiceNumberCount(inputtedArray);
        
        int allSix = 0;
        for(int i = 0; i < 6; i++){
            allSix = copyOfArray[i] + allSix;
        }

        for(int i = 0; i < 6; i++){
            if(copyOfArray[i] == 6){
                hotHand = true;
            }
        }
        
        boolean hasPair = false;
        boolean hasTriplet = false;
        for(int i = 0; i < 6; i++){
            if(copyOfArray[i] == 2){
                hasPair = true;
            }
            if(copyOfArray[i] == 3){
                hasTriplet = true;
                
            }
        }

        if(hasPair == true && hasTriplet == true){
            score = getCurrentScore() + 1500;
            for(int i = 0; i < 6; i++){
                if(copyOfArray[i] == 2){
                    copyOfArray[i] = 0;
                }
                if(copyOfArray[i] == 3){
                    copyOfArray[i] = 0;
                }
            }
        }
        

        int[] runOfDice = {1, 1, 1, 1, 1, 1};
        if (Arrays.equals(copyOfArray, runOfDice)){
            hotHand = true;
            score = getCurrentScore() + 1000;
            Arrays.fill(copyOfArray, 0);
            return score;
        }
 
        int pairCount = 0;
        for(int i = 0; i < 6; i++){
            if(copyOfArray[i] == 2){
                pairCount++;
            }
        }

        if(pairCount == 3){
            hotHand = true;
            score = getCurrentScore() + 750;
            Arrays.fill(copyOfArray, 0);
            return score;
        }

        int hasHotHand = 0;
        for(int i = 0; i < 6; i++){
            hasHotHand = hasHotHand + copyOfArray[i];
        }

        if(hasHotHand == 5 && score >= 800){
            hotHand = true;
        }

        for(int i = 0; i < 6; i++){
            if(copyOfArray[i] >= 3){
                if(i == 0){
                    score = score + 1000;
                    copyOfArray[0] = copyOfArray[0] - 3;
                    score = score + (copyOfArray[0] * 1000);
                    copyOfArray[0] = 0;
                }else{
                    score = score + (100 * (i + 1));
                    copyOfArray[i] = copyOfArray[i] - 3;
                    score = score + (copyOfArray[i] * (100 * (i + 1)));
                    copyOfArray[i] = 0;
                }
            }
        }

        if(copyOfArray[4] > 0){
            score = score + (copyOfArray[4] * 50);
            copyOfArray[4] = 0;
        }

        if (copyOfArray[0] > 0){
            score = score + (copyOfArray[0] * 100);
            copyOfArray[0] = 0;
        }

        boolean allZero = true;

        for(int i = 0; i < 6; i++){
            if(copyOfArray[i] != 0){
                allZero = false;
            }
        }

        if(allZero && allSix == 6){
            hotHand = true;
        }

        return getCurrentScore() + score;

    }

    public boolean getHasChangedMeld(){
       hasChangedMeld = false;
        
        for(int i = 0; i < 6; i++){
            if(currentMeld[i] != 0){
                hasChangedMeld = true;
            }
        }
        
        return hasChangedMeld;
    }

    public void printTotalMeld(){
        System.out.println("Ending Meld: " + totalMeld);
    }

    public void setEndPoint(int newPoints){
        endPoint = newPoints;
    }

    public boolean endPointsMet(){
        if(currentScore >= endPoint){
            return true;
        }else{
            return false;
        }
    }

    public int getEndPoint(){
        return endPoint;
    }
}