package az.nush.controllers;

import az.nush.dtos.category.CategoryCreateDto;
import az.nush.dtos.category.CategoryMainPageDto;
import az.nush.dtos.category.CategoryUpdateDto;
import az.nush.dtos.category.CategoryResponseDto;
import az.nush.services.CategoryService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/categories")
@RequiredArgsConstructor
public class CategoryController {

    private final CategoryService categoryService;

    @PostMapping("/create")
    public ResponseEntity<CategoryResponseDto> create(@Valid @RequestBody CategoryCreateDto dto) {
        return new ResponseEntity<>(categoryService.create(dto), HttpStatus.CREATED);
    }

    @PutMapping("/update/{id}")
    public ResponseEntity<CategoryResponseDto> update(@PathVariable Long id,
                                                      @Valid @RequestBody CategoryUpdateDto dto) {
        return ResponseEntity.ok(categoryService.update(id, dto));
    }

    @GetMapping("/list/active")
    public ResponseEntity<List<CategoryResponseDto>> getActive() {
        return ResponseEntity.ok(categoryService.getByStatus(true));
    }

    @GetMapping("/list/inactive")
    public ResponseEntity<List<CategoryResponseDto>> getInactive() {
        return ResponseEntity.ok(categoryService.getByStatus(false));
    }

    @DeleteMapping("/delete/{id}")
    public ResponseEntity<String> delete(@PathVariable Long id) {
        categoryService.delete(id);
        return ResponseEntity.ok("Kateqoriya uğurla silindi");
    }

    @PatchMapping("/status/{id}")
    public ResponseEntity<CategoryResponseDto> changeStatus(@PathVariable Long id,
                                                            @RequestParam Boolean active) {
        return ResponseEntity.ok(categoryService.toggleStatus(id, active));
    }

    @GetMapping("/main-page")
    public ResponseEntity<List<CategoryMainPageDto>> getCategoriesForMain() {
        return ResponseEntity.ok(categoryService.getActiveForMainPage());
    }
}