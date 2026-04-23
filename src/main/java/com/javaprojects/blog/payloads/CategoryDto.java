package com.javaprojects.blog.payloads;

import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@AllArgsConstructor
@NoArgsConstructor
@Data
public class CategoryDto {
    private int categoryId;
    @Size(max = 100,message = "title can't be more than 100 characters")
    private String categoryTitle;
    private String categoryDescription;
}
