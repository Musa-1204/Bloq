package az.itbrains.api.controllers;

import az.itbrains.api.dtos.category.CategoryCreateDTO;
import az.itbrains.api.dtos.category.CategoryHomeDTO;
import az.itbrains.api.dtos.category.CategoryUpdateDTO;
import az.itbrains.api.payloads.ApiResponse;
import az.itbrains.api.services.CategoryService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RequiredArgsConstructor
public class CategoryController {

    private final CategoryService categoryService;

    @GetMapping("/home/all")
    public ResponseEntity<List<CategoryHomeDTO>> homeAll() {
        List<CategoryHomeDTO> categories = categoryService.getHomeCategories();
        return new ResponseEntity<>(categories, HttpStatus.OK);
    }

    @GetMapping("/{id}")
    public ResponseEntity<CategoryUpdateDTO> getById(@PathVariable Long id) {
        CategoryUpdateDTO category = categoryService.getCategoryById(id);
        return new ResponseEntity<>(category, HttpStatus.OK);
    }

    @PostMapping("/create")
    public ResponseEntity<ApiResponse> create(@RequestBody CategoryCreateDTO createDTO) {
        ApiResponse response = categoryService.createNewCategory(createDTO);
        return new ResponseEntity<>(response, HttpStatus.CREATED);
    }

    @GetMapping("/update/{id}")
    public ResponseEntity<CategoryUpdateDTO> getUpdatedCategory(@PathVariable Long id) {
        CategoryUpdateDTO category = categoryService.getUpdatedCategory(id);
        return new ResponseEntity<>(category, HttpStatus.OK);
    }

    @PutMapping("/update/{id}")
    public ResponseEntity<ApiResponse> updateCategory(@PathVariable Long id,
                                                      @RequestBody CategoryUpdateDTO updateDTO) {
        ApiResponse response = categoryService.updateCategory(id, updateDTO);
        return new ResponseEntity<>(response, HttpStatus.OK);
    }

    @DeleteMapping("/delete/{id}")
    public ResponseEntity<ApiResponse> deleteCategory(@PathVariable Long id) {
        ApiResponse response = categoryService.deleteCategory(id);
        return new ResponseEntity<>(response, HttpStatus.OK);
    }
}