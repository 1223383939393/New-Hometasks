public enum Cell {
    EMPTY(""),
    X("X"),
    O("O");

    private final String symbol;

    Cell(String symbol) {
        this.symbol = symbol;
    }

    @Override
    public String toString() {
        return symbol;
    }
}
