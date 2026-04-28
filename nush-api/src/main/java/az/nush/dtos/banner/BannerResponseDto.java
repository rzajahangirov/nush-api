package az.nush.dtos.banner;

import lombok.*;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class BannerResponseDto {
    private Long id;
    private String title;
    private String subTitle;
    private String photoUrl;
    private Boolean isActive;
}
