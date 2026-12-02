package lab4;

import lombok.Builder;
import lombok.Getter;
import lombok.ToString;

/**
 * Klasa reprezentująca zestaw przekąsek (popcorn, napój, nachosy) w ramach rezerwacji,
 * tworzona z użyciem wzorca Builder.
 */
@Builder
@Getter
@ToString
public class ZestawPrzekasek {
    private String rozmiarPopcornu;
    private String smakPopcornu;
    private String napoj;
    private boolean czyNachosy;
}
