package mp01.model;

import mp01.DatabaseFile;

import java.io.EOFException;
import java.io.IOException;
import java.io.InvalidClassException;
import java.io.Serializable;
import java.nio.file.NoSuchFileException;
import java.util.HashMap;
import java.util.Map;
import java.util.Optional;

public abstract class PersistentObject implements Serializable {
    private static long objectCounter;
    private static Map<Long, PersistentObject> extent;

    private final long id;

    protected PersistentObject() {
        this.id = ++objectCounter;
        extent.put(id, this);
    }

    public static void writeExtent() throws IOException {
        try (var out = DatabaseFile.out()) {
            out.writeLong(objectCounter);
            out.writeObject(extent);
        }
    }

    public static Map<Long, PersistentObject> getExtent() {
        return new HashMap<>(extent);
    }

    public static void readExtent() throws IOException, ClassNotFoundException {
        try (var in = DatabaseFile.in()) {
            objectCounter = in.readLong();
            extent = (Map<Long, PersistentObject>) in.readObject();
        } catch (EOFException e) {
            System.out.println("Detected empty database file. Starting with empty database...");
            emptyInit();
        } catch (InvalidClassException e) {
            System.out.println("Detected changes in source code. Starting with empty database...");
            emptyInit();
        } catch (NoSuchFileException e) {
            System.out.println("Database file not exists - will be created upon shutting down the program. Starting with empty database...");
            emptyInit();
        }
    }

    public static Optional<PersistentObject> findById(Long id) {
        return Optional.ofNullable(extent.get(id));
    }

    private static void emptyInit() {
        extent = new HashMap<>();
        objectCounter = 0;
    }
}
