package com.example.demo.service;

import com.example.demo.model.Film;
import com.example.demo.repository.FilmRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class FilmService {
    private final FilmRepository repo;

    public FilmService(FilmRepository repo) {
        this.repo = repo;
    }

    public List<Film> getAll() {
        return repo.findAll();
    }

    public Film getById(int id) {
        return repo.findById(id);
    }

    public void add(Film film) {
        repo.create(film);
    }

    public void update(int id, Film film) {
        repo.update(id, film);
    }

    public void delete(int id) {
        repo.delete(id);
    }
}
