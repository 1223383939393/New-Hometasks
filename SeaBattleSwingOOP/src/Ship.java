import java.awt.Point;
import java.util.ArrayList;
import java.util.List;

public class Ship {
    private final int size;
    private final List<Point> cells;
    private int hits;

    public Ship(int size, List<Point> cells) {
        this.size = size;
        this.cells = new ArrayList<>(cells);
        this.hits = 0;
    }

    public int getSize() {
        return size;
    }

    public List<Point> getCells() {
        return cells;
    }

    public boolean contains(int r, int c) {
        for (Point p : cells) {
            if (p.x == r && p.y == c) {
                return true;
            }
        }
        return false;
    }

    public void registerHit() {
        hits++;
    }

    public boolean isSunk() {
        return hits >= size;
    }
}
