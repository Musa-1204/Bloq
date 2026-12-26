package az.itbrains.api.services;

import az.itbrains.api.dtos.category.*;
import az.itbrains.api.payloads.ApiResponse;

import java.util.List;

public interface CategoryService {

    List<CategoryHomeDTO> getHomeCategories();

    CategoryUpdateDTO getCategoryById(Long id);

    ApiResponse createNewCategory(CategoryCreateDTO createDTO);

    CategoryUpdateDTO getUpdatedCategory(Long id);

    ApiResponse updateCategory(Long id, CategoryUpdateDTO updateDTO);

    ApiResponse deleteCategory(Long id);
}