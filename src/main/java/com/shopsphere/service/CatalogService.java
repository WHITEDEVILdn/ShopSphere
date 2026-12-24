package com.shopsphere.service;

import com.shopsphere.dto.*;
import com.shopsphere.entity.*;
import com.shopsphere.exception.*;
import com.shopsphere.repository.*;
import java.math.*;
import java.util.*;
import org.springframework.data.domain.*;
import org.springframework.http.*;
import org.springframework.stereotype.*;
import org.springframework.transaction.annotation.Transactional;

@Service
@Transactional
public class CatalogService {
    private final ProductRepository products;
    private final CategoryRepository categories;
    private final DtoMapper mapper;
    public CatalogService(ProductRepository products, CategoryRepository categories, DtoMapper mapper) {
        this.products = products; this.categories = categories; this.mapper = mapper;
    }
    public Map<String, Object> search(String search, Long categoryId, BigDecimal min, BigDecimal max, String sort, int page) {
        Sort order = switch (sort) {
            case "price_asc" -> Sort.by("price");
            case "price_desc" -> Sort.by("price").descending();
            default -> Sort.by("name");
        };
        Page<Product> result = products.search(search.trim(), categoryId, min, max, PageRequest.of(Math.max(page, 0), 12, order));
        return Map.of("items", result.map(mapper::product).getContent(), "page", result.getNumber(), "totalPages", result.getTotalPages());
    }
    public ProductResponse visibleProduct(Long id) {
        Product p = product(id);
        if (!p.isActive() || !p.getCategory().isActive()) throw new ApiException(HttpStatus.NOT_FOUND, "Product not found");
        return mapper.product(p);
    }
    public List<ProductResponse> featured() {
        return products.findByFeaturedTrueAndActiveTrue().stream()
            .filter(p -> p.getCategory().isActive()).map(mapper::product).toList();
    }
    public List<ProductResponse> allProducts(String search, Long categoryId) {
        return products.findAll().stream()
            .filter(p -> p.getName().toLowerCase().contains(search.toLowerCase()))
            .filter(p -> categoryId == null || p.getCategory().getId().equals(categoryId))
            .map(mapper::product).toList();
    }
    /** A null id creates a product; otherwise it updates one. */
    public ProductResponse saveProduct(Long id, ProductRequest r) {
        Product p = id == null ? new Product() : product(id);
        p.setCategory(category(r.categoryId()));
        p.setName(r.name().trim()); p.setDescription(r.description()); p.setSpecifications(r.specifications());
        p.setPrice(r.price()); p.setImageUrl(r.imageUrl()); p.setStock(r.stock());
        p.setFeatured(r.featured()); p.setActive(r.active());
        return mapper.product(products.save(p));
    }
    public void deactivateProduct(Long id) { product(id).setActive(false); }

    public List<CategoryResponse> categories(boolean activeOnly) {
        var list = activeOnly ? categories.findByActiveTrueOrderByName() : categories.findAll();
        return list.stream().map(mapper::category).toList();
    }
    public CategoryResponse saveCategory(Long id, CategoryRequest r) {
        Category c = id == null ? new Category() : category(id);
        c.setName(r.name().trim()); c.setDescription(r.description()); c.setActive(r.active());
        return mapper.category(categories.save(c));
    }
    public void deactivateCategory(Long id) { category(id).setActive(false); }

    private Product product(Long id) {
        return products.findById(id).orElseThrow(() -> new ApiException(HttpStatus.NOT_FOUND, "Product not found"));
    }
    private Category category(Long id) {
        return categories.findById(id).orElseThrow(() -> new ApiException(HttpStatus.NOT_FOUND, "Category not found"));
    }
}
