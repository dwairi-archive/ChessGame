package chess.piece;

import chess.piece.movement.DiagonalMovement;

public class Bishop extends Piece {

    public Bishop(PieceColor color) {
        super(new DiagonalMovement(), color);
    }

}
