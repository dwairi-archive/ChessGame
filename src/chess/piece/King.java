package chess.piece;

import chess.piece.movement.SquareMovement;

public class King extends Piece {

    public King(PieceColor color) {
        super(new SquareMovement(), color);
    }

}
