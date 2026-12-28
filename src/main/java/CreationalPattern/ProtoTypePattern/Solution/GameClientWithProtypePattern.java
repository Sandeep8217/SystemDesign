package CreationalPattern.ProtoTypePattern.Solution;

public class GameClientWithProtypePattern {
    public static void main(String[] args) {
        GameBoard gameBoard = new GameBoard();
        gameBoard.setPieces(new GamePiece("Blue" , 7));
        gameBoard.setPieces(new GamePiece("White" , 9));
//        System.out.println(gameBoard.getPieces());
        gameBoard.ShowGameBoard();

//
        GameBoard copyBoard = gameBoard.clone();
        System.out.println("copied Board");
        copyBoard.ShowGameBoard();
    }
}
