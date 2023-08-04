package com.internship.jobportal.service;

import com.internship.jobportal.dto.template.PaginatedResponseTemplate;
import com.internship.jobportal.dto.template.ResponseTemplate;
import com.internship.jobportal.dto.TagDto;

import java.util.List;

public interface TagService {

	PaginatedResponseTemplate<List<TagDto>> getTags(int page, int size);

	ResponseTemplate<TagDto> getTagById(Long id);

	List<TagDto> getTagsByIds(List<Long> ids);

	PaginatedResponseTemplate<List<TagDto>> getTags(String name, int page, int size);

	TagDto createTag(TagDto tag);

	TagDto updateTag(Long id, TagDto tag);

	ResponseTemplate<TagDto>  deleteTag(Long id);
}
