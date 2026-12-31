package com.example.bookapi;

import java.util.List;

/** Mirrors the file layout: { "catalog": { "book": [ ... ] } } */
public record CatalogFile(Catalog catalog) {
    public record Catalog(List<Book> book) {
    }
}
