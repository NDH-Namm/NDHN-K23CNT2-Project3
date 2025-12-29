package com.ndhn.toystore.service;

import com.ndhn.toystore.model.dto.NewsDTO;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import java.util.List;

public interface NewsService {

    // Basic CRUD operations
    List<NewsDTO> findAll();
    Page<NewsDTO> findAll(Pageable pageable);
    NewsDTO findById(Long id);
    NewsDTO save(NewsDTO newsDTO);
    NewsDTO update(Long id, NewsDTO newsDTO);
    void delete(Long id);

    // Additional operations
    List<NewsDTO> findByPublished(boolean published);
    Page<NewsDTO> findByPublished(boolean published, Pageable pageable);
    List<NewsDTO> findByCategoryId(Long categoryId);
    Page<NewsDTO> findByCategoryIdAndPublished(Long categoryId, boolean published, Pageable pageable);
    List<NewsDTO> searchByTitle(String keyword);
    Page<NewsDTO> searchByTitleAndPublished(String keyword, boolean published, Pageable pageable);

    // View management
    void incrementViewCount(Long newsId);
    List<NewsDTO> getTopViewedNews(int limit);

    // Statistics
    long countAllNews();
    long countPublishedNews();
    long countByCategoryId(Long categoryId);
}