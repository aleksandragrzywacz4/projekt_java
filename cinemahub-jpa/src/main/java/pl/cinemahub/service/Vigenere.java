package pl.cinemahub.service;
import org.springframework.stereotype.Service;

/**
 * Komponent realizujący klasyczny szyfr polialfabetyczny Vigenère'a
 * ze stałym słowem kluczowym CINEMA dla wielkich liter alfabetu łacińskiego.
 */
@Service
public class Vigenere {
    // Klucz szyfrujący powtarzany cyklicznie po kolejnych literach wiadomośc
    private static final String KEY = "CINEMA";

    /**
     * Szyfruje podany tekst: litery A–Z przesuwa zgodnie z kolejnymi znakami klucza,
     * a pozostałe znaki (np. cyfry, spacje, znaki interpunkcyjne) pozostawia bez zmian.
     */
    public String encrypt(String text) {
        StringBuilder result = new StringBuilder();
        text = text.toUpperCase();
        int keyLength = KEY.length();

        for (int i = 0, j = 0; i < text.length(); i++) {
            char c = text.charAt(i);
            if (c >= 'A' && c <= 'Z') {
                result.append((char) ((c + KEY.charAt(j) - 2 * 'A') % 26 + 'A'));
                j = (j + 1) % keyLength;
            } else {
                result.append(c);
            }
        }
        return result.toString();
    }

    /**
     * Deszyfruje tekst zaszyfrowany algorytmem Vigenère'a z użyciem klucza #KEY.
     */
    public String decrypt(String text) {
        StringBuilder result = new StringBuilder();
        text = text.toUpperCase();
        int keyLength = KEY.length();

        for (int i = 0, j = 0; i < text.length(); i++) {
            char c = text.charAt(i);
            if (c >= 'A' && c <= 'Z') {
                result.append((char) ((c - KEY.charAt(j) + 26) % 26 + 'A'));
                j = (j + 1) % keyLength;
            } else {
                result.append(c);
            }
        }
        return result.toString();
    }
}
