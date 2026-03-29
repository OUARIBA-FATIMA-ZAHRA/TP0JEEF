package com.example.inventory_management.dao;

import com.example.inventory_management.model.Supplier;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface SupplierRepository extends JpaRepository<Supplier, Long> {

    Optional<Supplier> findByTaxId(String taxId);

    @Query("SELECT s FROM Supplier s WHERE s.active = true ORDER BY s.companyName")
    List<Supplier> findActiveSuppliers();

    @Query("SELECT s FROM Supplier s WHERE LOWER(s.companyName) LIKE LOWER(CONCAT('%', :keyword, '%'))")
    List<Supplier> searchByCompanyName(@Param("keyword") String keyword);

    @Query("SELECT s FROM Supplier s WHERE s.city = :city")
    List<Supplier> findByCity(@Param("city") String city);

    @Query("SELECT COUNT(s) FROM Supplier s WHERE s.taxId = :taxId AND s.id != :id")
    long countByTaxIdAndIdNot(@Param("taxId") String taxId, @Param("id") Long id);
}