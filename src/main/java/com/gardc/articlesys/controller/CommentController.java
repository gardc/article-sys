package com.gardc.articlesys.controller;

import com.gardc.articlesys.dto.CommentRequest;
import com.gardc.articlesys.dto.CommentResponse;
import com.gardc.articlesys.service.CommentService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequiredArgsConstructor
@Tag(name = "Comments")
public class CommentController {

    private final CommentService commentService;

    @GetMapping("/articles/{articleId}/comments")
    @Operation(summary = "List comments for an article")
    public List<CommentResponse> findByArticle(@PathVariable Long articleId) {
        return commentService.findByArticleId(articleId);
    }

    @GetMapping("/comments/{id}")
    @Operation(summary = "Get a comment by ID")
    public CommentResponse findById(@PathVariable Long id) {
        return commentService.findById(id);
    }

    @PostMapping("/articles/{articleId}/comments")
    @ResponseStatus(HttpStatus.CREATED)
    @Operation(summary = "Add a comment to an article")
    public CommentResponse create(@PathVariable Long articleId, @Valid @RequestBody CommentRequest request) {
        return commentService.create(articleId, request);
    }

    @PutMapping("/comments/{id}")
    @Operation(summary = "Update a comment")
    public CommentResponse update(@PathVariable Long id, @Valid @RequestBody CommentRequest request) {
        return commentService.update(id, request);
    }

    @DeleteMapping("/comments/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    @Operation(summary = "Delete a comment")
    public void delete(@PathVariable Long id) {
        commentService.delete(id);
    }
}
