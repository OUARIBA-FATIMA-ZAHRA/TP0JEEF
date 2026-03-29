package com.example.inventory_management.controller;

import com.example.inventory_management.model.Supplier;
import com.example.inventory_management.service.SupplierService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Controller
@RequestMapping("/suppliers")
public class SupplierController {

    @Autowired
    private SupplierService supplierService;

    @GetMapping
    public String listSuppliers(Model model) {
        List<Supplier> suppliers = supplierService.getAllSuppliers();
        model.addAttribute("suppliers", suppliers);
        return "suppliers/list";
    }

    @GetMapping("/new")
    public String showNewForm(Model model) {
        model.addAttribute("supplier", new Supplier());
        return "suppliers/form";
    }

    @GetMapping("/edit")
    public String showEditForm(@RequestParam Long id, Model model) {
        supplierService.getSupplierById(id).ifPresent(supplier ->
                model.addAttribute("supplier", supplier)
        );
        return "suppliers/form";
    }

    @PostMapping("/create")
    public String createSupplier(@ModelAttribute Supplier supplier, Model model) {
        try {
            supplierService.createSupplier(supplier);
            return "redirect:/suppliers";
        } catch (IllegalArgumentException e) {
            model.addAttribute("error", e.getMessage());
            model.addAttribute("supplier", supplier);
            return "suppliers/form";
        }
    }

    @PostMapping("/update")
    public String updateSupplier(@ModelAttribute Supplier supplier, Model model) {
        try {
            supplierService.updateSupplier(supplier);
            return "redirect:/suppliers";
        } catch (IllegalArgumentException e) {
            model.addAttribute("error", e.getMessage());
            model.addAttribute("supplier", supplier);
            return "suppliers/form";
        }
    }

    @GetMapping("/delete")
    public String deleteSupplier(@RequestParam Long id) {
        supplierService.deleteSupplier(id);
        return "redirect:/suppliers";
    }

    @GetMapping("/search")
    public String searchSuppliers(@RequestParam String keyword, Model model) {
        List<Supplier> suppliers = supplierService.searchSuppliers(keyword);
        model.addAttribute("suppliers", suppliers);
        model.addAttribute("searchKeyword", keyword);
        return "suppliers/list";
    }

    @GetMapping("/by-city")
    public String listByCity(@RequestParam String city, Model model) {
        List<Supplier> suppliers = supplierService.getSuppliersByCity(city);
        model.addAttribute("suppliers", suppliers);
        model.addAttribute("cityFilter", city);
        return "suppliers/list";
    }
}