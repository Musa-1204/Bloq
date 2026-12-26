package az.itbrains.api.dtos.post;

import az.itbrains.api.enums.PostStatus;
import jakarta.validation.constraints.Size;
import lombok.*;
import lombok.experimental.FieldDefaults;

import java.util.List;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@FieldDefaults(level = AccessLevel.PRIVATE)
public class PostCreateDTO {

    Long categoryId;

    @Size(min = 3, max = 255,message = "title must have min 3 and max 255 characters")
    String title;

    @Size(max = 255,message = "title must have max 255 characters")
    String slug;

    String content;

    @Size(max = 100,message = "title must have max 100 characters")
    String author_name;

    @Size(max = 500,message = "title must have max 500 characters")
    String cover_image_url;

    PostStatus postStatus;

    List<Long> tagIds;








}
