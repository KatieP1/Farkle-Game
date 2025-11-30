package edu.gonzaga.Farkle;

public class Player {

    private Meld meld = new Meld();
    private Hand hand = new Hand();
    private String playerName = "";

    public void setPlayerName(String name, int index){
        if(name.length() != 0){
            playerName = name;
        }else{
            if(index == 0){playerName = "Mrs. Peacock";}
            if(index == 1){playerName = "Mrs. White";}
            if(index == 2){playerName = "Professor Plum";}
            if(index == 3){playerName = "Mr. Green";}
            if(index == 4){playerName = "Colonel Mustard";}
            if(index == 5){playerName = "Miss Scarlet";}
        }
    }

    public String getPlayerName(){return playerName;}

    public Meld getMeld() {return meld;}

    public Hand getHand() {return hand;}

}
