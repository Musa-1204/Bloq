package az.itbrains.api.services.impls;

import az.itbrains.api.dtos.comment.*;
import az.itbrains.api.enums.PostStatus;
import az.itbrains.api.models.Comment;
import az.itbrains.api.models.Post;
import az.itbrains.api.payloads.ApiResponse;
import az.itbrains.api.repositories.CommentRepository;
import az.itbrains.api.repositories.PostRepository;
import az.itbrains.api.services.CommentService;
import lombok.RequiredArgsConstructor;
import org.modelmapper.ModelMapper;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class CommentServiceImpl implements CommentService {

    private final CommentRepository commentRepository;
    private final PostRepository postRepository;
    private final ModelMapper modelMapper;

    @Override
    public List<CommentHomeDTO> getCommentsByPostId(Long postId) {

        if (!postRepository.existsById(postId)) {
            throw new RuntimeException("Post not found");
        }

        return commentRepository.findAllByPostIdOrderByCreatedAtAsc(postId)
                .stream()
                .map(comment -> modelMapper.map(comment, CommentHomeDTO.class))
                .toList();
    }

    @Override
    public ApiResponse createNewComment(Long postId, CommentCreateDTO createDTO) {

        Post post = postRepository.findById(postId)
                .orElseThrow(() -> new RuntimeException("Post not found"));

        if (post.getPostStatus() != PostStatus.PUBLISHED) {
            throw new RuntimeException("Cannot comment on unpublished post");
        }

        Comment comment = modelMapper.map(createDTO, Comment.class);

        comment.setPost(post);

        commentRepository.save(comment);

        return new ApiResponse(true, "Comment created successfully");
    }

    @Override
    public ApiResponse deleteComment(Long id) {

        Comment comment = commentRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Comment not found"));

        commentRepository.delete(comment);

        return new ApiResponse(true, "Comment deleted successfully");
    }
}