package com.example.demo.service;

import com.example.demo.model.Game;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@Service
public class GameService {

    private List<Game> games = new ArrayList<>();

    private Integer nextId = 1;

    public GameService() {

        games.add(new Game(1,"Elden ring","RPG"));
        games.add(new Game(2,"Minecraft","Sandbox"));
        games.add(new Game(3,"Hollow Knight","Metroidvania"));
        nextId++;
    }

    public List<Game> findAll() {
        return games;
    }
    public Optional<Game> findById(Integer id) {
        for (Game game : games) {
            if (game.getId().equals(id)) {
                return Optional.of(game);
            }
        }
        return Optional.empty();
    }

    public Game createGame(Game game) {
        game.setId(nextId++);
        games.add(game);
        return game;
    }

    public Optional<Game> updateGame(Integer id, Game game) {
        Optional<Game> existing = findById(id);
        if (existing.isPresent()) {
            Game actualizado = existing.get();
            actualizado.setTitle(game.getTitle());
            actualizado.setGenre(game.getGenre());
            return Optional.of(actualizado);
        }
        return Optional.empty();

    }

    public Optional<Game> deleteGame(Integer id) {
        Optional<Game> existing = findById(id);
        if (existing.isPresent()) {
            games.remove(existing.get());
            return existing;
        }
        return Optional.empty();
    }



}
