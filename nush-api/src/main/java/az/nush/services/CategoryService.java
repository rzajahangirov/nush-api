package az.nush.services;

import az.nush.dtos.category.CategoryCreateDto;
import az.nush.dtos.category.CategoryMainPageDto;
import az.nush.dtos.category.CategoryResponseDto;
import az.nush.dtos.category.CategoryUpdateDto;

import java.util.List;

public interface CategoryService {

    CategoryResponseDto create(CategoryCreateDto dto);

    CategoryResponseDto update(Long id, CategoryUpdateDto dto);

    void delete(Long id);

    List<CategoryResponseDto> getByStatus(Boolean isActive);

    CategoryResponseDto toggleStatus(Long id, Boolean status);

    List<CategoryMainPageDto> getActiveForMainPage();
}
