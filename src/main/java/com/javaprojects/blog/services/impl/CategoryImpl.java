package com.javaprojects.blog.services.impl;

import com.javaprojects.blog.entities.Category;
import com.javaprojects.blog.exceptions.ResourceNotFoundException;
import com.javaprojects.blog.payloads.CategoryDto;
import com.javaprojects.blog.repositories.CategoryRepo;
import com.javaprojects.blog.services.CategoryService;
import org.modelmapper.ModelMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class CategoryImpl implements CategoryService {

    @Autowired
    private CategoryRepo categoryRepo;

    @Autowired
    private ModelMapper modelMapper;
    @Override
    public CategoryDto createCategory(CategoryDto categoryDto) {
        Category category= this.modelMapper.map(categoryDto, Category.class);
        Category savedCategory=categoryRepo.save(category);

        return this.modelMapper.map(savedCategory,CategoryDto.class);
    }

    @Override
    public CategoryDto updateCategory(CategoryDto categoryDto, int categoryId) {
        Category category= categoryRepo.findById(categoryId).orElseThrow(()->new ResourceNotFoundException("Category","CategoryId",categoryId));
        category.setCategoryTitle(categoryDto.getCategoryTitle());
        category.setCategoryDescription(categoryDto.getCategoryDescription());
        Category updatedCategory =this.categoryRepo.save(category);

        return this.modelMapper.map(updatedCategory,CategoryDto.class);
    }

    @Override
    public CategoryDto getCategory(int categoryId) {
        Category fetchedCategory =this.categoryRepo.findById(categoryId).orElseThrow(()->new ResourceNotFoundException("category","categoryId",categoryId));

        return this.modelMapper.map(fetchedCategory,CategoryDto.class);
    }

    @Override
    public List<CategoryDto> getAllCategories() {
        List<Category> allCategories = this.categoryRepo.findAll();
/*
        List<CategoryDto> fetchedAllCategories = allCategories.stream().map((cat) -> this.modelMapper.map(cat,CategoryDto.class)).toList();
*/

        return allCategories.stream().map((cat) -> this.modelMapper.map(cat,CategoryDto.class)).toList();
    }

    @Override
    public void deleteCategory(int categoryId) {
        Category fetchedCategory=this.categoryRepo.findById(categoryId).orElseThrow(()-> new ResourceNotFoundException("Category","CategoryId",categoryId));
        this.categoryRepo.delete(fetchedCategory);
    }
}
