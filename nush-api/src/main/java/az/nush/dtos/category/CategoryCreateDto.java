package az.nush.dtos.category;

import jakarta.validation.constraints.*;
import lombok.*;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class CategoryCreateDto {
    @NotBlank(message = "Kateqoriya adı boş ola bilməz")
    @Size(min = 2, max = 50, message = "Ad 2-50 simvol arası olmalıdır")
    private String name;

    @NotBlank(message = "İkon linki mütləqdir")
    private String iconUrl;
}
