package az.nush.controllers;

import az.nush.dtos.product.ProductCreateDto;
import az.nush.dtos.product.ProductResponseDto;
import az.nush.dtos.product.ProductUpdateDto;
import az.nush.services.ProductService;
import jakarta.validation.Valid;
import jakarta.validation.constraints.DecimalMax;
import jakarta.validation.constraints.DecimalMin;
import lombok.RequiredArgsConstructor;
import org.apache.coyote.Response;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.web.PageableDefault;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.math.BigDecimal;

@RestController
@RequestMapping("/api/products")
@RequiredArgsConstructor
public class ProductController {

    private final ProductService productService;

    @PostMapping("/create")
    public ResponseEntity<ProductResponseDto> create(@Valid @RequestBody ProductCreateDto productCreateDto) {
        return new ResponseEntity<>(productService.createProduct(productCreateDto), HttpStatus.CREATED);
    }

    @PutMapping("/update/{id}")
    public ResponseEntity<ProductResponseDto> update(@PathVariable Long id, @Valid @RequestBody ProductUpdateDto productUpdateDto) {
        return ResponseEntity.ok(productService.updateProduct(id,productUpdateDto));
    }


    @GetMapping("/{id}")
    public ResponseEntity<ProductResponseDto> getById(@PathVariable Long id) {
        return ResponseEntity.ok(productService.findById(id));
    }



    @GetMapping("/search")
    public ResponseEntity<Page<ProductResponseDto>> search(@RequestParam String name,
                                                           @PageableDefault(size = 10) Pageable pageable) {
        return ResponseEntity.ok(productService.findByNameContainingIgnoreCaseAndIsActiveTrue(name, pageable));
    }

    @GetMapping("/category/{id}")
    public ResponseEntity<Page<ProductResponseDto>> getByCategory(@PathVariable Long id,
                                                                   @PageableDefault(size = 10) Pageable pageable) {
        return ResponseEntity.ok(productService.findByCategoryIdAndIsActiveTrue(id, pageable));
    }

    @GetMapping("/rating")
    public ResponseEntity<Page<ProductResponseDto>> getByRating(@RequestParam @DecimalMin("1.0") @DecimalMax("5.0") Double min,
                                                                @RequestParam @DecimalMin("1.0") @DecimalMax("5.0") Double max,
                                                                @PageableDefault(size = 10) Pageable pageable) {
        return ResponseEntity.ok(productService.findByRatingBetweenAndIsActiveTrue(min, max, pageable));
    }

    @GetMapping("/price")
    public ResponseEntity<Page<ProductResponseDto>> getByPrice(@RequestParam @DecimalMin("0") BigDecimal min,
                                                               @RequestParam @DecimalMin("0") BigDecimal max,
                                                               @PageableDefault(size = 10) Pageable pageable) {
        return ResponseEntity.ok(productService.findByPriceBetweenAndIsActiveTrue(min, max, pageable));
    }

    @GetMapping("/seller/{id}")
    public ResponseEntity<Page<ProductResponseDto>> getBySeller(@PathVariable Long id,
                                                                @PageableDefault(size = 10) Pageable pageable) {
        return ResponseEntity.ok(productService.findBySellerIdAndIsActiveTrue(id, pageable));
    }

    @DeleteMapping("/delete/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        productService.deleteById(id);
        return ResponseEntity.noContent().build();
    }

    @GetMapping("/all/admin")
    public ResponseEntity<Page<ProductResponseDto>> getAll(@PageableDefault(size = 10) Pageable pageable) {
        return ResponseEntity.ok(productService.findAll(pageable));
    }

    @GetMapping("/all")
    public ResponseEntity<Page<ProductResponseDto>> getAllByUser(@PageableDefault(size = 10) Pageable pageable) {
        return ResponseEntity.ok(productService.findByIsActiveTrue(pageable));
    }
}
