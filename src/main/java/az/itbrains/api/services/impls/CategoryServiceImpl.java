package az.itbrains.api.services.impls;

import az.itbrains.api.dtos.category.*;
import az.itbrains.api.models.Category;
import az.itbrains.api.payloads.ApiResponse;
import az.itbrains.api.repositories.CategoryRepository;
import az.itbrains.api.repositories.PostRepository;
import az.itbrains.api.services.CategoryService;
import lombok.RequiredArgsConstructor;
import org.modelmapper.ModelMapper;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class CategoryServiceImpl implements CategoryService {

    private final CategoryRepository categoryRepository;
    private final PostRepository postRepository;
    private final ModelMapper modelMapper;

    @Override
    public List<CategoryHomeDTO> getHomeCategories() {

        return categoryRepository.findAllByOrderByIdDesc()
                .stream()
                .map(category -> modelMapper.map(category, CategoryHomeDTO.class))
                .toList();
    }

    @Override
    public CategoryUpdateDTO getCategoryById(Long id) {

        Category category = categoryRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Category not found"));

        return modelMapper.map(category, CategoryUpdateDTO.class);
    }

    @Override
    public ApiResponse createNewCategory(CategoryCreateDTO createDTO) {

        if (categoryRepository.existsByNameIgnoreCase(createDTO.getName())) {
            throw new RuntimeException("Category name already exists");
        }

        Category category = modelMapper.map(createDTO, Category.class);

        if (category.getSlug() == null || category.getSlug().isBlank()) {
            category.setSlug(category.getName().toLowerCase().replace(" ", "-"));
        }

        if (categoryRepository.existsBySlug(category.getSlug())) {
            throw new RuntimeException("Category slug already exists");
        }

        categoryRepository.save(category);

        return new ApiResponse(true, "Category created successfully");
    }

    @Override
    public CategoryUpdateDTO getUpdatedCategory(Long id) {
        return getCategoryById(id);
    }

    @Override
    public ApiResponse updateCategory(Long id, CategoryUpdateDTO updateDTO) {

        Category category = categoryRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Category not found"));

        if (categoryRepository.existsByNameIgnoreCaseAndIdNot(
                updateDTO.getName(), id)) {
            throw new RuntimeException("Category name already exists");
        }

        category.setName(updateDTO.getName());
        category.setSlug(updateDTO.getSlug());
        category.setDescription(updateDTO.getDescription());

        if (category.getSlug() == null || category.getSlug().isBlank()) {
            category.setSlug(category.getName().toLowerCase().replace(" ", "-"));
        }

        if (categoryRepository.existsBySlugAndIdNot(category.getSlug(), id)) {
            throw new RuntimeException("Category slug already exists");
        }

        categoryRepository.save(category);

        return new ApiResponse(true, "Category updated successfully");
    }

    @Override
    public ApiResponse deleteCategory(Long id) {

        Category category = categoryRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Category not found"));

        if (postRepository.existsByCategoryId(id)) {
            throw new RuntimeException("Category contains posts");
        }

        categoryRepository.delete(category);

        return new ApiResponse(true, "Category deleted successfully");
    }
}