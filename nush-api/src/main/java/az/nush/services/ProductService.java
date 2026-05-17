package az.nush.services;

import az.nush.dtos.product.ProductCreateDto;
import az.nush.dtos.product.ProductResponseDto;
import az.nush.dtos.product.ProductUpdateDto;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

import java.math.BigDecimal;

public interface ProductService {
    ProductResponseDto findById(Long id);
    ProductResponseDto createProduct(ProductCreateDto productCreateDto);
    ProductResponseDto updateProduct(Long id, ProductUpdateDto productUpdateDto);
    void deleteById(Long id);
    Page<ProductResponseDto> findAll(Pageable pageable);
    Page<ProductResponseDto> findByNameContainingIgnoreCaseAndIsActiveTrue(String name, Pageable pageable);
    Page<ProductResponseDto> findByCategoryIdAndIsActiveTrue(Long id, Pageable pageable);
    Page<ProductResponseDto> findByIsActiveTrue(Pageable pageable);
    Page<ProductResponseDto> findByRatingBetweenAndIsActiveTrue(Double min, Double max,Pageable pageable);
    Page<ProductResponseDto> findByPriceBetweenAndIsActiveTrue(BigDecimal min, BigDecimal max, Pageable pageable);
    Page<ProductResponseDto> findBySellerIdAndIsActiveTrue(Long id, Pageable pageable);
}
