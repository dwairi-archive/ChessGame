package chess.board;

import chess.player.Player;

public class Move {

    private final String from;
    private final String to;
    private final Player player;

    public Move(String from, String to, Player player) {
        this.from = from;
        this.to = to;
        this.player = player;
    }

    public String getFrom() {
        return from;
    }

    public String getTo() {
        return to;
    }

    public Player getPlayer() {
        return player;
    }
}
