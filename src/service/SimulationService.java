package service;

import model.Cell;
import model.Grid;
import model.State;

import java.util.Arrays;
import java.util.HashSet;
import java.util.List;

/**
 * This class is responsible for managing the state of the grid and updating it according to the rules of the simulation.
 */
public class SimulationService {
    private Grid grid;
    private double epsilon;

    public SimulationService(Grid grid, double epsilon) {

        if (epsilon < 0 || epsilon > 1 || epsilon == 0.0) {
            throw new IllegalArgumentException("Epsilon must be a number between 0 and 1 (exclusive).");
        } else {
            this.grid = grid;
            this.epsilon = epsilon;
        }
    }

    public Grid getGrid() {
        return grid;
    }


    public void nextStep() {

        HashSet<Cell> newBurningCells = new HashSet<>();
        for (Cell burningCell : grid.getBurningCellsSet()) {
            List<Cell> normalNeighbors = grid.getNormalNeighbors(burningCell);
            for (Cell normalNeighbor : normalNeighbors) {
                if (Math.random() < epsilon) {
                    newBurningCells.add(normalNeighbor);
                }
            }
        }
        // Set the new burning cells to BURNING and the old burning cells to BURNT
        newBurningCells.forEach(cell -> cell.setState(State.BURNING));
        grid.getBurningCellsSet().forEach(cell -> cell.setState(State.BURNT));
        grid.getBurningCellsSet().clear();
        grid.getBurningCellsSet().addAll(newBurningCells);
    }
    public boolean hasFire() {
        return Arrays.stream(grid.getTabCells()).anyMatch(c -> c.getState() == State.BURNING);
    }

}