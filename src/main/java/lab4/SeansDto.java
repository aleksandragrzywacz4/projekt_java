package lab4;

import lombok.AllArgsConstructor;
import lombok.Getter;

/**
 * Obiekt DTO przechowujący dane seansu (film, sala, godzina emisji).
 */
@AllArgsConstructor
@Getter
public class SeansDto {
    private Film film;
    private String sala;
    private String godzinaEmisji;
}
