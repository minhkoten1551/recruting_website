package com.internship.jobportal.service.impl;

import com.internship.jobportal.dto.TagDto;
import com.internship.jobportal.exception.ResourceNotFoundException;
import com.internship.jobportal.mapper.JobPostMapper;
import com.internship.jobportal.mapper.TagMapper;
import com.internship.jobportal.model.Tag;
import com.internship.jobportal.repository.TagRepository;
import com.internship.jobportal.service.TagService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class TagServiceImpl implements TagService {

    TagRepository tagRepository;
    TagMapper tagMapper;
    private final JobPostMapper jobPostMapper;

    @Autowired
    public TagServiceImpl(TagRepository tagRepository,
        JobPostMapper jobPostMapper
    ) {
        this.tagRepository = tagRepository;
        this.jobPostMapper = jobPostMapper;
    }

    public List<TagDto> getTags() {
        List<TagDto> all = tagRepository.findAll()
            .stream()
            .map(TagMapper.INSTANCE::toTagDto)
            .collect(Collectors.toList());
        return all;
    }

    public TagDto getTagById(Long id) {
        Tag tag = tagRepository.findById(id)
            .orElseThrow(() -> new ResourceNotFoundException(
                "Tag not found with id: %s".formatted(id)
            ));
        return tagMapper.INSTANCE.toTagDto(tag);
    }

    @Override
    public List<TagDto> getTagsByIds(List<Long> ids) {
        return tagRepository.findAllById(ids)
            .stream()
            .map(tagMapper::toTagDto)
            .toList();
    }

    @Override
    public List<TagDto> getTagsByName(String name) {
        return tagRepository.findByName(name)
            .stream()
            .map(jobPostMapper::toTagDto)
            .collect(Collectors.toList());
    }

    @Override
    public TagDto createTagByName(String name) {
//        Optional<Tag> existingTag = tagRepository.findByName(name);
//        if (existingTag.isPresent()) {
//            throw new DuplicateResourceException("Tag with name '" + name + "' already exists");
//        }
//        Tag tag = new Tag();
//        tag.setName(name);
//        Tag savedTag = tagRepository.save(tag);
//        return tagMapper.toDto(savedTag);
        return null;
    }


}
