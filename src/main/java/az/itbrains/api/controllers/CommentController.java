package az.itbrains.api.controllers;

import az.itbrains.api.dtos.comment.CommentCreateDTO;
import az.itbrains.api.dtos.comment.CommentHomeDTO;
import az.itbrains.api.payloads.ApiResponse;
import az.itbrains.api.services.CommentService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RequiredArgsConstructor
public class CommentController {

    private final CommentService commentService;

    @GetMapping("/posts/{postId}/comments")
    public ResponseEntity<List<CommentHomeDTO>> getByPost(@PathVariable Long postId) {
        List<CommentHomeDTO> comments = commentService.getCommentsByPostId(postId);
        return new ResponseEntity<>(comments, HttpStatus.OK);
    }

    @PostMapping("/posts/{postId}/comments/create")
    public ResponseEntity<ApiResponse> create(@PathVariable Long postId,
                                              @RequestBody CommentCreateDTO createDTO) {
        ApiResponse response = commentService.createNewComment(postId, createDTO);
        return new ResponseEntity<>(response, HttpStatus.CREATED);
    }

    @DeleteMapping("/comments/delete/{id}")
    public ResponseEntity<ApiResponse> deleteComment(@PathVariable Long id) {
        ApiResponse response = commentService.deleteComment(id);
        return new ResponseEntity<>(response, HttpStatus.OK);
    }
}