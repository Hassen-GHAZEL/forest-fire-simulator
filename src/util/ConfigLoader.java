package util;

import model.Cell;
import model.Grid;
import model.State;

import java.io.FileInputStream;
import java.io.IOException;
import java.util.HashSet;
import java.util.Properties;

/**
 * This class is responsible for loading the configuration from a properties file.
 *
 */
public class ConfigLoader {
    private final Properties properties = new Properties();

    public ConfigLoader(String filePath) {
        try (FileInputStream fis = new FileInputStream(filePath)) {
            properties.load(fis);
        } catch (IOException e) {
            System.err.println("Attention : Impossible de charger le fichier de config. Utilisation des valeurs par défaut.");
        }
    }

    public int getInt(String key, int defaultValue) {
        String value = properties.getProperty(key);
        return (value != null) ? Integer.parseInt(value) : defaultValue;
    }

    public double getDouble(String key, double defaultValue) {
        String value = properties.getProperty(key);
        return (value != null) ? Double.parseDouble(value) : defaultValue;
    }

    public HashSet<Cell> getCells(String key, HashSet<Cell> defaultValue) {
        String value = properties.getProperty(key);
        if (value != null) {
            String[] cellStrings = value.split(";");
            HashSet<Cell> cells = new HashSet<>();
            for (int i = 0; i < cellStrings.length; i++) {
                String[] parts = cellStrings[i].split(",");
                if (parts.length == 2) {
                    try {
                        int row = Integer.parseInt(parts[0].trim());
                        int column = Integer.parseInt(parts[1].trim());
                        Cell newCell = new Cell(row, column);
                        newCell.setState(State.BURNING);
                        cells.add(newCell);
                    } catch (NumberFormatException e) {
                        System.err.println("Format incorrect pour la cellule : " + cellStrings[i]);
                        return defaultValue;
                    }
                } else {
                    System.err.println("Format incorrect pour la cellule : " + cellStrings[i]);
                    return defaultValue;
                }
            }
            return cells;
        } else {
            return defaultValue;
        }
    }
}