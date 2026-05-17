package az.nush.repositories;

import az.nush.models.Product;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;

import java.math.BigDecimal;

public interface ProductRepository extends JpaRepository<Product, Long> {
    Page<Product> findByNameContainingIgnoreCaseAndIsActiveTrue(String name, Pageable pageable);
    Page<Product> findByCategoryIdAndIsActiveTrue(Long id, Pageable pageable);
    Page<Product> findByIsActiveTrue(Pageable pageable);
    Page<Product> findByRatingBetweenAndIsActiveTrue(Double min, Double max, Pageable pageable);
    Page<Product> findByPriceBetweenAndIsActiveTrue(BigDecimal min, BigDecimal  max, Pageable pageable);
    Page<Product> findBySellerIdAndIsActiveTrue(Long id, Pageable pageable);

}
