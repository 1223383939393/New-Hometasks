import java.awt.Point;
import java.util.ArrayList;
import java.util.List;
import java.util.Random;

public class SeaBattleModel {
    private final Board playerBoard;
    private final Board botBoard;
    private final Random random;

    private boolean setupPhase;
    private boolean playerTurn;
    private boolean gameOver;
    private String winnerText;

    private int currentShipIndex;
    private boolean horizontalPlacement;

    public SeaBattleModel() {
        playerBoard = new Board();
        botBoard = new Board();
        random = new Random();
        resetGame();
    }

    public void resetGame() {
        playerBoard.clear();
        botBoard.placeFleetRandomly();
        setupPhase = true;
        playerTurn = true;
        gameOver = false;
        winnerText = "";
        currentShipIndex = 0;
        horizontalPlacement = true;
    }

    public void autoPlacePlayerFleet() {
        playerBoard.placeFleetRandomly();
        currentShipIndex = Board.FLEET_SIZES.length;
        startBattle();
    }

    public boolean placeNextPlayerShip(int r, int c) {
        if (!setupPhase || currentShipIndex >= Board.FLEET_SIZES.length) {
            return false;
        }
        int length = Board.FLEET_SIZES[currentShipIndex];
        if (playerBoard.placeShip(r, c, length, horizontalPlacement)) {
            currentShipIndex++;
            if (currentShipIndex >= Board.FLEET_SIZES.length) {
                startBattle();
            }
            return true;
        }
        return false;
    }

    private void startBattle() {
        setupPhase = false;
        playerTurn = true;
    }

    public void toggleOrientation() {
        horizontalPlacement = !horizontalPlacement;
    }

    public boolean isHorizontalPlacement() {
        return horizontalPlacement;
    }

    public int getCurrentShipLength() {
        if (currentShipIndex < Board.FLEET_SIZES.length) {
            return Board.FLEET_SIZES[currentShipIndex];
        }
        return 0;
    }

    public int getRemainingShipsToPlace() {
        return Board.FLEET_SIZES.length - currentShipIndex;
    }

    // Выстрел игрока по полю бота. Возвращает статус: -1 (нельзя), 0 (промах), 1 (ранил), 2 (убил)
    public int playerShoot(int r, int c) {
        if (setupPhase || gameOver || !playerTurn) {
            return -1;
        }
        int result = botBoard.shootAt(r, c);
        if (result == -1) {
            return -1;
        }
        if (botBoard.allShipsSunk()) {
            gameOver = true;
            winnerText = "Победа! Вы уничтожили весь флот противника!";
            return result;
        }
        if (result == 0) {
            playerTurn = false;
        }
        return result;
    }

    // Один выстрел бота по полю игрока. Возвращает результат выстрела.
    public int botStep() {
        if (setupPhase || gameOver || playerTurn) {
            return -1;
        }
        Point target = chooseBotTarget();
        if (target == null) {
            return -1;
        }
        int result = playerBoard.shootAt(target.x, target.y);
        if (playerBoard.allShipsSunk()) {
            gameOver = true;
            winnerText = "Поражение! Бот уничтожил все ваши корабли.";
            return result;
        }
        if (result == 0) {
            playerTurn = true;
        }
        return result;
    }

    // Умный выбор цели для бота: добивает раненые корабли или стреляет по свободным клеткам
    private Point chooseBotTarget() {
        List<Point> hitCells = new ArrayList<>();
        for (int r = 0; r < Board.SIZE; r++) {
            for (int c = 0; c < Board.SIZE; c++) {
                if (playerBoard.getCell(r, c) == CellState.HIT) {
                    hitCells.add(new Point(r, c));
                }
            }
        }

        if (!hitCells.isEmpty()) {
            List<Point> priorityTargets = new ArrayList<>();
            if (hitCells.size() == 1) {
                Point p = hitCells.get(0);
                addIfShootable(priorityTargets, p.x - 1, p.y);
                addIfShootable(priorityTargets, p.x + 1, p.y);
                addIfShootable(priorityTargets, p.x, p.y - 1);
                addIfShootable(priorityTargets, p.x, p.y + 1);
            } else {
                // Если ранено 2+ палубы, определяем ось (горизонталь или вертикаль)
                boolean sameRow = hitCells.get(0).x == hitCells.get(1).x;
                if (sameRow) {
                    int r = hitCells.get(0).x;
                    int minC = Board.SIZE, maxC = -1;
                    for (Point p : hitCells) {
                        minC = Math.min(minC, p.y);
                        maxC = Math.max(maxC, p.y);
                    }
                    addIfShootable(priorityTargets, r, minC - 1);
                    addIfShootable(priorityTargets, r, maxC + 1);
                } else {
                    int c = hitCells.get(0).y;
                    int minR = Board.SIZE, maxR = -1;
                    for (Point p : hitCells) {
                        minR = Math.min(minR, p.x);
                        maxR = Math.max(maxR, p.x);
                    }
                    addIfShootable(priorityTargets, minR - 1, c);
                    addIfShootable(priorityTargets, maxR + 1, c);
                }
            }
            if (!priorityTargets.isEmpty()) {
                return priorityTargets.get(random.nextInt(priorityTargets.size()));
            }
        }

        List<Point> available = new ArrayList<>();
        for (int r = 0; r < Board.SIZE; r++) {
            for (int c = 0; c < Board.SIZE; c++) {
                CellState st = playerBoard.getCell(r, c);
                if (st == CellState.EMPTY || st == CellState.SHIP) {
                    available.add(new Point(r, c));
                }
            }
        }
        if (available.isEmpty()) return null;
        return available.get(random.nextInt(available.size()));
    }

    private void addIfShootable(List<Point> list, int r, int c) {
        if (r >= 0 && r < Board.SIZE && c >= 0 && c < Board.SIZE) {
            CellState st = playerBoard.getCell(r, c);
            if (st == CellState.EMPTY || st == CellState.SHIP) {
                list.add(new Point(r, c));
            }
        }
    }

    public Board getPlayerBoard() {
        return playerBoard;
    }

    public Board getBotBoard() {
        return botBoard;
    }

    public boolean isSetupPhase() {
        return setupPhase;
    }

    public boolean isPlayerTurn() {
        return playerTurn;
    }

    public boolean isGameOver() {
        return gameOver;
    }

    public String getWinnerText() {
        return winnerText;
    }
}
