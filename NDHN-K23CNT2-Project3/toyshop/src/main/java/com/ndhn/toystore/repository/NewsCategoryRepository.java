package com.ndhn.toystore.repository;

import com.ndhn.toystore.model.entities.NewsCategory;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface NewsCategoryRepository extends JpaRepository<NewsCategory, Long> {

    Optional<NewsCategory> findByName(String name);

    @Query("SELECT nc FROM NewsCategory nc WHERE LOWER(nc.name) LIKE LOWER(CONCAT('%', :keyword, '%'))")
    List<NewsCategory> searchByName(@Param("keyword") String keyword);

    boolean existsByName(String name);

    boolean existsByNameAndIdNot(String name, Long id);
}