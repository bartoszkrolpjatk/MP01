package mp01;

import java.io.EOFException;
import java.io.IOException;
import java.io.Serializable;
import java.util.HashMap;
import java.util.Map;

abstract class PersistentObject implements Serializable {
    private static long objectCounter;
    private static final Map<Long, PersistentObject> extent;

    static {
        Map<Long, PersistentObject> tmp;
        try {
            tmp = readExtent();
        } catch (EOFException e) {
            System.out.println("Detected empty database file. Starting with empty database...");
            tmp = new HashMap<>();
        } catch (IOException | ClassNotFoundException e) {
            System.err.println("Can not read extent!");
            throw new RuntimeException(e);
        }
        extent = tmp;
        objectCounter = extent.size();
    }

    private final long id;

    PersistentObject() {
        this.id = objectCounter++;
        extent.put(id, this);
    }

    static void writeExtent() throws IOException {
        DatabaseFile.OUT.writeObject(extent);
    }

    private static Map readExtent() throws IOException, ClassNotFoundException {
        return (Map) DatabaseFile.IN.readObject();
    }

}
