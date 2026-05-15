import java.util.Scanner;
import controller.TicTacToe;
import view.ConsoleUI;
import view.View;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        View view = new ConsoleUI(scanner);
        TicTacToe game = new TicTacToe(view);
        game.launch();
        scanner.close();
    }
}
