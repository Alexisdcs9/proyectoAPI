package com.example.demo.model;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

public class Game {

    private Integer id;

    @NotBlank(message = "El título es obligatorio")
    @Size(min = 5, max = 15, message = "El título debe tener entre 5 y 15 caracteres")
    private String title;

    @NotBlank(message = "El género es obligatorio")
    @Size(min = 2, max = 12, message = "El género debe tener entre 2 y 12 caracteres")
    private String genre;

    public Game() {
    }

    public Game(Integer id, String title, String genre) {
        this.id = id;
        this.title = title;
        this.genre = genre;
    }

    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public String getGenre() {
        return genre;
    }

    public void setGenre(String genre) {
        this.genre = genre;
    }
}