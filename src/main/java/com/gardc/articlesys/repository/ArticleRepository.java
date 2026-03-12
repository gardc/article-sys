package com.gardc.articlesys.repository;

import com.gardc.articlesys.model.Article;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.List;
import java.util.Optional;

public interface ArticleRepository extends JpaRepository<Article, Long> {

    // JOIN FETCH loads author and tags in the same query, avoiding N+1
    @Query("SELECT DISTINCT a FROM Article a JOIN FETCH a.author LEFT JOIN FETCH a.tags")
    List<Article> findAllWithAuthorAndTags();

    @Query("SELECT a FROM Article a JOIN FETCH a.author LEFT JOIN FETCH a.tags WHERE a.id = :id")
    Optional<Article> findByIdWithAuthorAndTags(@Param("id") Long id);

    @Query("SELECT COUNT(c) FROM Comment c WHERE c.article.id = :articleId")
    int countComments(@Param("articleId") Long articleId);

    /**
     * Full-text search using PostgreSQL's Norwegian text search configuration.
     * Returns article IDs ranked by relevance so the caller can fetch entities.
     */
    @Query(value = """
        SELECT id FROM article
        WHERE search_vector @@ plainto_tsquery('norwegian', :query)
        ORDER BY ts_rank(search_vector, plainto_tsquery('norwegian', :query)) DESC
        """, nativeQuery = true)
    List<Long> findIdsByFullTextSearch(@Param("query") String query);
}
