package az.itbrains.api.dtos.tag;

import jakarta.validation.constraints.Size;
import lombok.*;
import lombok.experimental.FieldDefaults;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@FieldDefaults(level = AccessLevel.PRIVATE)
public class TagCreateDTO {

    @Size(max = 50,message = "tag name must have max 50 characters")
    String name;

    @Size(max = 60, message = "tag slug must have max 60 characters")
    String slug;
}
