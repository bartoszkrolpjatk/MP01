package mp01;

import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.nio.file.Files;
import java.nio.file.Path;

public class DatabaseFile {
    private static final String NAME = "database";
    private static final Path path = Path.of(NAME);

    public static ObjectOutputStream out() throws IOException {
        return new ObjectOutputStream(Files.newOutputStream(path));
    }

    public static ObjectInputStream in() throws IOException {
        return new ObjectInputStream(Files.newInputStream(path));
    }
}
