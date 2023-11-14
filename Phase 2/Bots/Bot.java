package Bots;

import Backend.Game;

public abstract class Bot {

    Game game;
    
    protected Bot(Game game){
        this.game = game;
    }

    abstract void play();
    abstract void nextMove();

    

    
}