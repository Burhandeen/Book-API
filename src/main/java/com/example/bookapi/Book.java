package com.example.bookapi;

import com.fasterxml.jackson.annotation.JsonProperty;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import java.math.BigDecimal;
import java.time.LocalDate;

@Entity
public class Book {
    @Id
    private String id;              // unique key, e.g. "bk101"
    private String author;
    private String title;
    private String genre;
    private BigDecimal price;

    @JsonProperty("publish_date")   // matches the JSON field name
    private LocalDate publishDate;

    @Column(length = 1000)
    private String description;

    public String getId() { return id; }
    public void setId(String id) { this.id = id; }
    public String getAuthor() { return author; }
    public void setAuthor(String author) { this.author = author; }
    public String getTitle() { return title; }
    public void setTitle(String title) { this.title = title; }
    public String getGenre() { return genre; }
    public void setGenre(String genre) { this.genre = genre; }
    public BigDecimal getPrice() { return price; }
    public void setPrice(BigDecimal price) { this.price = price; }
    @JsonProperty("publish_date")
    public LocalDate getPublishDate() { return publishDate; }
    @JsonProperty("publish_date")
    public void setPublishDate(LocalDate publishDate) { this.publishDate = publishDate; }
    public String getDescription() { return description; }
    public void setDescription(String description) { this.description = description; }
}
