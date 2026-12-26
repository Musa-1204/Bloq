package az.itbrains.api.dtos.comment;

import jakarta.validation.constraints.Size;
import lombok.*;
import lombok.experimental.FieldDefaults;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@FieldDefaults(level = AccessLevel.PRIVATE)
public class CommentCreateDTO {

    @Size(max = 100,message = "author name must be max 100 characters")
    String author_name;

    @Size(max = 150,message = "author mail must be max 150 characters")
    String author_email;

    @Size(min = 2, max = 1000,message = "content must be min 2 and max 1000 characters")
    String content;
}
