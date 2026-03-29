package com.example.inventory_management.service;

import com.example.inventory_management.dao.SupplierRepository;
import com.example.inventory_management.model.Supplier;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Optional;

@Service
@Transactional
public class SupplierService {

    @Autowired
    private SupplierRepository supplierRepository;

    public Supplier createSupplier(Supplier supplier) {
        // Nettoyer le taxId
        if (supplier.getTaxId() != null && supplier.getTaxId().trim().isEmpty()) {
            supplier.setTaxId(null);
        }

        // Vérifier l'unicité du taxId s'il n'est pas null
        if (supplier.getTaxId() != null && supplierRepository.findByTaxId(supplier.getTaxId()).isPresent()) {
            throw new IllegalArgumentException("Le numéro TVA '" + supplier.getTaxId() + "' existe déjà");
        }

        return supplierRepository.save(supplier);
    }

    public Supplier updateSupplier(Supplier supplier) {
        // Nettoyer le taxId
        if (supplier.getTaxId() != null && supplier.getTaxId().trim().isEmpty()) {
            supplier.setTaxId(null);
        }

        // Vérifier l'unicité du taxId s'il n'est pas null
        if (supplier.getTaxId() != null) {
            Optional<Supplier> existing = supplierRepository.findByTaxId(supplier.getTaxId());
            if (existing.isPresent() && !existing.get().getId().equals(supplier.getId())) {
                throw new IllegalArgumentException("Le numéro TVA '" + supplier.getTaxId() + "' existe déjà");
            }
        }

        return supplierRepository.save(supplier);
    }

    public Optional<Supplier> getSupplierById(Long id) {
        return supplierRepository.findById(id);
    }

    public Optional<Supplier> getSupplierByTaxId(String taxId) {
        if (taxId == null || taxId.trim().isEmpty()) {
            return Optional.empty();
        }
        return supplierRepository.findByTaxId(taxId);
    }

    public List<Supplier> getAllSuppliers() {
        return supplierRepository.findAll();
    }

    public List<Supplier> getActiveSuppliers() {
        return supplierRepository.findActiveSuppliers();
    }

    public List<Supplier> searchSuppliers(String keyword) {
        if (keyword == null || keyword.trim().isEmpty()) {
            return supplierRepository.findAll();
        }
        return supplierRepository.searchByCompanyName(keyword);
    }

    public List<Supplier> getSuppliersByCity(String city) {
        return supplierRepository.findByCity(city);
    }

    public void deleteSupplier(Long id) {
        supplierRepository.deleteById(id);
    }

    public void toggleSupplierStatus(Long id, boolean active) {
        Optional<Supplier> supplierOpt = supplierRepository.findById(id);
        if (supplierOpt.isPresent()) {
            Supplier supplier = supplierOpt.get();
            supplier.setActive(active);
            supplierRepository.save(supplier);
        }
    }
}