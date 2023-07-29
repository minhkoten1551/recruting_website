package com.internship.jobportal.service.impl;

<<<<<<< HEAD
<<<<<<< HEAD
import com.internship.jobportal.model.Tag;
=======
>>>>>>> 5bddaf407533268bed19818ebdcf097cb61fff02
=======
import static java.util.Arrays.stream;

import com.internship.jobportal.dto.PaginatedResponseTemplate;
import com.internship.jobportal.dto.ResponseTemplate;
>>>>>>> 192277a0e67e0c7855a5dad644225a485a151bef
import com.internship.jobportal.dto.TagDto;
import com.internship.jobportal.exception.DuplicateResourceException;
import com.internship.jobportal.exception.ResourceNotFoundException;
import com.internship.jobportal.mapper.TagMapper;
<<<<<<< HEAD
=======
import com.internship.jobportal.model.Tag;
>>>>>>> 5bddaf407533268bed19818ebdcf097cb61fff02
import com.internship.jobportal.repository.TagRepository;
import com.internship.jobportal.service.TagService;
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

<<<<<<< HEAD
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
=======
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
>>>>>>> 192277a0e67e0c7855a5dad644225a485a151bef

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
		tag.setName(sanitizeTagName(tag.getName()));

		if (tagRepository.existsTagByNameEqualsIgnoreCase(tag.getName())) {
			throw new DuplicateResourceException(
				"Tag with name %s already exists".formatted(tag.getName()));
		}
		Tag newTag = new Tag();
		newTag.setName(tag.getName());
		Tag savedTag = tagRepository.save(newTag);
		return tagMapper.toTagDto(savedTag);
	}

	@Override
	public boolean deleteTag(Long id) {
		if (tagRepository.existsById(id)) {
			throw new ResourceNotFoundException("Tag not found with id: %s".formatted(id));
		}
		tagRepository.deleteById(id);
		return true;
	}

	// sanitize tag names
	public String sanitizeTagName(String tagName) {
		return tagName.trim().toLowerCase();
	}

}
