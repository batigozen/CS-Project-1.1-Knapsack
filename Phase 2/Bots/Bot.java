package Bots;

import Backend.Game;

public abstract class Bot {

    Game game;
    
    protected Bot(Game game){
        this.game = game;
    }

    public abstract void play();

    

    
}