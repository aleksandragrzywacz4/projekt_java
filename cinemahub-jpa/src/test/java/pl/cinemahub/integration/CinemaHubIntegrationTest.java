package pl.cinemahub.integration;

import com.fasterxml.jackson.databind.ObjectMapper;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.http.HttpHeaders;
import org.springframework.http.MediaType;
import pl.cinemahub.model.Film;
import pl.cinemahub.model.Sala;

import static org.assertj.core.api.Assertions.assertThat;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.test.web.servlet.MockMvc;
import pl.cinemahub.model.User;
import pl.cinemahub.repository.FilmRepository;
import pl.cinemahub.repository.SalaRepository;
import pl.cinemahub.repository.UserRepository;

import java.nio.charset.StandardCharsets;
import java.util.Base64;

@SpringBootTest
@AutoConfigureMockMvc
class CinemaHubIntegrationTest {
    @Autowired protected MockMvc mvc;
    @Autowired protected ObjectMapper mapper;
    @Autowired protected FilmRepository films;
    @Autowired protected SalaRepository rooms;
    @Autowired protected UserRepository users;
    @Autowired private PasswordEncoder encoder;

    @BeforeEach
    void prepareDatabase() {
        films.deleteAll();
        rooms.deleteAll();
        users.deleteAll();
        users.saveAndFlush(new User("integration-admin", encoder.encode("test-password"), "ADMIN"));
    }

    protected String basic(String username, String password) {
        return "Basic " + Base64.getEncoder().encodeToString(
                (username + ":" + password).getBytes(StandardCharsets.UTF_8));
    }

    protected String admin() {
        return basic("integration-admin", "test-password");
    }

    @Test
    void shouldSaveFilmThroughApi() throws Exception {
        Film film = new Film(null, "Gladiator", "Akcja", 120, true);

        mvc.perform(post("/api/filmy")
                        .header(HttpHeaders.AUTHORIZATION, admin())
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(mapper.writeValueAsString(film)))
                .andExpect(status().isOk());

        assertThat(films.findAll()).singleElement()
                .extracting(Film::getTytul).isEqualTo("Gladiator");
    }

    @Test
    void shouldReadFilmFromDatabaseThroughApi() throws Exception {
        Film film = films.saveAndFlush(new Film(null, "Gladiator", "Akcja", 120, true));

        mvc.perform(get("/api/filmy/" + film.getId()))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.tytul").value("Gladiator"))
                .andExpect(jsonPath("$.czasTrwaniaMinuty").value(120));
    }

    @Test
    void shouldSaveRoomThroughApi() throws Exception {
        Sala sala = new Sala(null, "Sala A", 80, true);

        mvc.perform(post("/api/sale")
                        .header(HttpHeaders.AUTHORIZATION, admin())
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(mapper.writeValueAsString(sala)))
                .andExpect(status().isOk());

        assertThat(rooms.findAll()).singleElement()
                .extracting(Sala::getNazwa).isEqualTo("Sala A");
    }

    @Test
    void shouldDeleteRoomThroughApi() throws Exception {
        Sala sala = rooms.saveAndFlush(new Sala(null, "Sala A", 80, true));

        mvc.perform(delete("/api/sale/" + sala.getId())
                        .header(HttpHeaders.AUTHORIZATION, admin()))
                .andExpect(status().isNoContent());

        assertThat(rooms.findById(sala.getId())).isEmpty();
    }

    @Test
    void shouldReadRoomFromDatabaseThroughApi() throws Exception {
        Sala sala = rooms.saveAndFlush(new Sala(null, "Sala B", 100, true));

        mvc.perform(get("/api/sale/" + sala.getId()))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.nazwa").value("Sala B"))
                .andExpect(jsonPath("$.liczbaMiejsc").value(100));
    }

    @Test
    void shouldRejectAddingFilmWithoutLogin() throws Exception {
        Film film = new Film(null, "Gladiator", "Akcja", 120, true);

        mvc.perform(post("/api/filmy")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(mapper.writeValueAsString(film)))
                .andExpect(status().isUnauthorized());

        assertThat(films.count()).isZero();
    }
}
