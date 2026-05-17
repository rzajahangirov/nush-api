package az.nush.dtos.product;


import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;
import java.time.LocalDateTime;

@Data
@Builder
@AllArgsConstructor
@NoArgsConstructor
public class ProductResponseDto {
    private Long id;
    private String name;
    private String description;
    private BigDecimal price;
    private String photoUrl;
    private Integer quantity;
    private Boolean isActive;
    private Double rating;
    private String categoryName;
    private String sellerName;
    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;





}
