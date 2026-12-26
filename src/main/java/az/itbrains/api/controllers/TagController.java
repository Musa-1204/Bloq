package az.itbrains.api.controllers;

import az.itbrains.api.dtos.tag.TagCreateDTO;
import az.itbrains.api.dtos.tag.TagHomeDTO;
import az.itbrains.api.payloads.ApiResponse;
import az.itbrains.api.services.TagService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RequiredArgsConstructor
public class TagController {

    private final TagService tagService;

    @GetMapping("/home/all")
    public ResponseEntity<List<TagHomeDTO>> homeAll() {
        List<TagHomeDTO> tags = tagService.getHomeTags();
        return new ResponseEntity<>(tags, HttpStatus.OK);
    }

    @PostMapping("/create")
    public ResponseEntity<ApiResponse> create(@RequestBody TagCreateDTO createDTO) {
        ApiResponse response = tagService.createNewTag(createDTO);
        return new ResponseEntity<>(response, HttpStatus.CREATED);
    }

    @DeleteMapping("/delete/{id}")
    public ResponseEntity<ApiResponse> deleteTag(@PathVariable Long id) {
        ApiResponse response = tagService.deleteTag(id);
        return new ResponseEntity<>(response, HttpStatus.OK);
    }
}