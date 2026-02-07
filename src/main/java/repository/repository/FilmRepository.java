package com.example.demo.repository;

import com.example.demo.model.Film;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.RowMapper;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public class FilmRepository {
    private final JdbcTemplate jdbc;

    public FilmRepository(JdbcTemplate jdbc) {
        this.jdbc = jdbc;
    }

    private final RowMapper<Film> mapper = (rs, rowNum) ->
            new Film(
                    rs.getInt("id"),
                    rs.getString("title"),
                    rs.getString("genre"),
                    rs.getInt("duration")
            );

    public List<Film> findAll() {
        return jdbc.query("SELECT * FROM film ORDER BY id", mapper);
    }

    public Film findById(int id) {
        return jdbc.queryForObject("SELECT * FROM film WHERE id = ?", mapper, id);
    }

    public int create(Film film) {
        return jdbc.update(
                "INSERT INTO film(title, genre, duration) VALUES (?, ?, ?)",
                film.getTitle(), film.getGenre(), film.getDuration()
        );
    }

    public int update(int id, Film film) {
        return jdbc.update(
                "UPDATE film SET title = ?, genre = ?, duration = ? WHERE id = ?",
                film.getTitle(), film.getGenre(), film.getDuration(), id
        );
    }

    public int delete(int id) {
        return jdbc.update("DELETE FROM film WHERE id = ?", id);
    }
}
