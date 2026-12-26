package az.itbrains.api.services.impls;

import az.itbrains.api.dtos.post.*;
import az.itbrains.api.enums.PostStatus;
import az.itbrains.api.models.*;
import az.itbrains.api.payloads.ApiResponse;
import az.itbrains.api.repositories.CategoryRepository;
import az.itbrains.api.repositories.PostRepository;
import az.itbrains.api.repositories.TagRepository;
import az.itbrains.api.services.PostService;
import lombok.RequiredArgsConstructor;
import org.modelmapper.ModelMapper;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;

@Service
@RequiredArgsConstructor
public class PostServiceImpl implements PostService {

    private final PostRepository postRepository;
    private final CategoryRepository categoryRepository;
    private final TagRepository tagRepository;
    private final ModelMapper modelMapper;

    @Override
    public List<PostHomeDTO> getHomePosts() {

        return postRepository.findAllByOrderByIdDesc()
                .stream()
                .map(post -> modelMapper.map(post, PostHomeDTO.class))
                .toList();
    }

    @Override
    public PostUpdateDTO getPostByIdOrSlug(String idOrSlug) {

        Post post;

        try {
            Long id = Long.parseLong(idOrSlug);

            post = postRepository.findById(id)
                    .orElseThrow(() -> new RuntimeException("Post not found"));

        } catch (NumberFormatException exception) {

            post = postRepository.findBySlug(idOrSlug)
                    .orElseThrow(() -> new RuntimeException("Post not found"));
        }

        post.setViews_count(post.getViews_count() + 1);

        postRepository.save(post);

        return modelMapper.map(post, PostUpdateDTO.class);
    }

    @Override
    public ApiResponse createNewPost(PostCreateDTO createDTO) {

        Post post = modelMapper.map(createDTO, Post.class);

        Category category = categoryRepository.findById(createDTO.getCategoryId())
                .orElseThrow(() -> new RuntimeException("Category not found"));

        post.setCategory(category);

        if (createDTO.getTagIds() != null) {

            List<Tag> tags = tagRepository.findAllById(createDTO.getTagIds());

            if (tags.size() != createDTO.getTagIds().size()) {
                throw new RuntimeException("One or more tags not found");
            }

            post.setTags(tags);
        }

        if (post.getPostStatus() == PostStatus.PUBLISHED) {
            post.setPublished_at(LocalDateTime.now());
        }

        if (post.getSlug() == null || post.getSlug().isBlank()) {
            post.setSlug(post.getTitle().toLowerCase().replace(" ", "-"));
        }

        if (postRepository.existsBySlug(post.getSlug())) {
            throw new RuntimeException("Post slug already exists");
        }

        postRepository.save(post);

        return new ApiResponse(true, "Post created successfully");
    }

    @Override
    public PostUpdateDTO getUpdatedPost(Long id) {

        Post post = postRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Post not found"));

        return modelMapper.map(post, PostUpdateDTO.class);
    }

    @Override
    public ApiResponse updatePost(Long id, PostUpdateDTO updateDTO) {

        Post post = postRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Post not found"));

        if (postRepository.existsBySlugAndIdNot(updateDTO.getSlug(), id)) {
            throw new RuntimeException("Post slug already exists");
        }

        post.setTitle(updateDTO.getTitle());
        post.setSlug(updateDTO.getSlug());
        post.setContent(updateDTO.getContent());
        post.setAuthor_name(updateDTO.getAuthor_name());
        post.setCover_image_url(updateDTO.getCover_image_url());

        if (updateDTO.getCategoryId() != null) {

            Category category = categoryRepository.findById(updateDTO.getCategoryId())
                    .orElseThrow(() -> new RuntimeException("Category not found"));

            post.setCategory(category);
        }

        if (updateDTO.getTagIds() != null) {

            List<Tag> tags = tagRepository.findAllById(updateDTO.getTagIds());

            if (tags.size() != updateDTO.getTagIds().size()) {
                throw new RuntimeException("One or more tags not found");
            }

            post.setTags(tags);
        }

        if (updateDTO.getPostStatus() == PostStatus.PUBLISHED
                && post.getPublished_at() == null) {

            post.setPublished_at(LocalDateTime.now());
        }

        post.setPostStatus(updateDTO.getPostStatus());

        postRepository.save(post);

        return new ApiResponse(true, "Post updated successfully");
    }

    @Override
    public ApiResponse deletePost(Long id) {

        Post post = postRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Post not found"));

        postRepository.delete(post);

        return new ApiResponse(true, "Post deleted successfully");
    }
}