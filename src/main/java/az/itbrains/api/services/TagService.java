package az.itbrains.api.services;

import az.itbrains.api.dtos.tag.*;
import az.itbrains.api.payloads.ApiResponse;

import java.util.List;

public interface TagService {

    List<TagHomeDTO> getHomeTags();

    ApiResponse createNewTag(TagCreateDTO createDTO);

    ApiResponse deleteTag(Long id);
}