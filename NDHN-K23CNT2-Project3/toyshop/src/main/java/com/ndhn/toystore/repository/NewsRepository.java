package com.ndhn.toystore.repository;

import com.ndhn.toystore.model.entities.News;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface NewsRepository extends JpaRepository<News, Long> {

    Page<News> findByPublished(boolean published, Pageable pageable);

    Page<News> findByCategoryIdAndPublished(Long categoryId, boolean published, Pageable pageable);

    List<News> findByCategoryId(Long categoryId);

    @Query("SELECT n FROM News n WHERE LOWER(n.title) LIKE LOWER(CONCAT('%', :keyword, '%'))")
    List<News> searchByTitle(@Param("keyword") String keyword);

    @Query("SELECT n FROM News n WHERE LOWER(n.title) LIKE LOWER(CONCAT('%', :keyword, '%')) AND n.published = :published")
    Page<News> searchByTitleAndPublished(@Param("keyword") String keyword,
                                         @Param("published") boolean published,
                                         Pageable pageable);

    @Query("SELECT n FROM News n WHERE n.published = true ORDER BY n.viewCount DESC")
    List<News> findTopViewedNews(Pageable pageable);
}