package pl.cinemahub.service;

import org.springframework.stereotype.Service;
import pl.cinemahub.model.Sala;
import pl.cinemahub.repository.SalaRepository;

import java.util.List;
import java.util.Optional;

/**
 * Warstwa obsługi sal korzystająca z repozytorium JPA. Rozszerzenie z Lab 9
 * obejmuje zliczanie, sprawdzanie istnienia oraz wybór sal według aktywności,
 * pojemności i nazwy, wraz z walidacją argumentów sprawdzaną w testach.
 */
@Service
public class SalaService {

    private final SalaRepository salaRepository;

    /**
     * Wstrzykuje zależność SalaRepository przez konstruktor.
     */
    public SalaService(SalaRepository salaRepository) {
        this.salaRepository = salaRepository;
    }

    /**
     * Pobiera wszystkie sale kinowe z bazy danych.
     */
    public List<Sala> getAllSale() {
        return salaRepository.findAll();
    }

    /**
     * Pobiera salę kinową po identyfikatorze.
     */
    public Optional<Sala> getSalaById(Long id) {
        return salaRepository.findById(id);
    }

    /**
     * Zapisuje nową salę kinową w bazie danych.
     */
    public Sala saveSala(Sala sala) {
        return salaRepository.save(sala);
    }

    /**
     * Aktualizuje pola istniejącej sali po id; w razie braku rekordu rzuca RuntimeException.
     */
    public Sala updateSala(Long id, Sala salaDetails) {
        Sala sala = salaRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Nie znaleziono sali o id: " + id));

        sala.setNazwa(salaDetails.getNazwa());
        sala.setLiczbaMiejsc(salaDetails.getLiczbaMiejsc());
        sala.setAktywna(salaDetails.isAktywna());

        return salaRepository.save(sala);
    }

    /**
     * Usuwa salę kinową o podanym id.
     */
    public void deleteSala(Long id) {
        salaRepository.deleteById(id);
    }


    public long countSale() {
        return salaRepository.count();
    }

    public boolean salaExists(Long id) {
        if (id == null || id <= 0) {
            return false;
        }

        return salaRepository.existsById(id);
    }

    public List<Sala> getActiveSale() {
        return salaRepository.findAll().stream()
                .filter(Sala::isAktywna)
                .toList();
    }

    /**
     * @param minMiejsc nieujemna dolna granica liczby miejsc, uwzględniana w wyniku
     */
    public List<Sala> getSaleWithMinimumSeats(int minMiejsc) {
        if (minMiejsc < 0) {
            throw new IllegalArgumentException("Liczba miejsc nie może być ujemna");
        }

        return salaRepository.findAll().stream()
                .filter(sala -> sala.getLiczbaMiejsc() >= minMiejsc)
                .toList();
    }

    public List<Sala> getSaleByName(String nazwa) {
        if (nazwa == null || nazwa.isBlank()) {
            throw new IllegalArgumentException("Nazwa nie może być pusta");
        }

        return salaRepository.findAll().stream()
                .filter(sala -> sala.getNazwa() != null)
                .filter(sala -> sala.getNazwa().equalsIgnoreCase(nazwa.trim()))
                .toList();
    }

}
