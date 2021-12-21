package chess.player;

import chess.board.Move;
import chess.piece.PieceColor;

import java.util.List;

public class Player {

    private String name;
    private PieceColor color;
    private List<Move> moves;

    public Player(String name, PieceColor color) {
        this.name = name;
        this.color = color;
    }
}
