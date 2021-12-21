package chess;

public class Runner {

    public static void main(String[] args) {
        ChessGame game = new ChessGame("Fahed", "Ahmad");
        while (!game.isDone()) {
            String move = readMoveFromConsole();
            if (game.isWhiteTurn()) {
                game.playWhite(move);
            } else {
                game.playBlack(move);
            }
        }
        game.printWinnerName();
    }

    private static String readMoveFromConsole() {
        return "";
    }
}
