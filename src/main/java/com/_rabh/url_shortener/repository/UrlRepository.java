package com._rabh.url_shortener.repository;

import com._rabh.url_shortener.entity.Url;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;
@Repository
public interface UrlRepository extends JpaRepository<Url,Long> {
    Optional<Url> findByShortCode(String shortCode);
    Optional<Url> findByIdAndUserId(Long id, Long userId);
    List<Url> findByUserIdOrderByCreatedAtDesc(Long userId);
}
