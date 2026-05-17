package az.nush.dtos.product;

import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.Size;
import lombok.*;

import java.math.BigDecimal;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class ProductUpdateDto {

    @Size(max = 150)
    private String name;

    @Size(max = 1000)
    private String description;

    @DecimalMin(value = "0.01", message = "qiymet 0 dan boyuk olmalidir")
    private BigDecimal price;
    private String photoUrl;

    private Long categoryId;

    @Min(value = 0, message = "Migdar menfi ola bilmez")
    private Integer quantity;

}
