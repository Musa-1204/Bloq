package az.itbrains.api.controllers;

import az.itbrains.api.dtos.post.PostCreateDTO;
import az.itbrains.api.dtos.post.PostHomeDTO;
import az.itbrains.api.dtos.post.PostUpdateDTO;
import az.itbrains.api.payloads.ApiResponse;
import az.itbrains.api.services.PostService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RequiredArgsConstructor
public class PostController {

    private final PostService postService;

    @GetMapping("/home/all")
    public ResponseEntity<List<PostHomeDTO>> homeAll() {
        List<PostHomeDTO> posts = postService.getHomePosts();
        return new ResponseEntity<>(posts, HttpStatus.OK);
    }

    @GetMapping("/{idOrSlug}")
    public ResponseEntity<PostUpdateDTO> getByIdOrSlug(@PathVariable String idOrSlug) {
        PostUpdateDTO post = postService.getPostByIdOrSlug(idOrSlug);
        return new ResponseEntity<>(post, HttpStatus.OK);
    }

    @PostMapping("/create")
    public ResponseEntity<ApiResponse> create(@RequestBody PostCreateDTO createDTO) {
        ApiResponse response = postService.createNewPost(createDTO);
        return new ResponseEntity<>(response, HttpStatus.CREATED);
    }

    @GetMapping("/update/{id}")
    public ResponseEntity<PostUpdateDTO> getUpdatedPost(@PathVariable Long id) {
        PostUpdateDTO post = postService.getUpdatedPost(id);
        return new ResponseEntity<>(post, HttpStatus.OK);
    }

    @PutMapping("/update/{id}")
    public ResponseEntity<ApiResponse> updatePost(@PathVariable Long id,
                                                  @RequestBody PostUpdateDTO updateDTO) {
        ApiResponse response = postService.updatePost(id, updateDTO);
        return new ResponseEntity<>(response, HttpStatus.OK);
    }

    @DeleteMapping("/delete/{id}")
    public ResponseEntity<ApiResponse> deletePost(@PathVariable Long id) {
        ApiResponse response = postService.deletePost(id);
        return new ResponseEntity<>(response, HttpStatus.OK);
    }
}