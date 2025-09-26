package org.book.store.model;

import jakarta.persistence.*;

@Entity
public class Genre {
    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    private int genre_id;
    private String genre_title;
    private byte[] coverImage;

    public Genre() {
    }

    public Genre(String genre_title, byte[] coverImage) {
        this.genre_title = genre_title;
        this.coverImage = coverImage;
    }

    public String getTitle() {
        return genre_title;
    }

    public int getId() {
        return genre_id;
    }

    public void setTitle(String title) {
        this.genre_title = title;
    }

    public byte[] getCoverImage() {
        return coverImage;
    }

    public void setCoverImage(byte[] coverImage) {
        this.coverImage = coverImage;
    }
}
