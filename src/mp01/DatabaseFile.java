package mp01;

import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.nio.file.Files;
import java.nio.file.Path;

public class DatabaseFile {
    private static final String NAME = "database";
    private static final Path path = Path.of(NAME);
    public static final ObjectOutputStream OUT;
    public static final ObjectInputStream IN;

    static {
        try {
            OUT = new ObjectOutputStream(Files.newOutputStream(path));
        } catch (IOException e) {
            System.err.println("Can not initialize output database file stream");
            throw new RuntimeException(e);
        }

        try {
            IN = new ObjectInputStream(Files.newInputStream(path));
        } catch (IOException e) {
            System.err.println("Can not initialize input database file stream");
            throw new RuntimeException(e);
        }
    }
}
