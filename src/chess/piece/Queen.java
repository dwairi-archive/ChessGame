package chess.piece;

import chess.piece.movement.StarMovement;

public class Queen extends Piece {
    public Queen(PieceColor color) {
        super(new StarMovement(), color);
    }
}
