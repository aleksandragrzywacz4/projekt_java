package pl.cinemahub.service;

import org.springframework.stereotype.Service;
import pl.cinemahub.model.Sala;
import pl.cinemahub.repository.SalaRepository;

import java.util.List;
import java.util.Optional;

/**
 * Warstwa serwisu obsługująca operacje biznesowe na salach kinowych.
 * Współpracuje z SalaRepository w celu utrwalania i pobierania danych.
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
}