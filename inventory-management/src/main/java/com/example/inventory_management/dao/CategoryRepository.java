package com.example.inventory_management.dao;

import com.example.inventory_management.model.Category;
import com.example.inventory_management.model.Product;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Optional;

@Repository
public interface CategoryRepository extends JpaRepository<Category, Long> {

    Optional<Category> findByCategoryCode(String categoryCode);

    List<Category> findByActiveTrueOrderByDisplayOrderAsc();

    @Query("SELECT c FROM Category c WHERE c.active = :active ORDER BY c.displayOrder")
    List<Category> findAllByActive(@Param("active") Boolean active);

    @Query("SELECT COUNT(p) FROM Product p WHERE p.category.id = :categoryId")
    long countProductsByCategoryId(@Param("categoryId") Long categoryId);

    @Modifying
    @Transactional
    @Query("UPDATE Category c SET c.active = :active WHERE c.id = :id")
    int updateActiveStatus(@Param("id") Long id, @Param("active") Boolean active);

    boolean existsByCategoryCode(String categoryCode);

    List<Category> findByCategoryCodeContainingIgnoreCase(String code);

    @Query("SELECT c FROM Category c WHERE LOWER(c.categoryName) LIKE LOWER(CONCAT('%', :keyword, '%')) OR LOWER(c.categoryCode) LIKE LOWER(CONCAT('%', :keyword, '%'))")
    List<Category> searchCategories(@Param("keyword") String keyword);
}