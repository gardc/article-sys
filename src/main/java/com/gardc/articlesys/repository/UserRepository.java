package com.gardc.articlesys.repository;

import com.gardc.articlesys.model.AppUser;
import org.springframework.data.jpa.repository.JpaRepository;

public interface UserRepository extends JpaRepository<AppUser, Long> {
}
