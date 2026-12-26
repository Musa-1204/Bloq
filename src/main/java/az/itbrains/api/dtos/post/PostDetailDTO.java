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
public class PostDetailDTO {

    Long id;

    String title;

    String slug;

    String content;

    String author_name;

    String cover_image_url;

    PostStatus postStatus;

    int views_count;

    LocalDateTime published_at;



}
