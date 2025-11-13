import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

public class TicTacToeTest {

    @Test
    void testInitialState() {
        TicTacToe game = new TicTacToe();
        assertEquals(TicTacToe.GameStatus.ONGOING, game.getStatus());
        assertEquals('X', game.getCurrentPlayer());
    }

    @Test
    void testHorizontalWinForX() {
        TicTacToe game = new TicTacToe();
        assertEquals(TicTacToe.GameStatus.ONGOING, game.set(0,0)); // X
        assertEquals(TicTacToe.GameStatus.ONGOING, game.set(1,0)); // O
        assertEquals(TicTacToe.GameStatus.ONGOING, game.set(0,1)); // X
        assertEquals(TicTacToe.GameStatus.ONGOING, game.set(1,1)); // O
        TicTacToe.GameStatus status = game.set(0,2);               // X 贏
        assertEquals(TicTacToe.GameStatus.X_WINS, status);
    }

    @Test
    void testVerticalWinForO() {
        TicTacToe game = new TicTacToe();

        game.set(0,1); // X
        game.set(0,0); // O
        game.set(1,1); // X
        game.set(1,0); // O
        game.set(2,2); // X
        TicTacToe.GameStatus status = game.set(2,0); // O 直行勝

        assertEquals(TicTacToe.GameStatus.O_WINS, status);
    }

    @Test
    void testDiagonalWin() {
        TicTacToe game = new TicTacToe();
        game.set(0,0); // X
        game.set(0,1); // O
        game.set(1,1); // X
        game.set(1,0); // O
        TicTacToe.GameStatus status = game.set(2,2); // X 贏
        assertEquals(TicTacToe.GameStatus.X_WINS, status);
    }

    @Test
    void testDrawGame() {
        TicTacToe game = new TicTacToe();
        game.set(0,0); // X
        game.set(0,1); // O
        game.set(0,2); // X
        game.set(1,1); // O
        game.set(1,0); // X
        game.set(1,2); // O
        game.set(2,1); // X
        game.set(2,0); // O
        TicTacToe.GameStatus status = game.set(2,2); // X
        assertEquals(TicTacToe.GameStatus.DRAW, status);
    }

    @Test
    void testInvalidMoveOnOccupiedCell() {
        TicTacToe game = new TicTacToe();
        game.set(0,0); // X
        assertThrows(IllegalArgumentException.class, () -> game.set(0,0));
    }

    @Test
    void testMoveAfterGameFinishedShouldThrow() {
        TicTacToe game = new TicTacToe();
        game.set(0,0); // X
        game.set(1,0); // O
        game.set(0,1); // X
        game.set(1,1); // O
        game.set(0,2); // X wins

        assertEquals(TicTacToe.GameStatus.X_WINS, game.getStatus());
        assertThrows(IllegalStateException.class, () -> game.set(2,2));
    }
}
