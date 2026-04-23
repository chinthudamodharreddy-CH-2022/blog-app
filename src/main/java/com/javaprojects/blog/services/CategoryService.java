package com.javaprojects.blog.services;

import com.javaprojects.blog.payloads.CategoryDto;

import java.util.List;

public interface CategoryService {
    public CategoryDto createCategory(CategoryDto categoryDto);
    public CategoryDto updateCategory(CategoryDto categoryDto,int categoryId);
    public CategoryDto getCategory(int categoryId);
    public List<CategoryDto> getAllCategories();
    public void deleteCategory(int categoryId);
}
