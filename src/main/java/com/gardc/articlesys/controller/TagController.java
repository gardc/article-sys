package com.gardc.articlesys.controller;

import com.gardc.articlesys.dto.TagRequest;
import com.gardc.articlesys.dto.TagResponse;
import com.gardc.articlesys.service.TagService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/tags")
@RequiredArgsConstructor
@Tag(name = "Tags")
public class TagController {

    private final TagService tagService;

    @GetMapping
    @Operation(summary = "List all tags")
    public List<TagResponse> findAll() {
        return tagService.findAll();
    }

    @GetMapping("/{id}")
    @Operation(summary = "Get a tag by ID")
    public TagResponse findById(@PathVariable Long id) {
        return tagService.findById(id);
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    @Operation(summary = "Create a tag")
    public TagResponse create(@Valid @RequestBody TagRequest request) {
        return tagService.create(request);
    }

    @PutMapping("/{id}")
    @Operation(summary = "Update a tag")
    public TagResponse update(@PathVariable Long id, @Valid @RequestBody TagRequest request) {
        return tagService.update(id, request);
    }

    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    @Operation(summary = "Delete a tag")
    public void delete(@PathVariable Long id) {
        tagService.delete(id);
    }
}
