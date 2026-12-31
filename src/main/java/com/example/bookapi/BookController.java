package com.example.bookapi;

import java.io.IOException;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;
import org.springframework.web.server.ResponseStatusException;
import tools.jackson.core.JacksonException;
import tools.jackson.databind.ObjectMapper;

@RestController
@RequestMapping("/api/books")
public class BookController {

    private final BookRepository repository;
    private final ObjectMapper mapper;

    public BookController(BookRepository repository, ObjectMapper mapper) {
        this.repository = repository;
        this.mapper = mapper;
    }

    @GetMapping
    public List<Book> list() {
        return repository.findAll();
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public Book add(@RequestBody Book book) {
        requireId(book);
        if (repository.existsById(book.getId())) {
            throw new ResponseStatusException(HttpStatus.CONFLICT, "Book id already exists");
        }
        return repository.save(book);
    }

    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void delete(@PathVariable String id) {
        if (!repository.existsById(id)) {
            throw new ResponseStatusException(HttpStatus.NOT_FOUND, "Book not found");
        }
        repository.deleteById(id);
    }

    @PostMapping("/upload")
    public Map<String, List<String>> upload(@RequestParam("file") MultipartFile file) throws IOException {
        CatalogFile data;
        try (InputStream in = file.getInputStream()) {
            data = mapper.readValue(in, CatalogFile.class);
        } catch (JacksonException e) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Invalid JSON file");
        }
        if (data == null || data.catalog() == null || data.catalog().book() == null) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Expected catalog.book array");
        }
        // Check every record before saving any of them
        data.catalog().book().forEach(this::requireId);

        List<String> added = new ArrayList<>();
        List<String> skipped = new ArrayList<>();
        for (Book book : data.catalog().book()) {
            if (repository.existsById(book.getId())) {
                skipped.add(book.getId());
            } else {
                repository.save(book);
                added.add(book.getId());
            }
        }
        return Map.of("added", added, "skipped", skipped);
    }

    private void requireId(Book book) {
        if (book == null || book.getId() == null || book.getId().isBlank()) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Every book needs an id");
        }
    }
}
