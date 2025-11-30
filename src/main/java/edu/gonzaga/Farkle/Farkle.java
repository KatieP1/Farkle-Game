package edu.gonzaga.Farkle;

import java.util.Scanner;
import java.util.Vector;

public class Farkle{

    public static Scanner myObj = new Scanner(System.in);
    private static Vector<Player> players = new Vector <Player> ();
    private static boolean playerDone = false;
    private static int numPlayers = 0;
    private static boolean gameInProgress = true;
    private static boolean endTurn = false;
    public static void main(String[] args){

        Farkle newGame = new Farkle();

        newGame.runMeldMenu();

        System.out.println();
    }

    public void runMeldMenu(){

        System.out.println("+----------------------------------------------------+");
        System.out.println("|              Zag Farkle by Katie Park              |");
        System.out.println("|                   Copyright: 2025                  |");
        System.out.println("+----------------------------------------------------+");
        System.out.println();

        getPlayerInfo(players);

        while(gameInProgress){
            for(int i = 0; i < numPlayers; i++){
                if(!gameInProgress){break;}

                playerBanner(i);

                if(!checkIfFarkled(i)){
                    playGame(i);

                    endTurn = false;
                    
                    while(checkIfHotHand(i)){
                        if(!checkIfFarkled(i)){
                            playGame(i);
                            endTurn = false;
                        }
                    }
                }

                if(gameInProgress){
                    System.out.println();
                    System.out.println("~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~");
                    System.out.println();
                    System.out.println(players.get(i).getPlayerName() + "'s turn is over. Current scores:\n");
                    printAllScores();
                    System.out.println("~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~");
                }

                if(players.get(i).getMeld().endPointsMet()){
                    endGame(i);
                    gameInProgress = false;
                }
            }   
        }

        return;
    }

    public static void playGame(int index){

        if(!endTurn){
            System.out.println();
            System.out.println(players.get(index).getPlayerName() + ", it is your turn! Rolling dice...\n");
            System.out.print("Your dice are: ");
            players.get(index).getHand().displayHand();

            while(playerDone == false && endTurn == false){
                
                System.out.println();
                System.out.println("********************************");
                System.out.println("*    Current hand and meld     *");
                System.out.println("********************************");
                System.out.println(" Die   Hand |   Meld");
                System.out.println("------------+---------------");

                char choice = 'A';

                for(int i = 0; i < players.get(index).getHand().getRandomDice().length; i++){
                    System.out.print(" (" + choice++ + ")    ");
                    if(players.get(index).getHand().getRandomDice()[i] != 0){
                            System.out.print(players.get(index).getHand().getRandomDice()[i]);

                        }else{System.out.print(" ");}

                        System.out.print("   |     ");
                        if(players.get(index).getMeld().getCurrentMeld()[i] != 0){
                            System.out.print(players.get(index).getMeld().getCurrentMeld()[i]);

                        }else{System.out.print(" ");}

                        System.out.println();
                }

                boolean validInput = false;

                System.out.println("------------+---------------");
                System.out.println("                Meld Score: " + players.get(index).getMeld().calculateScore(players.get(index).getMeld().getCurrentMeld()));
                System.out.println();

                if(players.get(index).getMeld().getHasChangedMeld()){
                    System.out.println(" (G) Bank Meld");
                }
                System.out.println(" (H) End Turn");
                System.out.println(" (Q) Quit Game");

                char userChoice = 'A';

                while(!validInput){
                    System.out.print("\nEnter your choice: ");
                    String userChoiceString = myObj.nextLine();
                    if(userChoiceString.length() > 0){
                        userChoiceString = userChoiceString.toUpperCase();
                        userChoice = userChoiceString.charAt(0);
                        validInput = true;
                    }
                }

                if (userChoice >= 'A' && userChoice <= 'F'){
                    int option = userChoice - 'A';
                    if (players.get(index).getHand().getRandomDice()[option] != 0){
                        players.get(index).getMeld().addDiceToMeld(players.get(index).getHand().getRandomDice(), option);

                    }else{players.get(index).getMeld().removeDiceFromMeld(players.get(index).getHand().getRandomDice(), option);}

                }else if(userChoice == 'Q'){
                    playerDone = true;
                    gameInProgress = false;
                    gameOver(players.get(index));
                    return;

                }else if(userChoice == 'H'){
                    endTurn = true;

                    players.get(index).getMeld().resetCurrentMeld();
                    players.get(index).getHand().resetDieAfterHotHand();
                    players.get(index).getHand().rerollDie();
                    return;

                }else if(players.get(index).getMeld().getHasChangedMeld() && userChoice == 'G'){
                    if(players.get(index).getMeld().getHotHand() || players.get(index).getHand().hasEmptyDie()){
                        players.get(index).getHand().resetDieAfterHotHand();
                        players.get(index).getMeld().resetCurrentMeld();
                        players.get(index).getHand().rerollDie();
                        return;
                    }else{
                        players.get(index).getMeld().resetCurrentMeld();
                        players.get(index).getHand().rerollDie();
                        if(!checkIfFarkled(index)){
                            playGame(index);
                        }
                    }      
                }
            }
        }
    }

    public static void gameOver(Player player){

        gameInProgress = false;
        System.out.println();
        System.out.println("~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~");
        System.out.println();
        System.out.println("Game over. Total scores are:\n");
        printAllScores();
        System.out.println("~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~");
        System.out.println();

        return;
    }

    public static void getPlayerInfo(Vector<Player> players){

        boolean validNumber = false;

        while(!validNumber){
            System.out.print("How many players will be playing (up to 6 players)? ");
            String stringNumPlayers = myObj.nextLine();
            try{
                numPlayers = Integer.parseInt(stringNumPlayers);
                if(numPlayers <= 6){
                    validNumber = true;

                }else{System.out.println("\nToo many players. The max number of players is 6\n");}

            }catch(NumberFormatException ex){
                System.out.println("\nInvalid number. Please enter a valid number\n");
            }
        }

        players.setSize(numPlayers);

        for(int i = 0; i < numPlayers; i++){
            players.set(i, new Player());
        }

        validNumber = false;
        System.out.println();

        for(int i = 0; i < numPlayers; i++){
            System.out.print("What is Player #" + (i + 1) + "'s name? ");
            String stringName = myObj.nextLine();
            players.get(i).setPlayerName(stringName, i);
            System.out.println();
        }

        System.out.print("How many points would you like to play in this game? ");

        int points = 0;

        while(!validNumber){
            String stringPoints = myObj.nextLine();
            
            if(stringPoints.length() == 0){
                validNumber = true;

            }else{
                try{
                    points = Integer.parseInt(stringPoints);
                    for(int i = 0; i < numPlayers; i++) {players.get(i).getMeld().setEndPoint(points);}
                    validNumber = true;

                }catch(NumberFormatException ex){
                    System.out.print("Invalid number. Please enter a valid number: ");
                }
            }
        }
    }

    public static boolean checkIfFarkled(int index){

        boolean hasFarkled = false;

        if(players.get(index).getMeld().hasFarkled(players.get(index).getMeld().getDiceNumberCount(players.get(index).getHand().getRandomDice()))){

            System.out.println();
            System.out.println(players.get(index).getPlayerName() + ", it is your turn! Rolling dice...\n");
            System.out.print("Your dice are: ");
            players.get(index).getHand().displayHand();
            System.out.println();
            System.out.println("*****************************************");
            System.out.println("\t\tFarkle!");
            System.out.println("*****************************************");
            players.get(index).getMeld().resetCurrentScore();

            System.out.println("\nMeld Score: " + players.get(index).getMeld().getCurrentScore());

            players.get(index).getHand().rerollDieAfterFarkle();
            
            return true;
        }

        return hasFarkled;
    }

    public static boolean checkIfHotHand(int index){

        boolean hasHotHand = false;

        if(players.get(index).getMeld().getHotHand() || players.get(index).getHand().hasEmptyDie()){        
            players.get(index).getMeld().resetHotHand();

            if(!players.get(index).getHand().hasHotHand()){

                players.get(index).getHand().resetEmptyDie();
                players.get(index).getHand().resetDieAfterHotHand();
                players.get(index).getHand().rerollDie();
                hasHotHand = true;
            }
        }
        return hasHotHand;
    }

    public static void printAllScores(){

        int maxLength = 0;

        for(int i = 0; i < players.size(); i++){
            if(players.get(i).getPlayerName().length() > maxLength){
                maxLength = players.get(i).getPlayerName().length();
            }
        }

        maxLength = maxLength + 10;

        for(int i = 0; i < players.size(); i++){
            System.out.print("\t" + players.get(i).getPlayerName());
            int spacing = maxLength - players.get(i).getPlayerName().length();
            for(int j = 0; j < spacing; j++){
                System.out.print(" ");
            }
            System.out.println(players.get(i).getMeld().getCurrentScore() + " points");
        }

        System.out.println();

    }

    public static void endGame(int index){

        System.out.println();
        System.out.println("~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~");
        System.out.println();
        System.out.println(players.get(index).getPlayerName() + " has reached " + players.get(index).getMeld().getEndPoint() + " points!");
        System.out.println();
        System.out.println("Every other player gets one more turn before the game ends");
        System.out.println("Whoever banks the most points is the winner");
        System.out.println();
        System.out.println("~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~");


        if(index < players.size()){
            int position = index + 1;

            for(int i = position; i < players.size(); i++){
                playerBanner(i);

                if(!checkIfFarkled(i)){
                    playGame(i);
                    while(checkIfHotHand(i)){
                        if(!checkIfFarkled(i)){
                            playGame(i);
                        }
                    }
                }
                endTurn = false;
            }
        }
        
        for(int i = 0; i < index; i++){
            playerBanner(i);

            if(!checkIfFarkled(i)){
                playGame(i);
                while(checkIfHotHand(i)){
                    if(!checkIfFarkled(i)){
                        playGame(i);
                    }
                }
            }
            endTurn = false;
        }

        int highestScore = 0;
        int highestScoreIndex = 0;

        for(int i = 0; i < players.size(); i++){
            if(players.get(i).getMeld().getCurrentScore() > highestScore){
                highestScore = players.get(i).getMeld().getCurrentScore();
                highestScoreIndex = i;
            }
        }

        playerWon(highestScoreIndex);
    }

    public static void playerWon(int index){

        if(players.get(index).getMeld().endPointsMet()){
            System.out.println();
            System.out.println("~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~");
            System.out.println("\tCongratulations " + players.get(index).getPlayerName() + ", you have reached " + players.get(index).getMeld().getEndPoint() + " points and won!");
            System.out.println("~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~");
            gameOver(players.get(index));
            playerDone = true;
            return;
        }
    }

    public static void playerBanner(int index){
        
        System.out.println();
        System.out.println("=============================================================================");
        System.out.println("\t\t\t\t" + players.get(index).getPlayerName());
        System.out.println("=============================================================================");
    }
}