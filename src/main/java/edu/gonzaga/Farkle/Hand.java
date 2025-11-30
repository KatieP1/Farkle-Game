package edu.gonzaga.Farkle;

import java.util.Arrays;
import java.util.Scanner;

public class Hand {
    private int[] die = new int[6];
    private boolean emptyDie = false;
    public Scanner myObj = new Scanner(System.in);
    
    public Hand(){
        
        for(int i = 0; i < 6; i++){
            die[i] = (int)(Math.random() * 6) + 1;
        }
             
        Arrays.sort(die);

    }

    public boolean hasHotHand(){
        boolean correctInput = false;
        boolean endTurn = false;

        while(correctInput == false){
            System.out.println("\n*****HOT HAND!*****\n");
            System.out.println("Would you like to: ");
            System.out.println("    (A) Roll 6 new dice");
            System.out.println("    (B) End Round?");
            System.out.println();
            String userChoiceString = myObj.nextLine();
            userChoiceString = userChoiceString.toUpperCase();
            char getChoice = userChoiceString.charAt(0);

            if(getChoice == 'A'){
                endTurn = false;
                correctInput = true;
            }
            if(getChoice == 'B'){
                endTurn = true;
                correctInput = true;
            }
        }
        return endTurn;

    }

    public void resetDieAfterHotHand(){
        Arrays.fill(die, 1);
    }

    public void rerollDieAfterFarkle(){
        for(int i = 0; i < 6; i++){
            die[i] = (int)(Math.random() * 6) + 1;
        }
             
        Arrays.sort(die);
    }

    public void rerollDie(){
    
        for(int i = 0; i < die.length; i++){
            if(die[i] != 0){
                die[i] = (int)(Math.random() * 6) + 1;
            }
        }

        int num = 0;
        for(int i = 0; i < die.length; i++){
            if(die[i] != 0){
                num++;
            }
        }

        int[] tempArray = new int[num];

        int j = 0;

        for(int i = 0; i < die.length; i++){
            if(die[i] != 0){
                tempArray[j] = die[i];
                j++;
            }
        }

        Arrays.sort(tempArray);

        j = 0;

        for(int i = 0; i < die.length; i++){
            if(die[i] != 0){
                die[i] = tempArray[j];
                j++;
            }
        }
    }

    public int[] getRandomDice(){
        return die;
    }        

    public void displayHand(){

        for(int i = 0; i < 6; i++){
            if(die[i] != 0){
                System.out.print(die[i] + " ");
            }
        }
        System.out.println();

    }

    public boolean hasEmptyDie(){
        
        int num = 0;

        for(int i = 0; i < 6; i++){
            num = num + die[i];
        }

        if(num == 0){
            emptyDie = true;
        }
        
        
        return emptyDie;
    }

    public void resetEmptyDie(){
        emptyDie = false;
    }

}