package view;

import model.Grid;
import model.Cell;
import model.State;

import javax.swing.*;
import java.awt.*;
import java.net.URL;
import java.util.HashMap;
import java.util.Map;

/**
 * This class is responsible for displaying the grid and updating the view based on the state of the grid.
 */
public class SimulationView extends JFrame {
    private final int cellSize = 80; // length of the side of a cell in pixels
    private final Map<State, ImageIcon> icons = new HashMap<>();
    private JLabel[][] labels;

    public SimulationView(Grid grid) {
        setTitle("Feu de Forêt - Simulation");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(new GridLayout(grid.getHeight(), grid.getWidth()));

        loadIcons();

        // initialize the labels with the appropriate state icon
        labels = new JLabel[grid.getHeight()][grid.getWidth()];
        for (int row = 0; row < grid.getHeight(); row++) {
            for (int column = 0; column < grid.getWidth(); column++) {
                labels[row][column] = new JLabel(icons.get(grid.getCell(row, column).getState()));
                add(labels[row][column]);
            }
        }

        pack();
        setLocationRelativeTo(null);
        setVisible(true);
    }

    /**
     * load images for each state using the ClassLoader
     */
    private void loadIcons() {
        loadIcon(State.NORMAL, "/img/normal.jpg");
        loadIcon(State.BURNING, "/img/burning.jpg");
        loadIcon(State.BURNT, "/img/burnt.jpg");
    }

    /**
     * Helper method to load and scale an icon safely
     */
    private void loadIcon(State state, String path) {
        URL imgURL = getClass().getResource(path);

        if (imgURL != null) {
            Image scaledImage = new ImageIcon(imgURL).getImage()
                    .getScaledInstance(cellSize, cellSize, Image.SCALE_SMOOTH);
            icons.put(state, new ImageIcon(scaledImage));
        } else {
            System.err.println("Resource non trouvée : " + path);
            icons.put(state, new ImageIcon(new byte[0]));
        }
    }

    /**
     * add a listener for the window closing event
     */
    public void addWindowClosingListener(java.awt.event.WindowAdapter adapter) {
        this.addWindowListener(adapter);
    }

    /**
     * update the view based on the current state of the grid
     */
    public void updateView(Grid grid) {
        for (int row = 0; row < grid.getHeight(); row++) {
            for (int column = 0; column < grid.getWidth(); column++) {
                Cell cell = grid.getCell(row, column);
                labels[row][column].setIcon(icons.get(cell.getState()));
            }
        }
        // refresh the view
        repaint();
    }

    /**
     * show a message dialog when the simulation ends
     */
    public void showEndMessage(String message) {
        JOptionPane.showMessageDialog(
                this,
                message,
                "Fin de la simulation",
                JOptionPane.INFORMATION_MESSAGE
        );
    }
}