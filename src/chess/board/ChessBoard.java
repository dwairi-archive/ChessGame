package chess.board;

import chess.piece.Piece;
import chess.player.Player;
import chess.validation.BasicMoveValidator;
import chess.validation.MoveValidator;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class ChessBoard {

    private final Map<String, Piece> pieceMap;
    private List<Piece> killedPieces;
    private final MoveValidator moveValidator;

    public ChessBoard() {
       this.pieceMap = new HashMap<>();
       this.killedPieces = new ArrayList<>();
       this.moveValidator = new BasicMoveValidator();
    }

    /**
     * moves a piece from the (move.from) to (move.to)
     * uses (moveValidator.validate) to determine if it should end the player turn (if the move is valid)
     * otherwise, asks the player to try again until a valid move is done.
     * */
    public void movePiece(Move move) {
    }

    /** returns the available moves for a piece depending on the board state */
    public List<Move> getAvailableMoves(Piece piece) {
        return null;
    }

    public String getPieceLocation(Piece piece) {
        return "";
    }

    public List<String> getEmptyLocations() {
        return null;
    }

    /** checks if the king's player is 'checkmate', which mean that the game is over */
    public boolean isKingInCheckmate(Player player) {
        return false;
    }

    /**
     * gives the ability to change the validation strategy during the runtime
     * if that is needed at a specific stage at the game
     * */
    public void setMoveValidator(MoveValidator moveValidator) {

    }

}
