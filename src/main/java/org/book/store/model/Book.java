package org.book.store.model;

import jakarta.persistence.*;
import org.antlr.v4.runtime.misc.NotNull;

@Entity
public class Book {
    @Id
    @GeneratedValue(strategy = GenerationType.AUTO )
    private int id;
    private String title;

    @Transient
    private String author_name;

    @ManyToOne
    @JoinColumn(name = "genre_id")
    private Genre genre;

    private String description;
    private byte[] image;

    public Book() {
    }

    public Book(String title, String author_name, Genre genre, String description, byte[] image) {
        this.title = title;
        this.author_name = author_name;
        this.genre = genre;
        this.description = description;
        this.image = image;
    }

    public long getId() {
        return id;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public String getAuthor() {
        return author_name;
    }

    public void setAuthor(String author_name) {
        this.author_name = author_name;
    }

    public Genre getGenre() {
        return genre;
    }

    public void setGenre(Genre genre) {
        this.genre = genre;
    }

    public byte[] getImage() {
        return image;
    }

    public void setImage(byte[] image) {
        this.image = image;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }
}
