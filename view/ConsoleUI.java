package view;

import java.util.Scanner;
import model.Board;
import model.Symbol;

public class ConsoleUI implements View {
    private final Scanner scanner;

    public ConsoleUI(Scanner scanner) {
        this.scanner = scanner;
    }

    @Override
    public void renderBoard(Board board) {
        Symbol[][] grid = board.getGrid();
        int size = board.getSize();
        System.out.println("============");
        for (int i = 0; i < size; i++) {
            for (int j = 0; j < size; j++) {
                Symbol s = grid[i][j];
                int pos = i * size + j + 1;
                System.out.print(s == Symbol.EMPTY ? pos : s);
                System.out.print(" ");
            }
            System.out.println();
        }
        System.out.println("============");
    }

    @Override
    public void showMainMenu() {
        System.out.println("1: Human vs Human");
        System.out.println("2: Human vs Dumb Bot");
        System.out.println("3: Human vs Smart Bot");
    }

    @Override
    public void showPostGameMenu() {
        System.out.println("1: Restart");
        System.out.println("2: Back to menu");
        System.out.println("3: Exit");
    }

    @Override
    public void showTurn(Symbol symbol) {
        System.out.println("Turn of " + symbol + ":");
    }

    @Override
    public void showInvalidMove() {
        System.out.println("Invalid move!");
    }

    @Override
    public void showDraw() {
        System.out.println("Draw!");
    }

    @Override
    public void showWinner(Symbol symbol) {
        System.out.println("Winner is: " + symbol + " !");
    }

    @Override
    public int readChoice(int min, int max) {
        while (true) {
            System.out.print("> ");
            try {
                int value = Integer.parseInt(scanner.nextLine().trim());
                if (value >= min && value <= max) {
                    return value;
                }
            } catch (NumberFormatException ignored) {
            }
            System.out.println("Invalid input! \nEnter a number between " + min + " and " + max + ".");
        }
    }

    @Override
    public int readMove(Board board) {
        while (true) {
            System.out.print("> ");
            try {
                int move = Integer.parseInt(scanner.nextLine());
                if (board.getAvailableMoves().contains(move)) {
                    return move;
                }
            } catch (Exception ignored) {
            }
            System.out.println("Invalid number!");
        }
    }
}
