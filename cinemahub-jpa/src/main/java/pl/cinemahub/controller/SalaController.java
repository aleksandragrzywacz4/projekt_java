package pl.cinemahub.controller;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import pl.cinemahub.model.Sala;
import pl.cinemahub.service.SalaService;

import java.util.List;

/**
 * Kontroler REST obsługujący operacje CRUD dla sal kinowych.
 * Komunikuje się z warstwą serwisu SalaService.
 */
@RestController
@RequestMapping("/api/sale")
public class SalaController {

    private final SalaService salaService;

    /**
     * Wstrzykuje serwis SalaService przez konstruktor.
     */
    public SalaController(SalaService salaService) {
        this.salaService = salaService;
    }

    /**
     * Zwraca listę wszystkich sal kinowych.
     */
    @GetMapping
    public List<Sala> getAllSale() {
        return salaService.getAllSale();
    }

    /**
     * Zwraca szczegóły sali po id albo status HTTP 404, jeśli sala nie istnieje.
     */
    @GetMapping("/{id}")
    public ResponseEntity<Sala> getSalaById(@PathVariable Long id) {
        return salaService.getSalaById(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    /**
     * Dodaje nową salę kinową na podstawie danych z żądania POST.
     */
    @PostMapping
    public Sala createSala(@RequestBody Sala sala) {
        return salaService.saveSala(sala);
    }


    /**
     * Aktualizuje dane istniejącej sali po id; przy braku rekordu zwraca HTTP 404.
     */
    @PutMapping("/{id}")
    public ResponseEntity<Sala> updateSala(@PathVariable Long id, @RequestBody Sala salaDetails) {
        try {
            Sala updatedSala = salaService.updateSala(id, salaDetails);
            return ResponseEntity.ok(updatedSala);
        } catch (RuntimeException e) {
            return ResponseEntity.notFound().build();
        }
    }

    /**
     * Usuwa salę o wskazanym id i zwraca odpowiedź HTTP 204 (No Content).
     */
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteSala(@PathVariable Long id) {
        salaService.deleteSala(id);
        return ResponseEntity.noContent().build();
    }
}