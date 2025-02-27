package persistence;

import java.io.FileNotFoundException;
import java.io.PrintWriter;

import model.Budget;

/**
 * Represents a writer that writes JSON representation of budget to file.
 * Modeled after JsonWriter in the CPSC 210 JsonSerializationDemo
 */
public class JsonWriter {
    private static final int TAB = 4;
    private PrintWriter writer;
    private String destination;

    // EFFECTS: constructs writer to write to destination file
    public JsonWriter(String destination) {
        this.destination = destination;
    }

    // MODIFIES: this
    // EFFECTS: opens writer; throws FileNotFoundException if destination file
    // cannot
    // be opened for writing
    public void open() throws FileNotFoundException {
        // TODO:
    }

    // MODIFIES: this
    // EFFECTS: writes JSON representation of budget to file
    public void write(Budget budget) {
        // TODO:
    }

    // MODIFIES: this
    // EFFECTS: closes writer
    public void close() {
        // TODO:
    }

    // MODIFIES: this
    // EFFECTS: writes string to file
    private void saveToFile(String json) {
        // TODO:
    }
}
