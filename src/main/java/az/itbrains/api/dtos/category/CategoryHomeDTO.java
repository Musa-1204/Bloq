package az.itbrains.api.dtos.category;

import lombok.*;
import lombok.experimental.FieldDefaults;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@FieldDefaults(level = AccessLevel.PRIVATE)
public class CategoryHomeDTO {

    Long id;

    String name;

    String slug;

    int postsCount;


}
