public class UC9 {
	static char[][] board = new char[3][3];
	public static void main(String[] args) {
		System.out.println(hasWon('X'));
	}
	static boolean hasWon(char symbol) {
		for (int row = 0; row < 3; row++) {
			if (board[row][0] == symbol && board[row][1] == symbol && board[row][2] == symbol) {
				return true;
			}
		}
		for (int column = 0; column < 3; column++) {
			if (board[0][column] == symbol && board[1][column] == symbol && board[2][column] == symbol) {
				return true;
			}
		}
		if (board[0][0] == symbol && board[1][1] == symbol && board[2][2] == symbol) {
			return true;
		}
		if (board[0][2] == symbol && board[1][1] == symbol && board[2][0] == symbol) {
			return true;
		}
		return false;
	}
}