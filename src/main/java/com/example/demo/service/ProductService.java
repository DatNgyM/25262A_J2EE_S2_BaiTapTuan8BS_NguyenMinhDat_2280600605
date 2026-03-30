package com.example.demo.service;

import com.example.demo.model.Product;
import com.example.demo.repository.ProductRepository;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class ProductService {

    private static final int PAGE_SIZE = 5;

    private final ProductRepository productRepository;

    public ProductService(ProductRepository productRepository) {
        this.productRepository = productRepository;
    }

    public List<Product> getAllProducts() {
        return productRepository.findAll();
    }

    public Optional<Product> getProductById(Long id) {
        return productRepository.findById(id);
    }

    public Product saveProduct(Product product) {
        return productRepository.save(product);
    }

    public void deleteProduct(Long id) {
        productRepository.deleteById(id);
    }

    public List<String> getAllCategories() {
        return productRepository.findAllCategories();
    }

    /**
     * Câu 1, 2, 3, 4: Tìm kiếm + phân trang + sắp xếp + lọc category
     */
    public Page<Product> getProducts(String keyword, String category, String sort, int page) {
        Sort sortOrder;
        if ("price_asc".equals(sort)) {
            sortOrder = Sort.by("price").ascending();
        } else if ("price_desc".equals(sort)) {
            sortOrder = Sort.by("price").descending();
        } else {
            sortOrder = Sort.by("id").ascending();
        }

        Pageable pageable = PageRequest.of(page, PAGE_SIZE, sortOrder);
        String kw = (keyword == null) ? "" : keyword.trim();

        if (category != null && !category.trim().isEmpty()) {
            return productRepository.findByNameContainingIgnoreCaseAndCategory(kw, category.trim(), pageable);
        } else {
            return productRepository.findByNameContainingIgnoreCase(kw, pageable);
        }
    }
}
