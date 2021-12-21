package chess.piece;

import chess.piece.movement.PlusMovement;

public class Rook extends Piece {

    public Rook(PieceColor color) {
        super(new PlusMovement(), color);
    }

}
