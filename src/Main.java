import controller.SimulationController;
import model.Cell;
import model.Grid;
import model.State;
import service.SimulationService;
import util.ConfigLoader;

import java.util.HashSet;
import java.util.Set;

public class Main {
    public static void main(String[] args) {
        // 1. load the config file
        ConfigLoader config = new ConfigLoader("config.properties");

        // 2. Get values from config with defaults
        int h = config.getInt("grid.height", 5);
        int w = config.getInt("grid.width", 5);
        double p = config.getDouble("simulation.epsilon", 0.3);
        double timeStep = config.getDouble("simulation.timestep", 1.0);

        HashSet<Cell> initialBurningCellsStr = config.getCells("simulation.initialBurningCells",
                new HashSet<>(
                        Set.of(
                                new Cell(0, 0, State.BURNING)
                        )));

        // 3. run the simulation
        Grid grid = new Grid(h, w, initialBurningCellsStr);

        SimulationService simulationService = new SimulationService(grid, p);
        SimulationController controller = new SimulationController(simulationService, timeStep);
        controller.run();
    }
}