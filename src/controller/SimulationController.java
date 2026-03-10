package controller;

import service.SimulationService;
import view.SimulationView;

import javax.swing.*;
/**
 * This class is responsible for controlling the flow of the simulation,
 * including starting and stopping the simulation, and updating the view based on the state of the grid.
 */
public class SimulationController {
    private final SimulationService simulationService;
    private final SimulationView simulationView;
    private final double timeStep;
    private volatile boolean running = true;

    public SimulationController(SimulationService simulationService, double timeStep) {
        if (timeStep <= 0.0) {
            throw new IllegalArgumentException("TimeStep must be a number greater than or equal to 0.0.");
        } else {
            this.timeStep = timeStep;
            this.simulationService = simulationService;
            this.simulationView = new SimulationView(simulationService.getGrid());
            // Listen closing of the simulation view to start and stop the simulation
            this.simulationView.addWindowClosingListener(new java.awt.event.WindowAdapter() {
                @Override
                public void windowClosing(java.awt.event.WindowEvent e) {
                    stop();
                }
            });
        }
    }

    public void stop() {
        this.running = false;
    }

    public void run() {
        System.out.println(simulationService.getGrid());
        new Thread(() -> {
            try {
                // Loop until there are no more burning cells or the simulation is stopped
                while (this.running && simulationService.hasFire()) {
                    Thread.sleep((long) (timeStep * 1000));
                    simulationService.nextStep();
                    this.simulationView.updateView(simulationService.getGrid());
                    System.out.println(simulationService.getGrid());
                }
                if (running) {
                    // invokeLater is used to ensure that the message is shown on the Event Dispatch Thread (EDT), which is responsible for handling UI updates in Swing
                    SwingUtilities.invokeLater(() -> {
                        simulationView.showEndMessage("La forêt a fini de brûler.");
                    });
                }
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
            }
        }).start();
    }
}
