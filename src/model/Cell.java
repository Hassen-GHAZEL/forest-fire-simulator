package model;

public class Cell {
    private final int row;
    private final int column;
    private volatile State state = State.NORMAL;

    public Cell(int row, int column) {
        this.row = row;
        this.column = column;
    }

    public Cell(int row, int column, State state) {
        this.row = row;
        this.column = column;
        this.state = state;
    }

    public int getRow() {
        return row;
    }

    public int getColumn() {
        return column;
    }

    public State getState() {
        return state;
    }

    public void setState(State state) {
        this.state = state;
    }

    @Override
    public boolean equals(Object obj) {
        if (obj instanceof Cell cell) {
            return row == cell.getRow() && column == cell.getColumn();
        } else {
            return false;
        }
    }

    @Override
    public int hashCode() {
        return 31 * row + column;
    }

    @Override
    public String toString() {
        return "Cell(" + row + ", " + column + ", " + state + ")";
    }

}