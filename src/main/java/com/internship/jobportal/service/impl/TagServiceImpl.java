package com.internship.jobportal.service.impl;

<<<<<<< HEAD
import com.internship.jobportal.model.Tag;
=======
>>>>>>> 5bddaf407533268bed19818ebdcf097cb61fff02
import com.internship.jobportal.dto.TagDto;
import com.internship.jobportal.exception.ResourceNotFoundException;
import com.internship.jobportal.mapper.JobPostMapper;
import com.internship.jobportal.mapper.TagMapper;
<<<<<<< HEAD
=======
import com.internship.jobportal.model.Tag;
>>>>>>> 5bddaf407533268bed19818ebdcf097cb61fff02
import com.internship.jobportal.repository.TagRepository;
import com.internship.jobportal.service.TagService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class TagServiceImpl implements TagService {

<<<<<<< HEAD
    TagRepository tagRepository;
    TagMapper tagMapper;
    private final JobPostMapper jobPostMapper;

    @Autowired
    public TagServiceImpl(TagRepository tagRepository,
        JobPostMapper jobPostMapper
    ) {
        this.tagRepository = tagRepository;
        this.jobPostMapper = jobPostMapper;
=======
    private final TagRepository tagRepository;
    private final TagMapper tagMapper;

    @Autowired
    public TagServiceImpl(TagRepository tagRepository,
        TagMapper tagMapper, JobPostMapper jobPostMapper
    ) {
        this.tagRepository = tagRepository;
        this.tagMapper = tagMapper;
>>>>>>> 5bddaf407533268bed19818ebdcf097cb61fff02
    }

    public List<TagDto> getTags() {
        List<TagDto> all = tagRepository.findAll()
            .stream()
<<<<<<< HEAD
            .map(TagMapper.INSTANCE::toDto)
=======
            .map(tagMapper::toTagDto)
>>>>>>> 5bddaf407533268bed19818ebdcf097cb61fff02
            .collect(Collectors.toList());
        return all;
    }

    public TagDto getTagById(Long id) {
        Tag tag = tagRepository.findById(id)
            .orElseThrow(() -> new ResourceNotFoundException(
                "Tag not found with id: %s".formatted(id)
            ));
<<<<<<< HEAD
        return tagMapper.INSTANCE.toDto(tag);
=======
        return tagMapper.INSTANCE.toTagDto(tag);
>>>>>>> 5bddaf407533268bed19818ebdcf097cb61fff02
    }

    @Override
    public List<TagDto> getTagsByIds(List<Long> ids) {
        return tagRepository.findAllById(ids)
            .stream()
<<<<<<< HEAD
            .map(tagMapper::toDto)
=======
            .map(tagMapper::toTagDto)
>>>>>>> 5bddaf407533268bed19818ebdcf097cb61fff02
            .toList();
    }

    @Override
    public List<TagDto> getTagsByName(String name) {
        return tagRepository.findByName(name)
            .stream()
<<<<<<< HEAD
            .map(jobPostMapper::toDto)
=======
            .map(tagMapper::toTagDto)
>>>>>>> 5bddaf407533268bed19818ebdcf097cb61fff02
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
