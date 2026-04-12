package mp01;

public class InvalidDataException extends RuntimeException {
    public InvalidDataException(String message, String illegalValue) {
        super("%s. Illegal value: %s".formatted(message, illegalValue));
    }
}
