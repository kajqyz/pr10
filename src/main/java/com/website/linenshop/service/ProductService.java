package com.website.linenshop.service;

import com.website.linenshop.model.ProductModel;
import java.util.List;

public interface ProductService {
    List<ProductModel> findAllProducts();
    ProductModel findProductById(int id);
    List<ProductModel> findProductsByTitle(String title);
    ProductModel addProduct(ProductModel product);
    ProductModel updateProduct(ProductModel product);
    void deleteProduct(int id);
    List<ProductModel> findProductsPaginated(int page, int size);
    long countProducts();
    void updateProductQuantity(int productId, int quantityChange);
    List<ProductModel> findProductsByCategory(String categoryName);
}