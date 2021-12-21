package chess.piece;

import chess.piece.movement.Movement;

public class Piece {

    private Movement movement;
    private PieceColor color;

    public Piece(Movement movement, PieceColor color) {
        this.movement = movement;
        this.color = color;
    }

}
