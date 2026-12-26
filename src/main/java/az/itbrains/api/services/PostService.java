package az.itbrains.api.services;

import az.itbrains.api.dtos.post.*;
import az.itbrains.api.payloads.ApiResponse;

import java.util.List;

public interface PostService {

    List<PostHomeDTO> getHomePosts();

    PostUpdateDTO getPostByIdOrSlug(String idOrSlug);

    ApiResponse createNewPost(PostCreateDTO createDTO);

    PostUpdateDTO getUpdatedPost(Long id);

    ApiResponse updatePost(Long id, PostUpdateDTO updateDTO);

    ApiResponse deletePost(Long id);
}