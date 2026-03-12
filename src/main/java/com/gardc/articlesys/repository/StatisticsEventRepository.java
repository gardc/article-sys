package com.gardc.articlesys.repository;

import com.gardc.articlesys.model.StatisticsEvent;
import org.springframework.data.jpa.repository.JpaRepository;

public interface StatisticsEventRepository extends JpaRepository<StatisticsEvent, Long> {
}
