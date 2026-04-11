package mp01;

class InvalidDataException extends RuntimeException {
    InvalidDataException(String message, String illegalValue) {
        super("%s. Illegal value: %s".formatted(message, illegalValue));
    }
}
