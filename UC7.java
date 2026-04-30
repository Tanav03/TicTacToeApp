import java.util.Random;
public class UC7 {
    static char[][] board={
        {'-','-','-'},
        {'-','-','-'},
        {'-','-','-'}
    };
    static char computerSymbol='O';
    public static void main(String[] args){
        computerMove();
    }
    static void computerMove(){
        Random random = new Random();
        while (true) {
            int slot = random.nextInt(9) + 1;
            int row = (slot - 1) / 3;
            int col = (slot - 1) % 3;
            if (board[row][col] == '-') {
                board[row][col] = computerSymbol;
                break;
            }
        }
    }
}