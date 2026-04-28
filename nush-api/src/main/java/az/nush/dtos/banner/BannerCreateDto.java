package az.nush.dtos.banner;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.*;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class BannerCreateDto {
    @NotBlank(message = "Başlıq boş ola bilməz")
    @Size(min = 3, max = 100)
    private String title;

    private String subTitle;

    @NotBlank(message = "Şəkil linki mütləqdir")
    private String photoUrl;
}
