public class TicTacToe {

    public enum GameStatus {
        ONGOING,
        X_WINS,
        O_WINS,
        DRAW
    }

    private final char[][] board;
    private char currentPlayer;
    private GameStatus status;
    private int movesCount;

    public TicTacToe() {
        board = new char[3][3];
        reset();
    }

    public void reset() {
        for (int r = 0; r < 3; r++) {
            for (int c = 0; c < 3; c++) {
                board[r][c] = ' ';
            }
        }
        currentPlayer = 'X';
        status = GameStatus.ONGOING;
        movesCount = 0;
    }

    // 玩家下子
    public GameStatus set(int row, int col) {
        if (status != GameStatus.ONGOING) {
            throw new IllegalStateException("Game is already finished: " + status);
        }
        if (row < 0 || row > 2 || col < 0 || col > 2) {
            throw new IllegalArgumentException("Row/Col must be in [0,2]");
        }
        if (board[row][col] != ' ') {
            throw new IllegalArgumentException("Cell already occupied");
        }

        board[row][col] = currentPlayer;
        movesCount++;

        status = evaluate();

        if (status == GameStatus.ONGOING) {
            currentPlayer = (currentPlayer == 'X') ? 'O' : 'X';
        }

        return status;
    }

    // 判斷遊戲狀態
    public GameStatus evaluate() {
        // 橫排 & 直排
        for (int i = 0; i < 3; i++) {
            if (board[i][0] != ' ' &&
                board[i][0] == board[i][1] &&
                board[i][1] == board[i][2]) {
                return winnerToStatus(board[i][0]);
            }
            if (board[0][i] != ' ' &&
                board[0][i] == board[1][i] &&
                board[1][i] == board[2][i]) {
                return winnerToStatus(board[0][i]);
            }
        }

        // 兩條斜線
        if (board[0][0] != ' ' &&
            board[0][0] == board[1][1] &&
            board[1][1] == board[2][2]) {
            return winnerToStatus(board[0][0]);
        }

        if (board[0][2] != ' ' &&
            board[0][2] == board[1][1] &&
            board[1][1] == board[2][0]) {
            return winnerToStatus(board[0][2]);
        }

        // 沒人贏但下滿 → 平手
        if (movesCount == 9) {
            return GameStatus.DRAW;
        }

        // 還沒結束
        return GameStatus.ONGOING;
    }

    private GameStatus winnerToStatus(char winner) {
        if (winner == 'X') {
            return GameStatus.X_WINS;
        } else if (winner == 'O') {
            return GameStatus.O_WINS;
        } else {
            throw new IllegalStateException("Invalid winner char: " + winner);
        }
    }

    public char getCurrentPlayer() {
        return currentPlayer;
    }

    public GameStatus getStatus() {
        return status;
    }

    public char getCell(int row, int col) {
        return board[row][col];
    }
}
