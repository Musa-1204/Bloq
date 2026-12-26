package az.itbrains.api.dtos.tag;

import lombok.*;
import lombok.experimental.FieldDefaults;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@FieldDefaults(level = AccessLevel.PRIVATE)
public class TagHomeDTO {

    Long id;
    String name;
    String slug;
}
