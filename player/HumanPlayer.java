package player;

import model.Board;
import model.Symbol;
import view.View;

public class HumanPlayer implements Player {
    private final Symbol symbol;
    private final View view;

    public HumanPlayer(Symbol symbol, View view) {
        this.symbol = symbol;
        this.view = view;
    }

    @Override
    public int makeMove(Board board) {
        return view.readMove(board);
    }

    @Override
    public Symbol getSymbol() {
        return symbol;
    }
}
