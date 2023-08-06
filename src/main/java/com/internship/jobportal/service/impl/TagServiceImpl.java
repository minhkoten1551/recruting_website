package com.internship.jobportal.service.impl;

import static java.util.Arrays.stream;

import com.internship.jobportal.dto.template.PaginatedResponseTemplate;
import com.internship.jobportal.dto.template.ResponseTemplate;
import com.internship.jobportal.dto.TagDto;
import com.internship.jobportal.exception.DuplicateResourceException;
import com.internship.jobportal.exception.ResourceNotFoundException;
import com.internship.jobportal.mapper.TagMapper;
import com.internship.jobportal.model.Tag;
import com.internship.jobportal.repository.TagRepository;
import com.internship.jobportal.service.TagService;
import java.util.Objects;
import lombok.RequiredArgsConstructor;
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

	@Override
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
	public PaginatedResponseTemplate<List<TagDto>> getTags(String name, int page, int size) {
		Pageable pageable = PageRequest.of(page - 1, size);

		Page<Tag> tagPage;
		if (Objects.isNull(name)) {
			tagPage = tagRepository.findAll(pageable);
		} else {
			tagPage = tagRepository.findAllByNameContainingIgnoreCase(name, pageable);
		}

		List<TagDto> tagDtoList = tagPage.stream().map(tagMapper::toTagDto).toList();

		return PaginatedResponseTemplate.<List<TagDto>>builder()
			.code(HttpStatus.OK.value())
			.message("Successfully retrieved tags")
			.totalElements(tagPage.getTotalElements())
			.pageNumber(page)
			.pageSize(size)
			.totalPages(tagPage.getTotalPages())
			.data(tagDtoList)
			.build();

	}

	@Override
	public ResponseTemplate<TagDto> createTag(TagDto tag) {
		tag.setName(sanitizeTagName(tag.getName()));

		if (tagRepository.existsTagByNameEqualsIgnoreCase(tag.getName())) {
			throw new DuplicateResourceException(
				"Tag with name %s already exists".formatted(tag.getName()));
		}
		Tag newTag = new Tag();
		newTag.setName(tag.getName());
		Tag savedTag = tagRepository.save(newTag);

		return ResponseTemplate.<TagDto>builder()
			.code(HttpStatus.CREATED.value())
			.messages("Successfully created tag")
			.data(tagMapper.toTagDto(savedTag))
			.build();
	}

	@Override
	public ResponseTemplate<TagDto> updateTag(Long id, TagDto tag) {
		Tag existingTag = tagRepository.findById(id).orElseThrow(
			() -> new ResourceNotFoundException("Tag not found with id: %s".formatted(id))
		);
		if (tagRepository.existsTagByNameEqualsIgnoreCase(tag.getName())) {
			throw new DuplicateResourceException(
				"Tag with name %s already exists".formatted(tag.getName()));
		}


		existingTag.setName(sanitizeTagName(tag.getName()));
		Tag updatedTag = tagRepository.save(existingTag);

		return ResponseTemplate.<TagDto>builder()
			.code(HttpStatus.OK.value())
			.messages("Successfully updated tag")
			.data(tagMapper.toTagDto(updatedTag))
			.build();
	}


	@Override
	public ResponseTemplate<TagDto>  deleteTag(Long id) {
		if (!tagRepository.existsById(id)) {
			throw new ResourceNotFoundException("Tag not found with id: %s".formatted(id));
		}
		tagRepository.deleteById(id);

		return ResponseTemplate.<TagDto>builder()
			.code(HttpStatus.OK.value())
			.messages("Successfully deleted tag: %s".formatted(id))
			.build();
	}

	// sanitize tag names
	public String sanitizeTagName(String tagName) {
		return tagName.trim();
	}

}
