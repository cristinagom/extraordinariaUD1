package exception;

public class FinesException extends Exception{
    public FinesException(String message) {
        super(message);
    }

    /**
     * Excepción de almacenamiento de multas
     */
    public static class FinesStorageException extends FinesException {
        public FinesStorageException(String message) {
            super(message);
        }
    }

    /**
     * Excepción de multa no encontrada
     */
    public static class FineNotFoundException extends FinesException {
        public FineNotFoundException(String message) {
            super(message);
        }
    }

    /**
     * Excepción de multa inválida
     */
    public static class FineInvalidaException extends FinesException {
        public FineInvalidaException(String message) {
            super(message);
        }
    }
}
