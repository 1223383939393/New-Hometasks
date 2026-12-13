import java.awt.Point;
import java.util.ArrayList;
import java.util.List;
import java.util.Random;

public class Board {
    public static final int SIZE = 12;
    public static final int[] FLEET_SIZES = {5, 4, 3, 3, 2, 2, 2, 1, 1, 1, 1};

    private final CellState[][] grid;
    private final List<Ship> ships;

    public Board() {
        grid = new CellState[SIZE][SIZE];
        ships = new ArrayList<>();
        clear();
    }

    public void clear() {
        for (int r = 0; r < SIZE; r++) {
            for (int c = 0; c < SIZE; c++) {
                grid[r][c] = CellState.EMPTY;
            }
        }
        ships.clear();
    }

    public CellState getCell(int r, int c) {
        return grid[r][c];
    }

    public List<Ship> getShips() {
        return ships;
    }

    public boolean canPlaceShip(int r, int c, int length, boolean horizontal) {
        for (int i = 0; i < length; i++) {
            int nr = horizontal ? r : r + i;
            int nc = horizontal ? c + i : c;

            if (nr < 0 || nr >= SIZE || nc < 0 || nc >= SIZE) {
                return false;
            }

            // Проверка самой клетки и всех 8 соседей (запрет касания даже углами)
            for (int dr = -1; dr <= 1; dr++) {
                for (int dc = -1; dc <= 1; dc++) {
                    int checkR = nr + dr;
                    int checkC = nc + dc;
                    if (checkR >= 0 && checkR < SIZE && checkC >= 0 && checkC < SIZE) {
                        if (grid[checkR][checkC] != CellState.EMPTY) {
                            return false;
                        }
                    }
                }
            }
        }
        return true;
    }

    public boolean placeShip(int r, int c, int length, boolean horizontal) {
        if (!canPlaceShip(r, c, length, horizontal)) {
            return false;
        }
        List<Point> cells = new ArrayList<>();
        for (int i = 0; i < length; i++) {
            int nr = horizontal ? r : r + i;
            int nc = horizontal ? c + i : c;
            grid[nr][nc] = CellState.SHIP;
            cells.add(new Point(nr, nc));
        }
        ships.add(new Ship(length, cells));
        return true;
    }

    public void placeFleetRandomly() {
        Random random = new Random();
        boolean success = false;
        while (!success) {
            clear();
            success = true;
            for (int length : FLEET_SIZES) {
                boolean placed = false;
                for (int attempts = 0; attempts < 500; attempts++) {
                    int r = random.nextInt(SIZE);
                    int c = random.nextInt(SIZE);
                    boolean horizontal = random.nextBoolean();
                    if (placeShip(r, c, length, horizontal)) {
                        placed = true;
                        break;
                    }
                }
                if (!placed) {
                    success = false;
                    break;
                }
            }
        }
    }

    // Возвращает: -1 (нельзя стрелять сюда), 0 (промах), 1 (ранил), 2 (убил)
    public int shootAt(int r, int c) {
        if (r < 0 || r >= SIZE || c < 0 || c >= SIZE) {
            return -1;
        }
        CellState state = grid[r][c];
        if (state == CellState.MISS || state == CellState.HIT || state == CellState.SUNK) {
            return -1;
        }

        if (state == CellState.EMPTY) {
            grid[r][c] = CellState.MISS;
            return 0;
        }

        // Попадание в SHIP
        grid[r][c] = CellState.HIT;
        for (Ship ship : ships) {
            if (ship.contains(r, c)) {
                ship.registerHit();
                if (ship.isSunk()) {
                    markShipAsSunk(ship);
                    return 2;
                }
                return 1;
            }
        }
        return 1;
    }

    private void markShipAsSunk(Ship ship) {
        for (Point p : ship.getCells()) {
            grid[p.x][p.y] = CellState.SUNK;
            // Отмечаем клетки вокруг потопленного корабля как промахи для удобства и логики бота
            for (int dr = -1; dr <= 1; dr++) {
                for (int dc = -1; dc <= 1; dc++) {
                    int nr = p.x + dr;
                    int nc = p.y + dc;
                    if (nr >= 0 && nr < SIZE && nc >= 0 && nc < SIZE) {
                        if (grid[nr][nc] == CellState.EMPTY) {
                            grid[nr][nc] = CellState.MISS;
                        }
                    }
                }
            }
        }
    }

    public boolean allShipsSunk() {
        if (ships.isEmpty()) return false;
        for (Ship s : ships) {
            if (!s.isSunk()) {
                return false;
            }
        }
        return true;
    }
}
