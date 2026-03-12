package com.gardc.articlesys.controller;

import com.gardc.articlesys.dto.ArticleRequest;
import com.gardc.articlesys.dto.ArticleResponse;
import com.gardc.articlesys.service.ArticleService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/articles")
@RequiredArgsConstructor
@Tag(name = "Articles")
public class ArticleController {

    private final ArticleService articleService;

    @GetMapping
    @Operation(summary = "List all articles")
    public List<ArticleResponse> findAll() {
        return articleService.findAll();
    }

    @GetMapping("/{id}")
    @Operation(summary = "Get an article by ID")
    public ArticleResponse findById(@PathVariable Long id) {
        return articleService.findById(id);
    }

    @GetMapping("/search")
    @Operation(summary = "Full-text search articles (Norwegian language support)")
    public List<ArticleResponse> search(@RequestParam String q) {
        return articleService.search(q);
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    @Operation(summary = "Create an article")
    public ArticleResponse create(@Valid @RequestBody ArticleRequest request) {
        return articleService.create(request);
    }

    @PutMapping("/{id}")
    @Operation(summary = "Update an article")
    public ArticleResponse update(@PathVariable Long id, @Valid @RequestBody ArticleRequest request) {
        return articleService.update(id, request);
    }

    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    @Operation(summary = "Delete an article")
    public void delete(@PathVariable Long id) {
        articleService.delete(id);
    }
}
