package model;

import java.util.*;

public class Grid {
    private final int height;
    private final int width;
    private final Cell[] tabCells;
    private final Set<Cell> burningCellsSet = new HashSet<>();

    public Grid(int height, int width, HashSet<Cell> initialBurningCellsSet) {
        if (height <= 0 || width <= 0) {
            throw new IllegalArgumentException("Height and width must be positive integers.");
        } else if (height == 1 && width == 1) {
            throw new IllegalArgumentException("Height and width cannot both be 1.");
        } else {
            this.height = height;
            this.width = width;
            this.tabCells = new Cell[height * width];

            for(Cell cell : initialBurningCellsSet) {
                if (cell.getRow() < 0 || cell.getRow() >= height || cell.getColumn() < 0 || cell.getColumn() >= width) {
                    System.err.println("Warning: Ignoring out-of-bounds initial burning cell: " + cell);
                } else {
                    tabCells[cell.getRow() * width + cell.getColumn()] = cell;
                    burningCellsSet.add(cell);
                }
            }
            for(int row = 0; row < height; row++) {
                for(int column = 0; column < width; column++) {
                    if (tabCells[row * width + column] == null) {
                        tabCells[row * width + column] = new Cell(row, column);
                    }
                }
            }
        }
    }

    public int getHeight() {
        return height;
    }

    public int getWidth() {
        return width;
    }

    public Cell[] getTabCells() {
        return tabCells;
    }

    public Set<Cell> getBurningCellsSet() {
        return burningCellsSet;
    }

    public Cell getCell(int row, int column) {
        if (row < 0 || row >= height || column < 0 || column >= width) {
            return null;
        } else {
            return tabCells[row * width + column];
        }
    }


    // get the neighbors of a cell that are in the NORMAL state
    public List<Cell> getNormalNeighbors(Cell cell) {
        List<Cell> neighbors = new ArrayList<>();
        int row = cell.getRow();
        int column = cell.getColumn();

        // Directions: up, down, left, right
        int[][] directions = {{-1, 0}, {1, 0}, {0, -1}, {0, 1}};

        for (int[] dir : directions) {
            Cell neighbor = getCell(row + dir[0], column + dir[1]);
            if (neighbor != null && neighbor.getState() == State.NORMAL) {
                neighbors.add(neighbor);
            }
        }
        return neighbors;
    }

    @Override
    public String toString() {
        int maxLength = 0;
        for(Cell cell : tabCells) {
            if(maxLength < cell.toString().length()) {
                maxLength = cell.toString().length();
            }
        }

        StringBuilder stringBuilder = new StringBuilder("[\n");
        for (int row = 0; row < this.height; row++) {
            stringBuilder.append("\t");
            for(int column = 0; column < this.width; column++) {
                Cell cell = getCell(row, column);
                stringBuilder.append(cell.toString());
                for(int i = cell.toString().length(); i < maxLength; i++) {
                    stringBuilder.append(" ");
                }
                if (column != this.width - 1) {
                    stringBuilder.append("; ");
                }
            }
            stringBuilder.append("\n");
        }
        stringBuilder.append("]");
        return stringBuilder.toString();
    }
}