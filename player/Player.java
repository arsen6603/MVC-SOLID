package player;

import model.Board;
import model.Symbol;

public interface Player {
    int makeMove(Board board);

    Symbol getSymbol();
}