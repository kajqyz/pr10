package com.website.linenshop.service;

import com.website.linenshop.entity.*;
import com.website.linenshop.model.ProductModel;
import com.website.linenshop.repository.ProductRepository;
import com.website.linenshop.repository.BrandRepository;
import com.website.linenshop.repository.CategoryRepository;
import org.springframework.data.domain.PageRequest;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class ProductServiceImpl implements ProductService {

    private final ProductRepository productRepository;
    private final BrandRepository brandRepository;
    private final CategoryRepository categoryRepository;

    public ProductServiceImpl(ProductRepository productRepository,
                              BrandRepository brandRepository,
                              CategoryRepository categoryRepository) {
        this.productRepository = productRepository;
        this.brandRepository = brandRepository;
        this.categoryRepository = categoryRepository;
    }

    @Override
    public List<ProductModel> findAllProducts() {
        return productRepository.findAll().stream()
                .map(this::convertToModel)
                .collect(Collectors.toList());
    }

    @Override
    public ProductModel findProductById(int id) {
        return productRepository.findById(id)
                .map(this::convertToModel)
                .orElse(null);
    }

    @Override
    public List<ProductModel> findProductsByTitle(String title) {
        return productRepository.findByProductTitleContainingIgnoreCase(title).stream()
                .map(this::convertToModel)
                .collect(Collectors.toList());
    }

    @Override
    public ProductModel addProduct(ProductModel productModel) {
        ProductEntity entity = convertToEntity(productModel);
        ProductEntity saved = productRepository.save(entity);
        return convertToModel(saved);
    }

    @Override
    public ProductModel updateProduct(ProductModel productModel) {
        ProductEntity entity = productRepository.findById(productModel.getId())
                .orElseThrow(() -> new IllegalArgumentException("Product not found"));

        entity.setProductTitle(productModel.getProductTitle());
        entity.setPrice(productModel.getPrice());
        entity.setQuantity(productModel.getQuantity());

        if (productModel.getBrandId() != null) {
            BrandEntity brand = brandRepository.findById(productModel.getBrandId())
                    .orElseThrow(() -> new IllegalArgumentException("Brand not found"));
            entity.setBrand(brand);
        }

        if (productModel.getCategoryId() != null) {
            CategoryEntity category = categoryRepository.findById(productModel.getCategoryId())
                    .orElseThrow(() -> new IllegalArgumentException("Category not found"));
            entity.setCategory(category);
        }

        ProductEntity updated = productRepository.save(entity);
        return convertToModel(updated);
    }

    @Override
    public void deleteProduct(int id) {
        productRepository.deleteById(id);
    }

    @Override
    public List<ProductModel> findProductsPaginated(int page, int size) {
        return productRepository.findAll(PageRequest.of(page, size)).getContent().stream()
                .map(this::convertToModel)
                .collect(Collectors.toList());
    }

    @Override
    public long countProducts() {
        return productRepository.count();
    }

    @Override
    @Transactional
    public void updateProductQuantity(int productId, int quantityChange) {
        ProductEntity product = productRepository.findById(productId)
                .orElseThrow(() -> new IllegalArgumentException("Product not found"));

        int newQuantity = product.getQuantity() + quantityChange;
        if (newQuantity < 0) {
            throw new IllegalArgumentException("Not enough stock for product: " + product.getProductTitle());
        }

        product.setQuantity(newQuantity);
        productRepository.save(product);
    }

    @Override
    public List<ProductModel> findProductsByCategory(String categoryName) {
        if (categoryName == null || categoryName.isBlank()) {
            return List.of();
        }

        return productRepository.findByCategory_NameIgnoreCase(categoryName).stream()
                .map(this::convertToModel)
                .collect(Collectors.toList());
    }

    private ProductModel convertToModel(ProductEntity entity) {
        ProductModel model = new ProductModel();
        model.setId(entity.getId());
        model.setProductTitle(entity.getProductTitle());
            model.setImagePath(entity.getImagePath());
        model.setPrice(entity.getPrice());
        model.setQuantity(entity.getQuantity());

        if (entity.getBrand() != null) {
            model.setBrandId(entity.getBrand().getId());
            model.setBrandName(entity.getBrand().getName());
        }

        if (entity.getCategory() != null) {
            model.setCategoryId(entity.getCategory().getId());
            model.setCategoryName(entity.getCategory().getName());
        }

        return model;
    }

    private ProductEntity convertToEntity(ProductModel model) {
        ProductEntity entity = new ProductEntity();
        entity.setId(model.getId());
        entity.setProductTitle(model.getProductTitle());
        entity.setPrice(model.getPrice());
        entity.setQuantity(model.getQuantity());

        if (model.getBrandId() != null) {
            BrandEntity brand = brandRepository.findById(model.getBrandId())
                    .orElseThrow(() -> new IllegalArgumentException("Brand not found"));
            entity.setBrand(brand);
        }

        if (model.getCategoryId() != null) {
            CategoryEntity category = categoryRepository.findById(model.getCategoryId())
                    .orElseThrow(() -> new IllegalArgumentException("Category not found"));
            entity.setCategory(category);
        }

        return entity;
    }
}
