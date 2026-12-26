package az.itbrains.api.services;

import az.itbrains.api.dtos.comment.*;
import az.itbrains.api.payloads.ApiResponse;

import java.util.List;

public interface CommentService {

    List<CommentHomeDTO> getCommentsByPostId(Long postId);

    ApiResponse createNewComment(Long postId, CommentCreateDTO createDTO);

    ApiResponse deleteComment(Long id);
}