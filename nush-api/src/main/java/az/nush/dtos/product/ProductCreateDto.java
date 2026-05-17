package az.nush.dtos.product;

import jakarta.validation.constraints.*;
import lombok.*;

import java.math.BigDecimal;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class ProductCreateDto {

    @NotBlank(message = "Ad bos ola bilmez!")
    @Size(max = 150)
    private String name;

    @NotBlank(message = "sekil URL - i bos ola bilmez")
    @Size(max = 500)
    private String photoUrl;

    @Size(max = 1000)
    private String description;

    @NotNull(message = "Kategoriya mutleq olmalidir!")
    @Positive
    private Long categoryId;

    @NotNull(message = "Productin mutleq qiymeti olmalidir!")
    @DecimalMin(value = "0.01", message = "qiymet 0 dan boyuk olmalidir")
    private BigDecimal price;

    @Min(value = 0, message = "Midqdar menfi ola bilmez")
    @NotNull(message = "say bos ola bilmez")
    private Integer quantity;

    @Positive
    @NotNull(message = "mutleq satici id si olmalidir")
    private Long sellerId;






}
