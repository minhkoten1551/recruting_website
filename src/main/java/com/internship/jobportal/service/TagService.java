package com.internship.jobportal.service;

import com.internship.jobportal.dto.TagDto;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public interface TagService {

  List<TagDto> getTags();

  TagDto getTagById(Long id);

  List<TagDto> getTagsByIds(List<Long> ids);

  List<TagDto> getTagsByName(String name);

  TagDto createTagByName(String name);
}
