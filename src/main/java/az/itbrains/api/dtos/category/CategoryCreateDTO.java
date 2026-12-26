package az.itbrains.api.dtos.category;

import jakarta.validation.constraints.Size;
import lombok.*;
import lombok.experimental.FieldDefaults;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@FieldDefaults(level = AccessLevel.PRIVATE)
public class CategoryCreateDTO {

    @Size(min = 3, max = 100, message = "Category name must be minimum 3 and maximum 100 characters")
    String name;

    @Size(min = 3 , max = 120, message = "category slug must be minimum 3 and maximum 120 characters")
    String slug;

    String description;




}
