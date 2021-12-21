package chess.piece;

import chess.piece.movement.ForwardMovement;

public class Pawn extends Piece {

    public Pawn(PieceColor color) {
        super(new ForwardMovement(), color);
    }

}
