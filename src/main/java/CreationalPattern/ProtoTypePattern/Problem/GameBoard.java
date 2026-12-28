package CreationalPattern.ProtoTypePattern.Problem;

import java.util.ArrayList;
import java.util.List;

public class GameBoard {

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



}
