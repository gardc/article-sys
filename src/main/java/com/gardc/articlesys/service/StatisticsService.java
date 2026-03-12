package com.gardc.articlesys.service;

import com.gardc.articlesys.model.EventType;
import com.gardc.articlesys.model.StatisticsEvent;
import com.gardc.articlesys.repository.StatisticsEventRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Propagation;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@RequiredArgsConstructor
public class StatisticsService {

    private final StatisticsEventRepository statisticsEventRepository;

    @Transactional(propagation = Propagation.REQUIRES_NEW)
    public void logArticleRead(Long articleId) {
        save(EventType.ARTICLE_READ, String.valueOf(articleId));
    }

    @Transactional(propagation = Propagation.REQUIRES_NEW)
    public void logArticleDownloaded(Long articleId) {
        save(EventType.ARTICLE_DOWNLOADED, String.valueOf(articleId));
    }

    @Transactional(propagation = Propagation.REQUIRES_NEW)
    public void logCommentPosted(Long commentId) {
        save(EventType.COMMENT_POSTED, String.valueOf(commentId));
    }

    @Transactional(propagation = Propagation.REQUIRES_NEW)
    public void logSearchQuery(String query) {
        save(EventType.SEARCH_QUERY, query);
    }

    public List<StatisticsEvent> findAll() {
        return statisticsEventRepository.findAll();
    }

    private void save(EventType type, String value) {
        StatisticsEvent event = new StatisticsEvent();
        event.setType(type);
        event.setValue(value);
        statisticsEventRepository.save(event);
    }
}
