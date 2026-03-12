package com.gardc.articlesys.service;

import com.gardc.articlesys.dto.TagRequest;
import com.gardc.articlesys.dto.TagResponse;
import com.gardc.articlesys.model.Tag;
import com.gardc.articlesys.repository.TagRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@RequiredArgsConstructor
public class TagService {

    private final TagRepository tagRepository;

    public List<TagResponse> findAll() {
        return tagRepository.findAll().stream().map(TagResponse::from).toList();
    }

    public TagResponse findById(Long id) {
        return tagRepository.findById(id)
                .map(TagResponse::from)
                .orElseThrow(() -> new IllegalArgumentException("Tag not found: " + id));
    }

    @Transactional
    public TagResponse create(TagRequest request) {
        Tag tag = new Tag();
        tag.setName(request.name());
        tag.setType(request.type());
        return TagResponse.from(tagRepository.save(tag));
    }

    @Transactional
    public TagResponse update(Long id, TagRequest request) {
        Tag tag = tagRepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("Tag not found: " + id));
        tag.setName(request.name());
        tag.setType(request.type());
        return TagResponse.from(tagRepository.save(tag));
    }

    @Transactional
    public void delete(Long id) {
        tagRepository.deleteById(id);
    }
}
