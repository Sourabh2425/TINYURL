package com._rabh.url_shortener.repository;

import com._rabh.url_shortener.entity.Click;
import io.lettuce.core.dynamic.annotation.Param;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.List;
@Repository
public interface ClickRepository extends JpaRepository<Click, Long> {

    @Query("SELECT c.urlId, COUNT(c) FROM Click c where c.urlId in :urlIds GROUP BY c.urlId")
    List<Object[]> countByUrlIds(@Param("urlIds") List<Long> urlIds);
}
