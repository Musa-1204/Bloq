package az.itbrains.api.dtos.post;

import az.itbrains.api.enums.PostStatus;
import lombok.*;
import lombok.experimental.FieldDefaults;

import java.time.LocalDateTime;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@FieldDefaults(level = AccessLevel.PRIVATE)
public class PostHomeDTO {

    Long id;
    String title;
    String slug;
    String author_name;
    String cover_image_url;
    PostStatus status;
    int views_count;
    LocalDateTime published_at;
}
