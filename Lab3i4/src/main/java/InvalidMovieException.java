
/**
 * Oznacza błąd danych pojedynczego filmu, np. brak tytułu lub niepoprawne ID.
 * Pozwala pominąć wadliwy rekord bez przerywania odczytu pozostałych filmów.
 */
public class InvalidMovieException extends Exception {

    public InvalidMovieException(String message) {
        super(message);
    }
}