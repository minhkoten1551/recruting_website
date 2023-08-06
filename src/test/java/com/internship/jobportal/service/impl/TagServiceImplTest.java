package com.internship.jobportal.service.impl;

import com.internship.jobportal.dto.template.PaginatedResponseTemplate;
import com.internship.jobportal.dto.template.ResponseTemplate;
import com.internship.jobportal.dto.TagDto;
import com.internship.jobportal.exception.DuplicateResourceException;
import com.internship.jobportal.exception.ResourceNotFoundException;
import com.internship.jobportal.mapper.TagMapper;
import com.internship.jobportal.mapper.TagMapperImpl;
import com.internship.jobportal.model.Tag;
import com.internship.jobportal.repository.TagRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.Spy;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.Collections;
import java.util.List;
import java.util.Optional;
import org.springframework.data.domain.PageImpl;
import org.springframework.data.domain.Pageable;
import org.springframework.http.HttpStatus;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class TagServiceImplTest {

	@Mock
	private TagRepository tagRepository;

	@Spy
	private TagMapper tagMapper = new TagMapperImpl();

	@InjectMocks
	private TagServiceImpl tagService;

	@BeforeEach
	void setUp() {
		lenient().when(tagRepository.findById(anyLong())).thenReturn(Optional.of(new Tag()));

	}

	@Test
	void testGetTags() {
		// Given
		int page = 1;
		int size = 10;
		List<Tag> mockTags = Collections.singletonList(new Tag());
		when(tagRepository.findAll(any(Pageable.class))).thenReturn(new PageImpl<>(mockTags));

		// When
		PaginatedResponseTemplate<List<TagDto>> result = tagService.getTags(page, size);

		// Then
		assertNotNull(result);
		assertEquals(HttpStatus.OK.value(), result.getCode());
		assertEquals(1, result.getData().size());
	}

	@Test
	void testGetTagById() {
		// Given
		Long tagId = 1L;
		Tag mockTag = new Tag();
		when(tagRepository.findById(tagId)).thenReturn(Optional.of(mockTag));

		// When
		ResponseTemplate<TagDto> result = tagService.getTagById(tagId);

		// Then

		verify(tagRepository, times(1)).findById(tagId);
		verify(tagMapper, times(1)).toTagDto(mockTag);

		assertNotNull(result);
		assertEquals(HttpStatus.OK.value(), result.getCode());
		assertNotNull(result.getData());
	}

	@Test
	void testGetTagByIdNotFound() {
		// Given
		Long tagId = -1L;
		when(tagRepository.findById(tagId)).thenReturn(Optional.empty());

		// When, Then
		assertThrows(ResourceNotFoundException.class, () -> tagService.getTagById(tagId));
	}

	@Test
	void testCreateTag() {
		// Given
		TagDto requestTagDto = new TagDto();
		requestTagDto.setName("New Tag");
		Tag mockSavedTag = new Tag();
		mockSavedTag.setId(1L);
		mockSavedTag.setName("New Tag");

		when(tagRepository.existsTagByNameEqualsIgnoreCase(requestTagDto.getName())).thenReturn(false);
		when(tagRepository.save(any(Tag.class))).thenReturn(mockSavedTag);
//		when(tagMapper.toTagDto(any(Tag.class))).thenReturn(requestTagDto);

		// When
		ResponseTemplate<TagDto> response = tagService.createTag(requestTagDto);

		// Then
		verify(tagRepository, times(1)).existsTagByNameEqualsIgnoreCase(requestTagDto.getName());
		verify(tagRepository, times(1)).save(any(Tag.class));
		verify(tagMapper, times(1)).toTagDto(any(Tag.class));

		assertNotNull(response);
		assertEquals(HttpStatus.CREATED.value(), response.getCode());
		assertEquals(requestTagDto.getName(), response.getData().getName());
	}

	@Test
	void testCreateTagDuplicate() {
		// Given
		TagDto requestTagDto = new TagDto();
		requestTagDto.setName("Existing Tag");
		when(tagRepository.existsTagByNameEqualsIgnoreCase(requestTagDto.getName())).thenReturn(true);

		// When, Then
		assertThrows(DuplicateResourceException.class, () -> tagService.createTag(requestTagDto));
	}

	@Test
	void testUpdateTag() {
		// Given
		Long tagId = 1L;
		TagDto requestTagDto = new TagDto();
		requestTagDto.setName("Updated Tag");
		Tag mockTag = new Tag();
		mockTag.setId(tagId);
		mockTag.setName("Existing Tag");

		when(tagRepository.findById(tagId)).thenReturn(Optional.of(mockTag));
		when(tagRepository.existsTagByNameEqualsIgnoreCase(requestTagDto.getName())).thenReturn(false);
		when(tagRepository.save(any(Tag.class))).thenReturn(mockTag);

		// When
//		TagDto result = tagService.updateTag(tagId, requestTagDto);
		ResponseTemplate<TagDto> result = tagService.updateTag(tagId, requestTagDto);

		// Then
		verify(tagRepository, times(1)).findById(tagId);
		verify(tagRepository, times(1)).existsTagByNameEqualsIgnoreCase(requestTagDto.getName());
		verify(tagRepository, times(1)).save(any(Tag.class));

		assertNotNull(result);
		assertEquals(requestTagDto.getName(), result.getData().getName());
	}

	@Test
	void testUpdateTagNotFound() {
		// Given
		Long tagId = -1L;
		TagDto requestTagDto = new TagDto();
		requestTagDto.setName("Updated Tag");

		when(tagRepository.findById(tagId)).thenReturn(Optional.empty());

		// When, Then
		assertThrows(ResourceNotFoundException.class, () -> tagService.updateTag(tagId, requestTagDto));
	}

	@Test
	void testUpdateTagDuplicate() {
		// Given
		Long tagId = 1L;
		TagDto requestTagDto = new TagDto();
		requestTagDto.setName("Existing Tag");
		Tag mockTag = new Tag();
		mockTag.setId(tagId);
		mockTag.setName("Existing Tag");
		when(tagRepository.findById(tagId)).thenReturn(Optional.of(mockTag));
		when(tagRepository.existsTagByNameEqualsIgnoreCase(requestTagDto.getName())).thenReturn(true);

		// When, Then
		assertThrows(DuplicateResourceException.class, () -> tagService.updateTag(tagId, requestTagDto));
	}

	@Test
	void testDeleteTag() {
		// Given
		Long tagId = 1L;
		Tag mockTag = new Tag();
		mockTag.setId(tagId);
		mockTag.setName("Existing Tag");
		when(tagRepository.existsById(tagId)).thenReturn(true);

		// When
		ResponseTemplate<TagDto> response = tagService.deleteTag(tagId);

		// Then
		assertNotNull(response);
		assertEquals(HttpStatus.OK.value(), response.getCode());
	}

}