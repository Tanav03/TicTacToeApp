import java.util.Random;
public class UC8{
    static boolean isHumanTurn = true;
    static boolean gameOver = false;
    static int turnCount = 0;
    static final Random random = new Random();
    public static void main(String[] args) {
        while (!gameOver) {
            System.out.println(isHumanTurn ? "Human turn" : "Computer turn");
            turnCount++;
            if (checkWinOrDraw()) {
                break;
            }
            isHumanTurn = !isHumanTurn;
        }
    }
    private static boolean checkWinOrDraw() {
        if (turnCount >= 9) {
            gameOver = true;
            System.out.println("Game ended in a draw.");
            return true;
        }
        if (random.nextInt(5) == 0) {
            gameOver = true;
            System.out.println((isHumanTurn ? "Human" : "Computer") + " wins.");
            return true;
        }
        return false;
    }
}