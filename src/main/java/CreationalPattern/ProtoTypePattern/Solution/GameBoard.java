package CreationalPattern.ProtoTypePattern.Solution;

import java.util.ArrayList;
import java.util.List;

public class GameBoard implements ProtoType<GameBoard>{

    List<GamePiece> pieces = new ArrayList<>();

    public void setPieces(GamePiece piece) {
        pieces.add(piece);
    }

    public List<GamePiece> getPieces() {
        return pieces;
    }

    public void ShowGameBoard(){
        System.out.println("Current board state");
        for(var piece : pieces){
            System.out.println(piece);
        }
    }


    @Override
    public GameBoard clone() {
        GameBoard newBoard = new GameBoard();
        for(GamePiece piece : pieces){
            newBoard.setPieces(piece.clone());
        }
        return newBoard;
    }
}
