package com.ndhn.toystore.service.impl;

import com.ndhn.toystore.model.dto.NewsDTO;
import com.ndhn.toystore.model.entities.News;
import com.ndhn.toystore.model.entities.NewsCategory;
import com.ndhn.toystore.model.mapper.NewsMapper;
import com.ndhn.toystore.repository.NewsCategoryRepository;
import com.ndhn.toystore.repository.NewsRepository;
import com.ndhn.toystore.service.NewsService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
@Slf4j
public class NewsServiceImpl implements NewsService {

    private final NewsRepository newsRepository;
    private final NewsCategoryRepository newsCategoryRepository;
    private final NewsMapper newsMapper;

    @Override
    @Transactional(readOnly = true)
    public List<NewsDTO> findAll() {
        try {
            List<News> newsList = newsRepository.findAll();
            return newsList.stream()
                    .map(newsMapper::toDTO)
                    .collect(Collectors.toList());
        } catch (Exception e) {
            log.error("Error finding all news", e);
            throw new RuntimeException("Lỗi khi lấy danh sách tin tức", e);
        }
    }

    @Override
    @Transactional(readOnly = true)
    public Page<NewsDTO> findAll(Pageable pageable) {
        try {
            Page<News> newsPage = newsRepository.findAll(pageable);
            return newsPage.map(newsMapper::toDTO);
        } catch (Exception e) {
            log.error("Error finding all news with pagination", e);
            throw new RuntimeException("Lỗi khi lấy danh sách tin tức", e);
        }
    }

    @Override
    @Transactional(readOnly = true)
    public NewsDTO findById(Long id) {
        try {
            News news = newsRepository.findById(id)
                    .orElseThrow(() -> new RuntimeException("Không tìm thấy tin tức với ID: " + id));
            return newsMapper.toDTO(news);
        } catch (Exception e) {
            log.error("Error finding news by id: {}", id, e);
            throw new RuntimeException("Lỗi khi lấy thông tin tin tức", e);
        }
    }

    @Override
    @Transactional
    public NewsDTO save(NewsDTO newsDTO) {
        try {
            // Get category if provided
            NewsCategory category = null;
            if (newsDTO.getCategoryId() != null) {
                category = newsCategoryRepository.findById(newsDTO.getCategoryId())
                        .orElseThrow(() -> new RuntimeException("Không tìm thấy danh mục tin tức với ID: " + newsDTO.getCategoryId()));
            }

            News news = newsMapper.toEntity(newsDTO, category);
            News savedNews = newsRepository.save(news);
            return newsMapper.toDTO(savedNews);
        } catch (Exception e) {
            log.error("Error saving news", e);
            throw new RuntimeException("Lỗi khi lưu tin tức", e);
        }
    }

    @Override
    @Transactional
    public NewsDTO update(Long id, NewsDTO newsDTO) {
        try {
            News existingNews = newsRepository.findById(id)
                    .orElseThrow(() -> new RuntimeException("Không tìm thấy tin tức với ID: " + id));

            // Get category if provided
            NewsCategory category = null;
            if (newsDTO.getCategoryId() != null) {
                category = newsCategoryRepository.findById(newsDTO.getCategoryId())
                        .orElseThrow(() -> new RuntimeException("Không tìm thấy danh mục tin tức với ID: " + newsDTO.getCategoryId()));
            }

            newsMapper.updateEntity(existingNews, newsDTO, category);
            News updatedNews = newsRepository.save(existingNews);
            return newsMapper.toDTO(updatedNews);
        } catch (Exception e) {
            log.error("Error updating news with id: {}", id, e);
            throw new RuntimeException("Lỗi khi cập nhật tin tức", e);
        }
    }

    @Override
    @Transactional
    public void delete(Long id) {
        try {
            News news = newsRepository.findById(id)
                    .orElseThrow(() -> new RuntimeException("Không tìm thấy tin tức với ID: " + id));

            newsRepository.delete(news);
        } catch (Exception e) {
            log.error("Error deleting news with id: {}", id, e);
            throw new RuntimeException("Lỗi khi xóa tin tức", e);
        }
    }

    @Override
    @Transactional(readOnly = true)
    public List<NewsDTO> findByPublished(boolean published) {
        try {
            List<News> newsList = newsRepository.findByPublished(published, Pageable.unpaged()).getContent();
            return newsList.stream()
                    .map(newsMapper::toDTO)
                    .collect(Collectors.toList());
        } catch (Exception e) {
            log.error("Error finding news by published status: {}", published, e);
            throw new RuntimeException("Lỗi khi lấy tin tức theo trạng thái", e);
        }
    }

    @Override
    @Transactional(readOnly = true)
    public Page<NewsDTO> findByPublished(boolean published, Pageable pageable) {
        try {
            Page<News> newsPage = newsRepository.findByPublished(published, pageable);
            return newsPage.map(newsMapper::toDTO);
        } catch (Exception e) {
            log.error("Error finding news by published status with pagination: {}", published, e);
            throw new RuntimeException("Lỗi khi lấy tin tức theo trạng thái", e);
        }
    }

    @Override
    @Transactional(readOnly = true)
    public List<NewsDTO> findByCategoryId(Long categoryId) {
        try {
            List<News> newsList = newsRepository.findByCategoryId(categoryId);
            return newsList.stream()
                    .map(newsMapper::toDTO)
                    .collect(Collectors.toList());
        } catch (Exception e) {
            log.error("Error finding news by category id: {}", categoryId, e);
            throw new RuntimeException("Lỗi khi lấy tin tức theo danh mục", e);
        }
    }

    @Override
    @Transactional(readOnly = true)
    public Page<NewsDTO> findByCategoryIdAndPublished(Long categoryId, boolean published, Pageable pageable) {
        try {
            Page<News> newsPage = newsRepository.findByCategoryIdAndPublished(categoryId, published, pageable);
            return newsPage.map(newsMapper::toDTO);
        } catch (Exception e) {
            log.error("Error finding news by category and published status: {}, {}", categoryId, published, e);
            throw new RuntimeException("Lỗi khi lấy tin tức theo danh mục và trạng thái", e);
        }
    }

    @Override
    @Transactional(readOnly = true)
    public List<NewsDTO> searchByTitle(String keyword) {
        try {
            List<News> newsList = newsRepository.searchByTitle(keyword);
            return newsList.stream()
                    .map(newsMapper::toDTO)
                    .collect(Collectors.toList());
        } catch (Exception e) {
            log.error("Error searching news by title keyword: {}", keyword, e);
            throw new RuntimeException("Lỗi khi tìm kiếm tin tức", e);
        }
    }

    @Override
    @Transactional(readOnly = true)
    public Page<NewsDTO> searchByTitleAndPublished(String keyword, boolean published, Pageable pageable) {
        try {
            Page<News> newsPage = newsRepository.searchByTitleAndPublished(keyword, published, pageable);
            return newsPage.map(newsMapper::toDTO);
        } catch (Exception e) {
            log.error("Error searching news by title and published status: {}, {}", keyword, published, e);
            throw new RuntimeException("Lỗi khi tìm kiếm tin tức", e);
        }
    }

    @Override
    @Transactional
    public void incrementViewCount(Long newsId) {
        try {
            News news = newsRepository.findById(newsId)
                    .orElseThrow(() -> new RuntimeException("Không tìm thấy tin tức với ID: " + newsId));

            news.setViewCount(news.getViewCount() + 1);
            newsRepository.save(news);
        } catch (Exception e) {
            log.error("Error incrementing view count for news id: {}", newsId, e);
            throw new RuntimeException("Lỗi khi cập nhật lượt xem", e);
        }
    }

    @Override
    @Transactional(readOnly = true)
    public List<NewsDTO> getTopViewedNews(int limit) {
        try {
            Pageable pageable = Pageable.ofSize(limit);
            List<News> newsList = newsRepository.findTopViewedNews(pageable);
            return newsList.stream()
                    .map(newsMapper::toDTO)
                    .collect(Collectors.toList());
        } catch (Exception e) {
            log.error("Error getting top viewed news with limit: {}", limit, e);
            throw new RuntimeException("Lỗi khi lấy tin tức xem nhiều", e);
        }
    }

    @Override
    @Transactional(readOnly = true)
    public long countAllNews() {
        try {
            return newsRepository.count();
        } catch (Exception e) {
            log.error("Error counting news", e);
            throw new RuntimeException("Lỗi khi đếm số lượng tin tức", e);
        }
    }

    @Override
    @Transactional(readOnly = true)
    public long countPublishedNews() {
        try {
            return newsRepository.findByPublished(true, Pageable.unpaged()).getTotalElements();
        } catch (Exception e) {
            log.error("Error counting published news", e);
            throw new RuntimeException("Lỗi khi đếm số lượng tin tức đã xuất bản", e);
        }
    }

    @Override
    @Transactional(readOnly = true)
    public long countByCategoryId(Long categoryId) {
        try {
            return newsRepository.findByCategoryId(categoryId).size();
        } catch (Exception e) {
            log.error("Error counting news by category id: {}", categoryId, e);
            throw new RuntimeException("Lỗi khi đếm số lượng tin tức theo danh mục", e);
        }
    }
}