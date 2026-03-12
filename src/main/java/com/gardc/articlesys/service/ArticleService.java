package com.gardc.articlesys.service;

import com.gardc.articlesys.dto.ArticleRequest;
import com.gardc.articlesys.dto.ArticleResponse;
import com.gardc.articlesys.model.AppUser;
import com.gardc.articlesys.model.Article;
import com.gardc.articlesys.model.Tag;
import com.gardc.articlesys.repository.ArticleRepository;
import com.gardc.articlesys.repository.TagRepository;
import com.gardc.articlesys.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.*;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class ArticleService {

    private final ArticleRepository articleRepository;
    private final UserRepository userRepository;
    private final TagRepository tagRepository;
    private final StatisticsService statisticsService;

    @Transactional(readOnly = true)
    public List<ArticleResponse> findAll() {
        return articleRepository.findAllWithAuthorAndTags().stream()
                .map(a -> ArticleResponse.from(a, articleRepository.countComments(a.getId())))
                .toList();
    }

    @Transactional
    public ArticleResponse findById(Long id) {
        Article article = articleRepository.findByIdWithAuthorAndTags(id)
                .orElseThrow(() -> new IllegalArgumentException("Article not found: " + id));
        statisticsService.logArticleRead(id);
        return ArticleResponse.from(article, articleRepository.countComments(id));
    }

    @Transactional
    public ArticleResponse create(ArticleRequest request) {
        AppUser author = userRepository.findById(request.authorId())
                .orElseThrow(() -> new IllegalArgumentException("User not found: " + request.authorId()));

        Article article = new Article();
        article.setAuthor(author);
        article.setText(request.text());
        article.setRequiredAccess(request.requiredAccess());
        article.setTags(resolveTags(request.tagIds()));

        Article saved = articleRepository.save(article);
        return ArticleResponse.from(saved, 0);
    }

    @Transactional
    public ArticleResponse update(Long id, ArticleRequest request) {
        Article article = articleRepository.findByIdWithAuthorAndTags(id)
                .orElseThrow(() -> new IllegalArgumentException("Article not found: " + id));

        article.setText(request.text());
        article.setRequiredAccess(request.requiredAccess());
        article.setTags(resolveTags(request.tagIds()));

        return ArticleResponse.from(articleRepository.save(article), articleRepository.countComments(id));
    }

    @Transactional
    public void delete(Long id) {
        articleRepository.deleteById(id);
    }

    /**
     * Full-text search using PostgreSQL Norwegian language configuration.
     * Results are ordered by relevance rank.
     */
    @Transactional(readOnly = true)
    public List<ArticleResponse> search(String query) {
        statisticsService.logSearchQuery(query);

        List<Long> ids = articleRepository.findIdsByFullTextSearch(query);
        if (ids.isEmpty()) return List.of();

        Map<Long, Article> byId = articleRepository.findAllById(ids).stream()
                .collect(Collectors.toMap(Article::getId, a -> a));

        // Preserve rank order from FTS query
        return ids.stream()
                .map(byId::get)
                .filter(Objects::nonNull)
                .map(a -> ArticleResponse.from(a, articleRepository.countComments(a.getId())))
                .toList();
    }

    private Set<Tag> resolveTags(Set<Long> tagIds) {
        if (tagIds == null || tagIds.isEmpty()) return new HashSet<>();
        return new HashSet<>(tagRepository.findAllById(tagIds));
    }
}
