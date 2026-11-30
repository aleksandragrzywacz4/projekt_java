package pl.cinemahub.model;

import jakarta.persistence.*;

/**
 * Encja JPA mapująca tabelę sale w bazie danych.
 * Opisuje salę kinową, jej pojemność oraz status dostępności.
 */
@Entity
@Table(name = "sale")
public class Sala {
    // Klucz główny generowany automatycznie przez bazę danych
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    // Nazwa sali jest wymagana w bazie
    @Column(nullable = false)
    private String nazwa;

    @Column(name = "liczba_miejsc")
    private int liczbaMiejsc;

    private boolean aktywna;

    // Konstruktor bezargumentowy wymagany przez Hibernate
    public Sala() {
    }


     //Konstruktor pełny inicjalizujący wszystkie pola encji sali kinowej.

    public Sala(Long id, String nazwa, int liczbaMiejsc, boolean aktywna) {
        this.id = id;
        this.nazwa = nazwa;
        this.liczbaMiejsc = liczbaMiejsc;
        this.aktywna = aktywna;
    }

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public String getNazwa() { return nazwa; }
    public void setNazwa(String nazwa) { this.nazwa = nazwa; }

    public int getLiczbaMiejsc() { return liczbaMiejsc; }
    public void setLiczbaMiejsc(int liczbaMiejsc) { this.liczbaMiejsc = liczbaMiejsc; }

    public boolean isAktywna() { return aktywna; }
    public void setAktywna(boolean aktywna) { this.aktywna = aktywna; }

    @Override
    public String toString() {
        return "Sala{" +
                "id=" + id +
                ", nazwa='" + nazwa + '\'' +
                ", liczbaMiejsc=" + liczbaMiejsc +
                ", aktywna=" + aktywna +
                '}';
    }
}
