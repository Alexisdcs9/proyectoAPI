package com.example.demo.dto;

import com.example.demo.model.Game;
import org.springframework.stereotype.Component;

import java.util.List;

@Component
public class GameMapper {

    public Game peticion(GameCreateRequest gcr) {
        return new Game(null, gcr.title(),gcr.genre());
    }

    public GameCreateResponse peticionResponse(Game g) {
        return new GameCreateResponse(g.getId(), g.getTitle(), g.getGenre());
    }

    public List<GameCreateResponse> peticionResponse(List<Game> g) {
        return g.stream().map(this::peticionResponse).toList();
    }


}
