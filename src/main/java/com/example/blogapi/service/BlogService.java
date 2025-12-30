package com.example.blogapi.service;

import com.example.blogapi.model.Blog;
import com.example.blogapi.repository.BlogRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class BlogService {
    private final BlogRepository repo;

    public BlogService(BlogRepository repo) {
        this.repo = repo;
    }

    public List<Blog> findAll() { return repo.findAll(); }
    public Optional<Blog> findById(Long id) { return repo.findById(id); }
    public Blog save(Blog b) { return repo.save(b); }
    public void delete(Long id) { repo.deleteById(id); }
}
