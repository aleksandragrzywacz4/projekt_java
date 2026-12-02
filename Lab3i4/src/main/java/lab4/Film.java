package lab4;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.NonNull;

/**
 * Klasa modelu przechowująca podstawowe informacje o filmie.
 */
@Data
@AllArgsConstructor
@NoArgsConstructor
public class Film {
    // Tytuł filmu jest wymagany
    @NonNull
    private String tytul;
    private String gatunek;
    private int czasTrwaniaMinuty;
}
