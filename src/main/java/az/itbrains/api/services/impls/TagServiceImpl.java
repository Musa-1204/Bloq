package az.itbrains.api.services.impls;

import az.itbrains.api.dtos.tag.*;
import az.itbrains.api.models.Tag;
import az.itbrains.api.payloads.ApiResponse;
import az.itbrains.api.repositories.TagRepository;
import az.itbrains.api.services.TagService;
import lombok.RequiredArgsConstructor;
import org.modelmapper.ModelMapper;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class TagServiceImpl implements TagService {

    private final TagRepository tagRepository;
    private final ModelMapper modelMapper;

    @Override
    public List<TagHomeDTO> getHomeTags() {

        return tagRepository.findAllByOrderByIdDesc()
                .stream()
                .map(tag -> modelMapper.map(tag, TagHomeDTO.class))
                .toList();
    }

    @Override
    public ApiResponse createNewTag(TagCreateDTO createDTO) {

        if (tagRepository.existsByNameIgnoreCase(createDTO.getName())) {
            throw new RuntimeException("Tag name already exists");
        }

        Tag tag = modelMapper.map(createDTO, Tag.class);

        if (tag.getSlug() == null || tag.getSlug().isBlank()) {
            tag.setSlug(tag.getName().toLowerCase().replace(" ", "-"));
        }

        if (tagRepository.existsBySlug(tag.getSlug())) {
            throw new RuntimeException("Tag slug already exists");
        }

        tagRepository.save(tag);

        return new ApiResponse(true, "Tag created successfully");
    }

    @Override
    public ApiResponse deleteTag(Long id) {

        Tag tag = tagRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Tag not found"));

        tagRepository.delete(tag);

        return new ApiResponse(true, "Tag deleted successfully");
    }
}