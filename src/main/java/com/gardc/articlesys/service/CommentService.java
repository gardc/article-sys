package com.gardc.articlesys.service;

import com.gardc.articlesys.dto.CommentRequest;
import com.gardc.articlesys.dto.CommentResponse;
import com.gardc.articlesys.model.Article;
import com.gardc.articlesys.model.AppUser;
import com.gardc.articlesys.model.Comment;
import com.gardc.articlesys.repository.ArticleRepository;
import com.gardc.articlesys.repository.CommentRepository;
import com.gardc.articlesys.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@RequiredArgsConstructor
public class CommentService {

    private final CommentRepository commentRepository;
    private final ArticleRepository articleRepository;
    private final UserRepository userRepository;
    private final StatisticsService statisticsService;

    public List<CommentResponse> findByArticleId(Long articleId) {
        return commentRepository.findByArticleId(articleId).stream()
                .map(CommentResponse::from)
                .toList();
    }

    public CommentResponse findById(Long id) {
        return commentRepository.findById(id)
                .map(CommentResponse::from)
                .orElseThrow(() -> new IllegalArgumentException("Comment not found: " + id));
    }

    @Transactional
    public CommentResponse create(Long articleId, CommentRequest request) {
        Article article = articleRepository.findById(articleId)
                .orElseThrow(() -> new IllegalArgumentException("Article not found: " + articleId));
        AppUser author = userRepository.findById(request.authorId())
                .orElseThrow(() -> new IllegalArgumentException("User not found: " + request.authorId()));

        Comment comment = new Comment();
        comment.setArticle(article);
        comment.setAuthor(author);
        comment.setText(request.text());

        Comment saved = commentRepository.save(comment);
        statisticsService.logCommentPosted(saved.getId());
        return CommentResponse.from(saved);
    }

    @Transactional
    public CommentResponse update(Long id, CommentRequest request) {
        Comment comment = commentRepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("Comment not found: " + id));
        comment.setText(request.text());
        return CommentResponse.from(commentRepository.save(comment));
    }

    @Transactional
    public void delete(Long id) {
        commentRepository.deleteById(id);
    }
}
