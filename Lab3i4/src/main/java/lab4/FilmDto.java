package lab4;

import lombok.AllArgsConstructor;
import lombok.Getter;

/**
 * Obiekt DTO dla klasy Film – umożliwia bezpieczne przeniesienie danych
 * lub zachowanie oryginalnego stanu przed modyfikacją obiektu.
 */
@AllArgsConstructor
@Getter
public class FilmDto {
    private String tytul;
    private String gatunek;
    private int czasTrwaniaMinuty;
}
