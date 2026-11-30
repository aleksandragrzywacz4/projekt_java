package pl.cinemahub.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import pl.cinemahub.model.Sala;

/**
 * Repozytorium Spring Data JPA dla encji Sala.
 * Dostarcza gotowe metody dostępu do danych (zapis, odczyt, aktualizacja, usuwanie) dla tabeli sale.
 */
@Repository
public interface SalaRepository extends JpaRepository<Sala, Long> {
}