package pl.cinemahub.service;

import org.springframework.stereotype.Service;
import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.net.Socket;

/**
 * Klient sieciowy TCP łączący się z serwerem plików na zadanym hoście i porcie,
 * odbierający zaszyfrowaną odpowiedź i odszyfrowujący ją szyfrem Vigenère'a.
 */
@Service
public class FileClientService {
    private static final String SERVER_IP = "127.0.0.1";
    private static final int PORT = 5000;
    // Komponent szyfrujący/deszyfrujący używany do odtworzenia jawnej treści z serwera
    private final Vigenere cipher = new Vigenere();


    /**
     * Nawiązuje połączenie gniazdem Socket, pobiera treść od serwera
     * i zwraca odszyfrowany tekst (lub komunikat błędu przy problemie z połączeniem).
     */
    public String fetchServerData() {
        System.out.println("Łączenie z serwerem pod adresem " + SERVER_IP + ":" + PORT + "...");
        StringBuilder response = new StringBuilder();

        // Automatyczne zamykanie gniazda i strumienia wejściowego po zakończeniu odczytu
        try (Socket socket = new Socket(SERVER_IP, PORT);
             BufferedReader reader = new BufferedReader(new InputStreamReader(socket.getInputStream()))) {

            System.out.println("Połączono z serwerem pomyślnie");
            String line;
            while ((line = reader.readLine()) != null) {
                response.append(line).append("\n");
            }
            System.out.println("Pobrano dane z serwera");

        } catch (IOException e) {
            System.err.println("Błąd połączenia z serwerem: " + e.getMessage());
            return "Błąd pobierania danych";
        }

        // Odszyfrowanie odebranego ciągu znaków po usunięciu białych znaków na końcach
        String encryptedText = response.toString().trim();
        return cipher.decrypt(encryptedText);
    }

}
