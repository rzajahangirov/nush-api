package az.nush.dtos.banner;

import lombok.*;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class BannerUpdateDto {
    private String title;
    private String subTitle;
    private String photoUrl;
}
