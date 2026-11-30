package lab4;

import lombok.Builder;
import lombok.Getter;
import lombok.ToString;

/**
 * Klasa reprezentująca klienta kina, tworzona wygodnie za pomocą wzorca projektowego Builder.
 */
@Builder
@Getter
@ToString
public class KlientKina {
    private String imie;
    private String nazwisko;
    private String email;
    private boolean czyPosiadaKarteKlubowa;
}
