package controller;

import model.GameEngine;
import model.MoveResult;
import model.Symbol;
import player.DumbBot;
import player.HumanPlayer;
import player.Player;
import player.SmartBot;
import view.View;

public class TicTacToe {
    private final View view;

    public TicTacToe(View view) {
        this.view = view;
    }

    public void launch() {
        while (true) {
            view.showMainMenu();
            int choice = view.readChoice(1, 3);

            Player p1 = new HumanPlayer(Symbol.X, view);
            Player p2 = createOpponent(choice);
            Player[] players = { p1, p2 };
            Symbol[] symbols = { p1.getSymbol(), p2.getSymbol() };

            if (!playSession(players, symbols)) {
                return;
            }
        }
    }

    private boolean playSession(Player[] players, Symbol[] symbols) {
        while (true) {
            GameEngine engine = new GameEngine(3, symbols);
            view.renderBoard(engine.getBoard());

            MoveResult moveResult = MoveResult.CONTINUE;
            while (moveResult == MoveResult.CONTINUE || moveResult == MoveResult.INVALID) {
                Symbol currentSymbol = engine.getCurrentSymbol();
                Player currentPlayer = findPlayer(players, currentSymbol);

                view.showTurn(currentSymbol);
                int move = currentPlayer.makeMove(engine.getBoard());
                moveResult = engine.makeMove(move);

                if (moveResult == MoveResult.INVALID) {
                    view.showInvalidMove();
                } else {
                    view.renderBoard(engine.getBoard());
                }
            }

            if (moveResult == MoveResult.DRAW) {
                view.showDraw();
            } else {
                view.showWinner(engine.getCurrentSymbol());
            }

            view.showPostGameMenu();
            switch (view.readChoice(1, 3)) {
                case 1:
                    continue;
                case 2:
                    return true;
                default:
                    return false;
            }
        }
    }

    private Player createOpponent(int choice) {
        switch (choice) {
            case 1:
                return new HumanPlayer(Symbol.O, view);
            case 2:
                return new DumbBot(Symbol.O);
            default:
                return new SmartBot(Symbol.O);
        }
    }

    private Player findPlayer(Player[] players, Symbol symbol) {
        for (Player p : players) {
            if (p.getSymbol() == symbol)
                return p;
        }
        throw new IllegalStateException("No player for symbol: " + symbol);
    }
}
