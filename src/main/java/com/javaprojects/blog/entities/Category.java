package com.javaprojects.blog.entities;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Table(name = "categories")
@NoArgsConstructor
@AllArgsConstructor
@Data
public class Category {
    @Id
    @GeneratedValue(strategy= GenerationType.IDENTITY)
    @Column(name = "category_id")
    private int CategoryId;
    @Column(name = "category_title",nullable = false,length = 100)
    private String categoryTitle;
    @Column(name = "category_description")
    private String categoryDescription;
}
