package az.nush.services.impls;

import az.nush.dtos.product.ProductCreateDto;
import az.nush.dtos.product.ProductResponseDto;
import az.nush.dtos.product.ProductUpdateDto;
import az.nush.exceptions.ResourceNotFoundException;
import az.nush.models.Category;
import az.nush.models.Product;
import az.nush.models.Seller;
import az.nush.repositories.CategoryRepository;
import az.nush.repositories.ProductRepository;
import az.nush.repositories.SellerRepository;
import az.nush.services.ProductService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.modelmapper.ModelMapper;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;

@Slf4j
@Service
@RequiredArgsConstructor
public class ProductServiceImpl implements ProductService {

    private final ProductRepository productRepo;
    private final CategoryRepository categoryRepo;
    private final ModelMapper modelMapper;
    private final SellerRepository sellerRepo;
    @Qualifier("updateMapper")
    private final ModelMapper updateModelMapper;

    @Override
    @Transactional(readOnly = true)
    public ProductResponseDto findById(Long id) { // admin ucun hem Active = true hemde Active = false - ni cixarir
        Product product = productRepo.findById(id)
                .orElseThrow(() -> {log.error("findById null, ID: {}", id);
                       return new ResourceNotFoundException("Product", "id", id);
                });
       return modelMapper.map(product, ProductResponseDto.class);
    }

    @Override
    @Transactional
    public ProductResponseDto createProduct(ProductCreateDto productCreateDto) {
        log.info("createProduct - start | id; {}", productCreateDto.getCategoryId());
        Product product = modelMapper.map(productCreateDto, Product.class);
            Category category = categoryRepo.findById(productCreateDto.getCategoryId())
                    .orElseThrow(() -> {
                                log.error("createProduct, category finding");
                                return new ResourceNotFoundException("Category", "id", productCreateDto.getCategoryId());
                            }
                    );
            product.setCategory(category);
            Seller seller = sellerRepo.findById(productCreateDto.getSellerId())
                    .orElseThrow(() -> {
                        log.error("createProduct, seller finding");
                        return new ResourceNotFoundException("Seller", "id", productCreateDto.getSellerId());
                    });
            product.setSeller(seller);

        return modelMapper.map( productRepo.save(product), ProductResponseDto.class);
    }

    @Override
    @Transactional
    public ProductResponseDto updateProduct(Long id, ProductUpdateDto productUpdateDto) {
        log.info("updateProduct - start | id; {}", id);
        Product product = productRepo.findById(id)
                .orElseThrow(() -> {
                    log.error("updateProduct, product finding");
                    return new ResourceNotFoundException("Product", "id", id);
                });

        if (productUpdateDto.getCategoryId() != null) {
            Category category = categoryRepo.findById(productUpdateDto.getCategoryId())
                    .orElseThrow(() -> {
                        log.error("updateProduct, category finding");
                        return new ResourceNotFoundException("Category", "id", productUpdateDto.getCategoryId());
                    });
            product.setCategory(category);
        }
        updateModelMapper.map(productUpdateDto, product);
        productRepo.save(product);
        return modelMapper.map(product, ProductResponseDto.class);
    }

    @Override
    @Transactional
    public void deleteById(Long id) {
        log.info("deleteProduct - start | id: {}", id);
        Product product = productRepo.findById(id)
                .orElseThrow(() -> {log.error("deleteById, product finding");
                    return new ResourceNotFoundException("Product", "id", id);});
        product.setIsActive(false);
        productRepo.save(product);

    }

    @Override
    @Transactional(readOnly = true)
    public Page<ProductResponseDto> findAll(Pageable pageable) {
        log.debug("findAll - start | page: {}, size {}", pageable.getPageNumber(), pageable.getPageSize());
        Page<ProductResponseDto> products = productRepo.findAll(pageable)
                .map(product -> modelMapper.map(product, ProductResponseDto.class));
        log.debug("findAll - end | totalelements: {}", products.getTotalElements());
        return products;
    }

    @Override
    @Transactional(readOnly = true)
    public Page<ProductResponseDto> findByNameContainingIgnoreCaseAndIsActiveTrue(String name, Pageable pageable) {
        log.debug("findByNameContainingIgnoreCaseAndIsActiveTrue - start | page: {}, size {}", pageable.getPageNumber(), pageable.getPageSize());

            Page<ProductResponseDto> products = productRepo.findByNameContainingIgnoreCaseAndIsActiveTrue(name, pageable)
                    .map(product -> modelMapper.map(product, ProductResponseDto.class));
            log.debug("findByNameContainingIgnoreCaseAndIsActiveTrue  - end | totalelements: {} ", products.getTotalElements() );
            return products;




    }

    @Override
    @Transactional(readOnly = true)
    public Page<ProductResponseDto> findByCategoryIdAndIsActiveTrue(Long id, Pageable pageable) {
        log.debug("findByCategoryIdAndIsActiveTrue - start |  page: {}, size {}", pageable.getPageNumber(), pageable.getPageSize());
        Page<ProductResponseDto> products = productRepo.findByCategoryIdAndIsActiveTrue(id,pageable).map(product -> modelMapper.map(product, ProductResponseDto.class));
        log.debug("findByCategoryIdAndIsActiveTrue - end |  totalelements: {}", products.getTotalElements());
        return products;
    }

    @Override
    @Transactional(readOnly = true)
    public Page<ProductResponseDto> findByIsActiveTrue(Pageable pageable) {
        log.debug("findByIsActiveTrue- start | page: {} , size {} ", pageable.getPageNumber(), pageable.getPageSize());
        Page<ProductResponseDto> products = productRepo.findByIsActiveTrue(pageable).map(product ->modelMapper.map(product, ProductResponseDto.class));
        log.debug("findByIsActiveTrue- end | totalelements: {}", products.getTotalElements() );
        return products;
    }

    @Override
    @Transactional(readOnly = true)
    public Page<ProductResponseDto> findByRatingBetweenAndIsActiveTrue(Double min, Double max, Pageable pageable) {
        log.debug("findByRatingBetweenAndIsActiveTrue - start | page: {}, size {}", pageable.getPageNumber(), pageable.getPageSize());

            Page<ProductResponseDto> products = productRepo.findByRatingBetweenAndIsActiveTrue(min,max,pageable)
                    .map(product -> modelMapper.map(product, ProductResponseDto.class));
            log.debug("findByRatingBetweenAndIsActiveTrue - end | totalelements: {} ", products.getTotalElements() );
            return products;
    }

    @Override
    @Transactional(readOnly = true)
    public Page<ProductResponseDto> findByPriceBetweenAndIsActiveTrue(BigDecimal min, BigDecimal max, Pageable pageable) {
        log.debug("findByPriceBetweenAndIsActiveTrue - start | page: {}, size {}", pageable.getPageNumber(), pageable.getPageSize());

            Page<ProductResponseDto> products = productRepo.findByPriceBetweenAndIsActiveTrue(min, max, pageable).map(product -> modelMapper.map(product, ProductResponseDto.class));
            log.debug("findByPriceBetweenAndIsActiveTrue - end | totalelements: {}", products.getTotalElements() );
            return products;

    }

    @Override
    @Transactional(readOnly = true)
    public Page<ProductResponseDto> findBySellerIdAndIsActiveTrue(Long id, Pageable pageable) {
        log.debug("findBySellerIdAndIsActiveTrue - start | page: {} , size {}",pageable.getPageNumber(), pageable.getPageSize());

            Page<ProductResponseDto> products = productRepo.findBySellerIdAndIsActiveTrue(id, pageable).map(product ->  modelMapper.map(product, ProductResponseDto.class));
            log.debug("findBySellerIdAndIsActiveTrue - end | totalelements: {}", products.getTotalElements() );
            return products;

    }
}
