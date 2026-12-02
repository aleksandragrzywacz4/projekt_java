package lab4;

import lombok.AllArgsConstructor;
import lombok.Getter;

/**
 * Obiekt DTO przechowujący niemutowalne dane biletu.
 */
@AllArgsConstructor
@Getter
public class BiletDto {
    private Seans seans;
    private int numerRzedu;
    private int numerMiejsca;
    private double cena;
}
