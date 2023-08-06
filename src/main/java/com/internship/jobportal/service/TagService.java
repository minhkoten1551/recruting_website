package com.internship.jobportal.service;

import com.internship.jobportal.dto.template.PaginatedResponseTemplate;
import com.internship.jobportal.dto.template.ResponseTemplate;
import com.internship.jobportal.dto.TagDto;

import com.internship.jobportal.model.Tag;
import java.util.List;

public interface TagService {

	/**
	 * This method is used to get all the tags
	 *
	 * @param page The page number
	 * @param size The page size
	 * @return A ResponseTemplate containing the tags
	 */
	PaginatedResponseTemplate<List<TagDto>> getTags(int page, int size);

	/**
	 * This method is used to get the details of a tag
	 *
	 * @param id The id of the tag
	 * @return A ResponseTemplate containing the tag details
	 */
	ResponseTemplate<TagDto> getTagById(Long id);

	/**
	 * This method is used to get all the tags
	 *
	 * @param name The name of the tag (optional)
	 * @param page The page number
	 * @param size The page size
	 * @return A ResponseTemplate containing the list of tags
	 */
	PaginatedResponseTemplate<List<TagDto>> getTags(String name, int page, int size);

	/**
	 * This method is used to create a new tag
	 *
	 * @param tag The tag to be created
	 * @return A ResponseTemplate containing the created tag
	 */
	ResponseTemplate<TagDto> createTag(TagDto tag);

	/**
	 * This method is used to update a tag
	 *
	 * @param id  The id of the tag to be updated
	 * @param tag The tag to be updated
	 * @return A ResponseTemplate containing the updated tag
	 */
	ResponseTemplate<TagDto> updateTag(Long id, TagDto tag);

	/**
	 * This method is used to delete a tag
	 *
	 * @param id The id of the tag to be deleted
	 * @return A ResponseTemplate containing the deleted tag
	 */
	ResponseTemplate<TagDto>  deleteTag(Long id);
}
