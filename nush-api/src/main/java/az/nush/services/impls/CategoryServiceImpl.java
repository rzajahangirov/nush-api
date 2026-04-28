package az.nush.services.impls;

import az.nush.dtos.category.CategoryCreateDto;
import az.nush.dtos.category.CategoryMainPageDto;
import az.nush.dtos.category.CategoryUpdateDto;
import az.nush.dtos.category.CategoryResponseDto;
import az.nush.models.Category;
import az.nush.repositories.CategoryRepository;
import az.nush.services.CategoryService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.modelmapper.ModelMapper;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.stream.Collectors;

@Slf4j
@Service
@RequiredArgsConstructor
public class CategoryServiceImpl implements CategoryService {

    private final CategoryRepository categoryRepository;
    private final ModelMapper modelMapper;

    @Override
    @Transactional
    public CategoryResponseDto create(CategoryCreateDto dto) {
        log.info("Yeni kateqoriya yaradılır: {}", dto.getName());
        Category category = modelMapper.map(dto, Category.class);
        category.setIsActive(true);
        return modelMapper.map(categoryRepository.save(category), CategoryResponseDto.class);
    }

    @Override
    @Transactional
    public CategoryResponseDto update(Long id, CategoryUpdateDto dto) {
        log.info("Kateqoriya yenilənir, ID: {}", id);
        Category category = categoryRepository.findById(id)
                .orElseThrow(() -> {
                    log.error("Update xətası: ID {} tapılmadı", id);
                    return new RuntimeException("Kateqoriya tapılmadı!");
                });

        modelMapper.map(dto, category);
        return modelMapper.map(categoryRepository.save(category), CategoryResponseDto.class);
    }

    @Override
    @Transactional
    public void delete(Long id) {
        log.warn("Kateqoriya silinir, ID: {}", id);
        if (!categoryRepository.existsById(id)) {
            throw new RuntimeException("Silinəcək kateqoriya tapılmadı");
        }
        categoryRepository.deleteById(id);
    }

    @Override
    @Transactional(readOnly = true)
    public List<CategoryResponseDto> getByStatus(Boolean isActive) {
        log.info("Kateqoriyalar statusa görə gətirilir: {}", isActive);
        return categoryRepository.findAllByIsActiveOrderByCreatedAtDesc(isActive).stream()
                .map(c -> modelMapper.map(c, CategoryResponseDto.class))
                .collect(Collectors.toList());
    }

    @Override
    @Transactional
    public CategoryResponseDto toggleStatus(Long id, Boolean status) {
        log.info("Kateqoriya statusu dəyişdirilir: ID {}, Status {}", id, status);
        Category category = categoryRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Kateqoriya tapılmadı"));
        category.setIsActive(status);
        return modelMapper.map(categoryRepository.save(category), CategoryResponseDto.class);
    }

    @Override
    @Transactional(readOnly = true)
    public List<CategoryMainPageDto> getActiveForMainPage() {
        log.info("Əsas səhifə üçün aktiv kateqoriyalar gətirilir (minimal data)");

        return categoryRepository.findAllByIsActiveOrderByCreatedAtDesc(true).stream()
                .map(category -> modelMapper.map(category, CategoryMainPageDto.class))
                .collect(Collectors.toList());
    }
}