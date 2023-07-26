package com.internship.jobportal.service.impl;

import static java.util.Arrays.stream;

import com.internship.jobportal.dto.PaginatedResponseTemplate;
import com.internship.jobportal.dto.ResponseTemplate;
import com.internship.jobportal.dto.TagDto;
import com.internship.jobportal.dto.post.JobPostResponse;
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
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Primary
@RequiredArgsConstructor
@Service
public class TagServiceImpl implements TagService {

	private final TagRepository tagRepository;
	private final TagMapper tagMapper;

	public PaginatedResponseTemplate<List<TagDto>> getTags(int page, int size) {
		Pageable pageable = PageRequest.of(page - 1, size);
		Page<Tag> tagPage = tagRepository.findAll(pageable);
		List<TagDto> tagDtoList = tagPage
			.stream()
			.map(tagMapper::toTagDto)
			.collect(Collectors.toList());

		return PaginatedResponseTemplate.<List<TagDto>>builder()
			.code(HttpStatus.OK.value())
			.message("Successfully retrieved tags")
			.totalElements(tagRepository.count())
			.pageNumber(page)
			.pageSize(size)
			.totalPages(tagPage.getTotalPages())
			.data(tagDtoList)
			.build();
	}

	public ResponseTemplate<TagDto> getTagById(Long id) {
		Tag tag = tagRepository.findById(id)
			.orElseThrow(() -> new ResourceNotFoundException(
				"Tag not found with id: %s".formatted(id)
			));
		return ResponseTemplate.<TagDto>builder()
			.code(HttpStatus.OK.value())
			.messages("Successfully retrieved tag")
			.data(tagMapper.toTagDto(tag))
			.build();
	}

	@Override
	public List<TagDto> getTagsByIds(List<Long> ids) {
		return tagRepository.findAllById(ids)
			.stream()
			.map(tagMapper::toTagDto)
			.toList();
	}

	@Override
	public PaginatedResponseTemplate<List<TagDto>> getTagsByName(String name, int page, int size) {
		Pageable pageable = PageRequest.of(page - 1, size);
		Page<Tag> tagPage = tagRepository.findAllByNameContainingIgnoreCase(name, pageable);

		List<TagDto> tagDtoList = tagPage.stream().map(tagMapper::toTagDto).toList();

		return PaginatedResponseTemplate.<List<TagDto>>builder()
			.code(HttpStatus.OK.value())
			.message("Successfully retrieved tags")
			.totalElements(tagPage.getTotalElements())
			.pageNumber(tagPage.getNumber() + 1)
			.pageSize(tagPage.getSize())
			.totalPages(tagPage.getTotalPages())
			.data(tagDtoList)
			.build();

	}

	@Override
	public TagDto createTag(TagDto tag) {
		// check if tag already exists
		if (tagRepository.existsTagByNameEqualsIgnoreCase(tag.getName())) {
			throw new DuplicateResourceException(
				"Tag with name %s already exists".formatted(tag.getName()));
		}
		Tag newTag = new Tag();
		newTag.setName(tag.getName());
		Tag savedTag = tagRepository.save(newTag);
		return tagMapper.toTagDto(savedTag);
	}

	public boolean deleteTag(Long id) {
		if (tagRepository.existsById(id)) {
			throw new ResourceNotFoundException("Tag not found with id: %s".formatted(id));
		}
		tagRepository.deleteById(id);
		return true;
	}

}
