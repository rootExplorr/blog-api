package com.example.blogapi.controller;

import com.example.blogapi.model.Blog;
import com.example.blogapi.model.ContentBlock;
import com.example.blogapi.service.BlogService;
import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.time.Instant;
import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/api/blogs")
@CrossOrigin(origins = "*")
public class BlogController {
    private final BlogService service;
    private final ObjectMapper mapper = new ObjectMapper();

    public BlogController(BlogService service) {
        this.service = service;
    }

    @GetMapping
    public List<Blog> list() {
        return service.findAll();
    }

    @GetMapping("/{id}")
    public ResponseEntity<Blog> get(@PathVariable Long id) {
        Optional<Blog> b = service.findById(id);
        return b.map(ResponseEntity::ok).orElseGet(() -> ResponseEntity.notFound().build());
    }

    @PostMapping
    public ResponseEntity<Blog> create(@RequestBody BlogRequest req) {
        try {
            String contentJson = mapper.writeValueAsString(req.getContent());
            Blog b = new Blog(req.getTitle(), contentJson, req.getAuthor(), Instant.now());
            Blog saved = service.save(b);
            return ResponseEntity.ok(saved);
        } catch (Exception ex) {
            return ResponseEntity.badRequest().build();
        }
    }

    @PutMapping("/{id}")
    public ResponseEntity<Blog> update(@PathVariable Long id, @RequestBody BlogRequest req) {
        Optional<Blog> existing = service.findById(id);
        if (!existing.isPresent()) return ResponseEntity.notFound().build();
        Blog b = existing.get();
        b.setTitle(req.getTitle());
        b.setAuthor(req.getAuthor());
        try {
            b.setContentJson(mapper.writeValueAsString(req.getContent()));
        } catch (Exception ex) {
            // ignore
        }
        Blog saved = service.save(b);
        return ResponseEntity.ok(saved);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        service.delete(id);
        return ResponseEntity.noContent().build();
    }

    // Request DTO
    public static class BlogRequest {
        private String title;
        private String author;
        private List<ContentBlock> content;

        public BlogRequest() {}

        public String getTitle() { return title; }
        public void setTitle(String title) { this.title = title; }

        public String getAuthor() { return author; }
        public void setAuthor(String author) { this.author = author; }

        public List<ContentBlock> getContent() { return content; }
        public void setContent(List<ContentBlock> content) { this.content = content; }
    }
}
