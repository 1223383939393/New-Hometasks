public class TicTacToeModel {
    private final Cell[][] board;
    private Cell currentPlayer;
    private boolean gameOver;
    private Cell winner;
    private int[][] winningLine;

    public TicTacToeModel() {
        board = new Cell[3][3];
        reset();
    }

    public void reset() {
        for (int r = 0; r < 3; r++) {
            for (int c = 0; c < 3; c++) {
                board[r][c] = Cell.EMPTY;
            }
        }
        currentPlayer = Cell.X;
        gameOver = false;
        winner = null;
        winningLine = null;
    }

    public void makeMove(int row, int col) throws IllegalMoveException {
        if (gameOver) {
            throw new IllegalMoveException("Игра уже окончена! Нажмите «Новая игра».");
        }
        if (row < 0 || row >= 3 || col < 0 || col >= 3) {
            throw new IllegalMoveException("Некорректные координаты клетки.");
        }
        if (board[row][col] != Cell.EMPTY) {
            throw new IllegalMoveException("Эта клетка уже занята!");
        }

        board[row][col] = currentPlayer;

        if (checkWin(currentPlayer)) {
            gameOver = true;
            winner = currentPlayer;
        } else if (checkDraw()) {
            gameOver = true;
            winner = null;
        } else {
            currentPlayer = (currentPlayer == Cell.X) ? Cell.O : Cell.X;
        }
    }

    private boolean checkWin(Cell player) {
        for (int r = 0; r < 3; r++) {
            if (board[r][0] == player && board[r][1] == player && board[r][2] == player) {
                winningLine = new int[][]{{r, 0}, {r, 1}, {r, 2}};
                return true;
            }
        }
        for (int c = 0; c < 3; c++) {
            if (board[0][c] == player && board[1][c] == player && board[2][c] == player) {
                winningLine = new int[][]{{0, c}, {1, c}, {2, c}};
                return true;
            }
        }
        if (board[0][0] == player && board[1][1] == player && board[2][2] == player) {
            winningLine = new int[][]{{0, 0}, {1, 1}, {2, 2}};
            return true;
        }
        if (board[0][2] == player && board[1][1] == player && board[2][0] == player) {
            winningLine = new int[][]{{0, 2}, {1, 1}, {2, 0}};
            return true;
        }
        return false;
    }

    private boolean checkDraw() {
        for (int r = 0; r < 3; r++) {
            for (int c = 0; c < 3; c++) {
                if (board[r][c] == Cell.EMPTY) {
                    return false;
                }
            }
        }
        return true;
    }

    public Cell getCell(int row, int col) {
        return board[row][col];
    }

    public Cell getCurrentPlayer() {
        return currentPlayer;
    }

    public boolean isGameOver() {
        return gameOver;
    }

    public Cell getWinner() {
        return winner;
    }

    public int[][] getWinningLine() {
        return winningLine;
    }
}
