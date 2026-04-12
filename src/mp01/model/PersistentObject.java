package mp01.model;

import mp01.DatabaseFile;

import java.io.EOFException;
import java.io.IOException;
import java.io.Serializable;
import java.util.HashMap;
import java.util.Map;

public abstract class PersistentObject implements Serializable {
    private static long objectCounter;
    private static Map<Long, PersistentObject> extent;

    static {
        try {
            readExtent();
        } catch (EOFException e) {
            System.out.println("Detected empty database file. Starting with empty database...");
            extent = new HashMap<>();
            objectCounter = 0;
        } catch (IOException | ClassNotFoundException e) {
            System.err.println("Can not read extent!");
            throw new RuntimeException(e);
        }
    }

    private final long id;

    protected PersistentObject() {
        this.id = objectCounter++;
        extent.put(id, this);
    }

    public static void writeExtent() throws IOException {
        try (var out = DatabaseFile.out()) {
            out.writeLong(objectCounter);
            out.writeObject(extent);
        }
    }

    private static void readExtent() throws IOException, ClassNotFoundException {
        try (var in = DatabaseFile.in()) {
            objectCounter = in.readLong();
            extent = (Map<Long, PersistentObject>) in.readObject();
        }
    }

}
