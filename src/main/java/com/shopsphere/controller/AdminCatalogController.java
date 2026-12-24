package com.shopsphere.controller;

import com.shopsphere.dto.*;
import com.shopsphere.service.*;
import jakarta.validation.Valid;
import java.util.*;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/admin")
public class AdminCatalogController {
    private final CatalogService catalog;
    public AdminCatalogController(CatalogService catalog) { this.catalog = catalog; }

    @GetMapping("/products")
    public List<ProductResponse> products(@RequestParam(defaultValue = "") String search,
            @RequestParam(required = false) Long categoryId) { return catalog.allProducts(search, categoryId); }
    @PostMapping("/products")
    public ProductResponse add(@Valid @RequestBody ProductRequest body) { return catalog.saveProduct(null, body); }
    @PutMapping("/products/{id}")
    public ProductResponse edit(@PathVariable Long id, @Valid @RequestBody ProductRequest body) { return catalog.saveProduct(id, body); }
    @DeleteMapping("/products/{id}")
    public void deactivate(@PathVariable Long id) { catalog.deactivateProduct(id); }

    @GetMapping("/categories")
    public List<CategoryResponse> categories() { return catalog.categories(false); }
    @PostMapping("/categories")
    public CategoryResponse addCategory(@Valid @RequestBody CategoryRequest body) { return catalog.saveCategory(null, body); }
    @PutMapping("/categories/{id}")
    public CategoryResponse editCategory(@PathVariable Long id, @Valid @RequestBody CategoryRequest body) { return catalog.saveCategory(id, body); }
    @DeleteMapping("/categories/{id}")
    public void deactivateCategory(@PathVariable Long id) { catalog.deactivateCategory(id); }
}
