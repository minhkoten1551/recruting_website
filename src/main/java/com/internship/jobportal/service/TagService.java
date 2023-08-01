package com.internship.jobportal.service;

import com.internship.jobportal.dto.PaginatedResponseTemplate;
import com.internship.jobportal.dto.ResponseTemplate;
import com.internship.jobportal.dto.TagDto;

import java.util.List;

public interface TagService {

	PaginatedResponseTemplate<List<TagDto>> getTags(int page, int size);

	ResponseTemplate<TagDto> getTagById(Long id);

	List<TagDto> getTagsByIds(List<Long> ids);

	PaginatedResponseTemplate<List<TagDto>> getTagsByName(String name, int page, int size);

	TagDto createTag(TagDto tag);

	TagDto updateTag(Long id, TagDto tag);

	ResponseTemplate<TagDto>  deleteTag(Long id);
}
