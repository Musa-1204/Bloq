package az.itbrains.api.repositories;

import az.itbrains.api.models.Post;
import az.itbrains.api.models.PostStatus;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;

public interface PostRepository extends JpaRepository<Post, Long> {

    List<Post> findAllByOrderByIdDesc();

    List<Post> findAllByStatusOrderByIdDesc(PostStatus status);

    List<Post> findAllByCategoryIdOrderByIdDesc(Long categoryId);

    Optional<Post> findBySlug(String slug);

    boolean existsByCategoryId(Long categoryId);

    boolean existsBySlug(String slug);

    boolean existsBySlugAndIdNot(String slug, Long id);

    boolean existsByTitleIgnoreCase(String title);
}