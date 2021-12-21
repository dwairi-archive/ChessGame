package chess;

import chess.board.ChessBoard;
import chess.piece.PieceColor;
import chess.player.Player;

public class ChessGame {

    private Player whitePlayer;
    private Player blackPlayer;

    private Player currentPlayer;

    private ChessBoard board;

    public ChessGame(String whitePlayerName, String blackPlayerName) {
        this.whitePlayer = new Player(whitePlayerName, PieceColor.WHITE);
        this.blackPlayer = new Player(blackPlayerName, PieceColor.BLACK);
    }

    /**
     * depends on board.isKingInCheckmate(whitePlayer || blackPlayer)
     */
    public boolean isDone() {
        return false;
    }

    /**
     * checks currentPlayer.equals(whitePlayer)
     */
    public boolean isWhiteTurn() {
        return false;
    }

    /**
     * creates an instance of Move(from, to, player)
     * delegates the call to board.movePiece(move)
     * once completed, set currentPlayer to blackPlayer
     */
    public void playWhite(String move) {
    }

    public void playBlack(String move) {

    }

    /**
     * once the game is done, check which player's king is in checkmate to determine the winner
     */
    public void printWinnerName() {

    }
}
