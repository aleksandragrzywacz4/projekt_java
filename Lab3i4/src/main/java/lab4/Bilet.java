package lab4;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.NonNull;

/**
 * Klasa modelu reprezentująca bilet na konkretny seans kinowy.
 * Adnotacja @Data generuje gettery, settery, equals, hashCode oraz toString.
 */
@Data
@AllArgsConstructor
@NoArgsConstructor
public class Bilet {
    // Seans jest wymagany (nie może być null)
    @NonNull
    private Seans seans;
    private int numerRzedu;
    private int numerMiejsca;
    private double cena;
}
