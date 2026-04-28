package az.nush.dtos.category;

import lombok.*;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class CategoryUpdateDto {
    private String name;
    private String iconUrl;
}
