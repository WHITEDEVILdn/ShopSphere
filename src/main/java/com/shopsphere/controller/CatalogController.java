package com.shopsphere.controller;

import com.shopsphere.dto.*;
import com.shopsphere.service.*;
import java.math.*;
import java.util.*;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api")
public class CatalogController {
    private final CatalogService catalog;
    public CatalogController(CatalogService catalog) { this.catalog = catalog; }

    @GetMapping("/categories")
    public List<CategoryResponse> categories() { return catalog.categories(true); }

    @GetMapping("/products")
    public Map<String, Object> products(@RequestParam(defaultValue = "") String search,
            @RequestParam(required = false) Long categoryId, @RequestParam(required = false) BigDecimal minPrice,
            @RequestParam(required = false) BigDecimal maxPrice, @RequestParam(defaultValue = "name") String sort,
            @RequestParam(defaultValue = "0") int page) {
        return catalog.search(search, categoryId, minPrice, maxPrice, sort, page);
    }
    @GetMapping("/products/featured")
    public List<ProductResponse> featured() { return catalog.featured(); }

    @GetMapping("/products/{id}")
    public ProductResponse product(@PathVariable Long id) { return catalog.visibleProduct(id); }
}
