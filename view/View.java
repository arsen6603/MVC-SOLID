package view;

import model.Board;
import model.Symbol;

public interface View {
    void renderBoard(Board board);
    void showMainMenu();
    void showPostGameMenu();
    void showTurn(Symbol symbol);
    void showInvalidMove();
    void showDraw();
    void showWinner(Symbol symbol);
    int readChoice(int min, int max);
    int readMove(Board board);
}
