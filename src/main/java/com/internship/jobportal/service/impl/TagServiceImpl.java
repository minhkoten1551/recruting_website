package com.internship.jobportal.service.impl;

import com.internship.jobportal.dto.TagDto;
import com.internship.jobportal.exception.DuplicateResourceException;
import com.internship.jobportal.exception.ResourceNotFoundException;
import com.internship.jobportal.mapper.JobPostMapper;
import com.internship.jobportal.mapper.TagMapper;
import com.internship.jobportal.model.Tag;
import com.internship.jobportal.repository.TagRepository;
import com.internship.jobportal.service.TagService;
import java.util.Optional;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Primary;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Primary
@RequiredArgsConstructor
@Service
public class TagServiceImpl implements TagService {

	private final TagRepository tagRepository;
	private final TagMapper tagMapper;

	public List<TagDto> getTags() {
		List<TagDto> all = tagRepository.findAll()
			.stream()
			.map(tagMapper::toTagDto)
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
			.map(tagMapper::toTagDto)
			.collect(Collectors.toList());
	}

	@Override
	public TagDto createTagByName(TagDto tag) {
		// check if tag already exists
		if (tagRepository.existsTagByNameIgnoreCase(tag.getName())) {
			throw new DuplicateResourceException(
				"Tag with name %s already exists".formatted(tag.getName()));
		}
		Tag newTag = new Tag();
		newTag.setName(tag.getName());
		Tag savedTag = tagRepository.save(newTag);
		return tagMapper.toTagDto(savedTag);
	}


}
