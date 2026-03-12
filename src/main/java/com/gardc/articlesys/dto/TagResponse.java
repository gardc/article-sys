package com.gardc.articlesys.dto;

import com.gardc.articlesys.model.Tag;
import com.gardc.articlesys.model.TagType;

public record TagResponse(Long id, String name, TagType type) {

    public static TagResponse from(Tag tag) {
        return new TagResponse(tag.getId(), tag.getName(), tag.getType());
    }
}
