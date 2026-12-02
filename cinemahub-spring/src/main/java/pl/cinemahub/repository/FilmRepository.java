package pl.cinemahub.repository;

import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.RowMapper;
import org.springframework.stereotype.Repository;
import pl.cinemahub.model.Film;

import java.util.List;
import java.util.Optional;

/**
 * Zapewnia dostęp do tabeli filmy przez JdbcTemplate i mapuje wyniki SQL na obiekty Film.
 */
@Repository
public class FilmRepository {

    private final JdbcTemplate jdbcTemplate;

    public FilmRepository(JdbcTemplate jdbcTemplate) {
        this.jdbcTemplate = jdbcTemplate;
    }

    private final RowMapper<Film> filmRowMapper = (rs, rowNum) ->
            new Film(
                    rs.getLong("id"),
                    rs.getString("tytul"),
                    rs.getString("gatunek"),
                    rs.getInt("czas_trwania_minuty"),
                    rs.getBoolean("aktywny")
            );

    public int add(Film film) {
        String sql = """
                INSERT INTO filmy (tytul, gatunek, czas_trwania_minuty, aktywny)
                VALUES (?, ?, ?, ?)
                """;

        return jdbcTemplate.update(sql,
                film.getTytul(),
                film.getGatunek(),
                film.getCzasTrwaniaMinuty(),
                film.isAktywny());
    }

    public List<Film> findAll() {
        String sql = "SELECT * FROM filmy";
        return jdbcTemplate.query(sql, filmRowMapper);
    }

    public Optional<Film> findById(Long id) {
        String sql = "SELECT * FROM filmy WHERE id = ?";

        return jdbcTemplate.query(sql, filmRowMapper, id)
                .stream()
                .findFirst();
    }

    public int update(Film film) {
        String sql = """
                UPDATE filmy
                SET tytul = ?, gatunek = ?, czas_trwania_minuty = ?, aktywny = ?
                WHERE id = ?
                """;

        return jdbcTemplate.update(sql,
                film.getTytul(),
                film.getGatunek(),
                film.getCzasTrwaniaMinuty(),
                film.isAktywny(),
                film.getId());
    }

    public int softDelete(Long id) {
        String sql = "UPDATE filmy SET aktywny = FALSE WHERE id = ?";
        return jdbcTemplate.update(sql, id);
    }

    public int hardDelete(Long id) {
        String sql = "DELETE FROM filmy WHERE id = ?";
        return jdbcTemplate.update(sql, id);
    }
}
