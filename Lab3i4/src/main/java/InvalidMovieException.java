
/**
 * Sygnalizuje niepoprawne dane filmu odczytanego z XML.
 */
public class InvalidMovieException extends Exception {

    public InvalidMovieException(String message) {
        super(message);
    }
}
