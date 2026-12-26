package az.itbrains.api.models;

import az.itbrains.api.enums.PostStatus;
import jakarta.persistence.*;
import lombok.AccessLevel;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.experimental.FieldDefaults;

import java.sql.Timestamp;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Entity
@Table(name = "posts")
@FieldDefaults(level = AccessLevel.PRIVATE)
public class Post {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    Long id;

    @Column(length = 255, nullable = false)
    String title;

    @Column(length = 255, nullable = false)
    String slug;

    String content;

    @Column(length = 100, nullable = false)
    String author_name;

    @Column(length = 500, nullable = false)
    String cover_image_url;

    @Enumerated(EnumType.STRING)
    PostStatus postStatus;

    int views_count;

    LocalDateTime published_at;

    @ManyToMany
    List<Tag> tags = new ArrayList<>();

    @ManyToOne
    Category category;






}
