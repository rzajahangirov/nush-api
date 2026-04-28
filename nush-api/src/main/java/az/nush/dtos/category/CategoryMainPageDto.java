package az.nush.dtos.category;

import lombok.*;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class CategoryMainPageDto {
    private Long id;
    private String name;
    private String iconUrl;
}
