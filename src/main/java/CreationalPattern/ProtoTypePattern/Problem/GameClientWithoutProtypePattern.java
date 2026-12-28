package CreationalPattern.ProtoTypePattern.Problem;

public class GameClientWithoutProtypePattern {
    public static void main(String[] args) {
        GameBoard gameBoard = new GameBoard();
        gameBoard.setPieces(new GamePiece("Blue" , 7));
        gameBoard.setPieces(new GamePiece("White" , 9));
//        System.out.println(gameBoard.getPieces());
        gameBoard.ShowGameBoard();

        GameBoard copyBoard = new GameBoard();
        for(GamePiece piece : gameBoard.getPieces()){
            copyBoard.setPieces(new GamePiece(piece.getColor() , piece.getPosition()));
        }
        System.out.println("copied Board");
        copyBoard.ShowGameBoard();
    }
}
