package Bots;

import Backend.Board;
import Backend.Game;
import Backend.Logic;
import Backend.Piece;
import Frontend.GUI;
import java.util.Map;
import java.util.HashMap;


public class IntermediateBot extends Bot{

    Map<Integer,Piece[]> highestCol;
    Map<Integer,Piece[]> clearedLines;
    GUI gui;
    public IntermediateBot(Game game,GUI gui) {
        super(game);
        highestCol = new HashMap<>();
        clearedLines = new HashMap<>();
        this.gui = gui;
    }

    @Override
    public void play() {
        highestCol.clear();
        clearedLines.clear();
        Board board = game.getBoard().copy();
        Piece currentPiece = board.getCurrentPiece();
        int rotations = getRotations(currentPiece)+1;
        Logic logic = new Logic(board);
        logic.moveMostLeft();
        for (int i = 0; i <= rotations; i++) {
            for (int j = 0; j < game.getHeight(); j++) {
                Board copyField = logic.getBoard().copy();
                
                logic.moveDown();
                
                Piece piece= logic.getCurrentPiece().copy();
                
                
                Piece nextPiece = game.getBoard().getNextPiece();
                
                logic.addPiece(nextPiece, nextPiece.getCoordinate());
                int rotationsNextPiece = getRotations(nextPiece);
                logic.moveMostLeft();
                for (int k = 0; k <= rotationsNextPiece; k++) {
                    for (int j1 = 0; j1 < game.getHeight(); j1++) {
                        Board copyBoard = copyField.copy();
                        logic.moveDown();
                        logic.clearRow();
                        highestCol.put(findHighestColumn(logic.getBoard().getField()),new Piece[]{piece.copy(),nextPiece.copy()});
                        clearedLines.put(logic.getClearedLines(),new Piece[]{piece.copy(),nextPiece.copy()});
                        logic.setClearedLines(0);
                        logic.setBoard(copyBoard);
                        logic.moveRight();
                    }
                    logic.moveMostLeft();
                    logic.rotate();
                }
                
                
                logic.setBoard(copyField);
                logic.moveRight();
                logic.setScore(0);

            }
            
            
            logic.moveMostLeft();
            logic.rotate();
        }

        

        int hieghst =0;
        boolean nothingCleared = false;
        for (int integer : clearedLines.keySet()) {
            if(integer>=hieghst) hieghst = integer;
        }
        if(hieghst ==0){ 
            nothingCleared = true;
            for (int integer : highestCol.keySet()) {

                if(integer>hieghst) hieghst = integer;
            }
        }
        game.getLogic().removePiece(game.getPiece());
        if(nothingCleared){
            
            game.getLogic().addPiece(highestCol.get(hieghst)[0],highestCol.get(hieghst)[0].getCoordinate());
            
            // System.out.println("column = "+ hieghst);
        }
        else{
            game.getLogic().addPiece(clearedLines.get(hieghst)[0],clearedLines.get(hieghst)[0].getCoordinate());
            // System.out.println("cleared row = "+ hieghst);
        }

    }

    

    

    
       
        private int getRotations(Piece currentPiece) {
            if(currentPiece.getName()=='X'){
                return 0;
            }
            else if(currentPiece.getName()=='I'){
                return 1;
            }
            else{
                return 3;
            }
            
        }

        

        public int findHighestColumn(int[][] board){
            int counter =999;
            
            for(int i=0;i<board.length;i++){
                loop:
                for(int j=0;j<board[0].length;j++){
                    if(board[i][j]!=-1){
                        if(counter > j) counter = j;
                        break loop;
                    }
                }
            }
            return counter;
        }

      
}
