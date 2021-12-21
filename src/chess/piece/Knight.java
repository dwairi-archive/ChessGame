package chess.piece;

import chess.piece.movement.LMovement;

public class Knight extends Piece {

    public Knight(PieceColor color) {
        super(new LMovement(), color);
    }

}
