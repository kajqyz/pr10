package com.website.linenshop.service;

import com.website.linenshop.model.CategoryModel;

import java.util.List;

public interface CategoryService {
    List<CategoryModel> findAllCategories();
    CategoryModel findCategoryById(int id);
    List<CategoryModel> findCategoriesByName(String name);
    CategoryModel addCategory(CategoryModel category);
    CategoryModel updateCategory(CategoryModel category);
    void deleteCategory(int id);

    List<CategoryModel> findCategoriesPaginated(int page, int size);
    long countCategories();
}