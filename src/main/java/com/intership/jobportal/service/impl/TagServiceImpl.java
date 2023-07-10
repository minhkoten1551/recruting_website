package com.intership.jobportal.service.impl;

import com.intership.jobportal.dto.TagDto;
import com.intership.jobportal.exception.ResourceNotFoundException;
import com.intership.jobportal.mapper.JobPostMapper;
import com.intership.jobportal.mapper.TagMapper;
import com.intership.jobportal.model.Tag;
import com.intership.jobportal.repository.TagRepository;
import com.intership.jobportal.service.TagService;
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
