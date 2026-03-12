package com.gardc.articlesys.repository;

import com.gardc.articlesys.model.Tag;
import org.springframework.data.jpa.repository.JpaRepository;

public interface TagRepository extends JpaRepository<Tag, Long> {
}
