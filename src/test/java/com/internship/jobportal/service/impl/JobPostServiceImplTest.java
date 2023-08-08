//package com.internship.jobportal.service.impl;
//
//import static org.junit.jupiter.api.Assertions.*;
//import static org.mockito.ArgumentMatchers.any;
//import static org.mockito.ArgumentMatchers.anyList;
//import static org.mockito.ArgumentMatchers.anyLong;
//import static org.mockito.ArgumentMatchers.anyString;
//import static org.mockito.Mockito.lenient;
//import static org.mockito.Mockito.mock;
//import static org.mockito.Mockito.times;
//import static org.mockito.Mockito.verify;
//import static org.mockito.Mockito.when;
//
//import com.internship.jobportal.dto.template.PaginatedResponseTemplate;
//import com.internship.jobportal.dto.template.ResponseTemplate;
//import com.internship.jobportal.dto.post.JobPostRequest;
//import com.internship.jobportal.dto.post.JobPostResponse;
//import com.internship.jobportal.exception.FileFormatException;
//import com.internship.jobportal.exception.ResourceNotFoundException;
//import com.internship.jobportal.mapper.JobPostMapper;
//import com.internship.jobportal.mapper.JobPostMapperImpl;
//import com.internship.jobportal.mapper.OfficeLocationMapper;
//import com.internship.jobportal.mapper.OfficeLocationMapperImpl;
//import com.internship.jobportal.mapper.TagMapper;
//import com.internship.jobportal.mapper.TagMapperImpl;
//import com.internship.jobportal.mapper.UserMapper;
//import com.internship.jobportal.mapper.UserMapperImpl;
//import com.internship.jobportal.model.Tag;
//import com.internship.jobportal.model.User;
//import com.internship.jobportal.model.post.JobPost;
//import com.internship.jobportal.model.post.OfficeLocation;
//import com.internship.jobportal.repository.JobPostRepository;
//import com.internship.jobportal.repository.OfficeLocationRepository;
//import com.internship.jobportal.repository.TagRepository;
//import com.internship.jobportal.service.CloudinaryService;
//import java.util.ArrayList;
//import java.util.List;
//import java.util.Optional;
//import org.junit.jupiter.api.BeforeEach;
//import org.junit.jupiter.api.Test;
//import org.junit.jupiter.api.extension.ExtendWith;
//import org.mapstruct.factory.Mappers;
//import org.mockito.InjectMocks;
//import org.mockito.Mock;
//import org.mockito.Mockito;
//import org.mockito.Spy;
//import org.mockito.junit.jupiter.MockitoExtension;
//import org.mockito.junit.jupiter.MockitoSettings;
//import org.mockito.quality.Strictness;
//import org.springframework.boot.test.context.SpringBootTest;
//import org.springframework.data.domain.PageImpl;
//import org.springframework.data.domain.Pageable;
//import org.springframework.data.jpa.domain.Specification;
//import org.springframework.http.HttpStatus;
//import org.springframework.security.core.Authentication;
//import org.springframework.security.core.context.SecurityContext;
//import org.springframework.security.core.context.SecurityContextHolder;
//import org.springframework.security.core.userdetails.UserDetails;
//import org.springframework.test.context.ContextConfiguration;
//import org.springframework.web.multipart.MultipartFile;
//
//@ExtendWith(MockitoExtension.class)
//@MockitoSettings(strictness = Strictness.LENIENT)
//class JobPostServiceImplTest {
//
//	@Mock
//	private JobPostRepository jobPostRepository;
//
//	@Mock
//	private TagRepository tagRepository;
//
//	@Mock
//	private OfficeLocationRepository officeLocationRepository;
//
//	@Mock
//	private CloudinaryService cloudinaryService;
//
//	@Spy
//	private TagMapper tagMapper = new TagMapperImpl();
//
//	@Spy
//	private UserMapper userMapper = new UserMapperImpl();
//
//	@Spy
//	private OfficeLocationMapper officeLocationMapper = new OfficeLocationMapperImpl();
//
//	@Spy
//	private JobPostMapper jobPostMapper = new JobPostMapperImpl(userMapper, tagMapper,
//		officeLocationMapper);
//
//
//	@InjectMocks
//	private JobPostServiceImpl jobPostService;
//
//	@BeforeEach
//	void setUp() {
//
//	}
//
//	@Test
//	void testGetJobPosts() {
//		// Given
//		int page = 1;
//		int size = 10;
//		List<JobPost> jobPosts = new ArrayList<>();
//		for (int i = 1; i <= 10; i++) {
//			JobPost jobPost = new JobPost();
//			jobPost.setId((long) i);
//			jobPost.setJobTitle("Job Post " + i);
//			jobPosts.add(jobPost);
//		}
//		when(jobPostRepository.findAll(any(Pageable.class)))
//			.thenReturn(new PageImpl<>(jobPosts));
//
//		// When
//		PaginatedResponseTemplate<List<JobPostResponse>> result = jobPostService.getJobPosts(page,
//			size);
//
//		// Then
//		assertNotNull(result);
//		assertEquals(HttpStatus.OK.value(), result.getCode());
//		assertEquals(10, result.getData().size());
//	}
//
//	@Test
//	void testGetJobPostById() {
//		// Given
//		Long jobPostId = 1L;
//		JobPost jobPost = new JobPost();
//		jobPost.setId(jobPostId);
//		when(jobPostRepository.findById(jobPostId)).thenReturn(Optional.of(jobPost));
//
//		// When
//		ResponseTemplate<JobPostResponse> result = jobPostService.getJobPostById(jobPostId);
//
//		// Then
//		assertNotNull(result);
//		assertEquals(HttpStatus.OK.value(), result.getCode());
//		assertNotNull(result.getData());
//	}
//
//	@Test
//	void testGetJobPostByIdNotFound() {
//		// Given
//		Long jobPostId = 1L;
//		when(jobPostRepository.findById(jobPostId)).thenReturn(Optional.empty());
//
//		// When, Then
//		assertThrows(ResourceNotFoundException.class,
//			() -> jobPostService.getJobPostById(jobPostId));
//	}
//
//	@Test
//	void testCreateJobPost() throws FileFormatException {
//		// Given
//		JobPostRequest jobPostRequest = new JobPostRequest();
//		jobPostRequest.setJobTitle("Software Engineer");
//		jobPostRequest.setJobDescription("Job Description");
//		jobPostRequest.setOfficeLocationId(1L);
//		jobPostRequest.setTagIds(List.of(1L, 2L));
//
//		MultipartFile iconImage = mock(MultipartFile.class);
//
//		Authentication auth = mock(Authentication.class);
//		when(auth.getPrincipal()).thenReturn(new User());
//		SecurityContext securityContext = mock(SecurityContext.class);
//		when(securityContext.getAuthentication()).thenReturn(auth);
//		SecurityContextHolder.setContext(securityContext);
//
//		when(iconImage.getOriginalFilename()).thenReturn("image.jpg");
//		when(iconImage.isEmpty()).thenReturn(false);
//		when(cloudinaryService.uploadImage(any(MultipartFile.class), anyString())).thenReturn(
//			"publicId");
//		when(tagRepository.findAllById(anyList())).thenReturn(new ArrayList<>());
////		when(jobPostMapper.toJobPostEntity(jobPostRequest)).thenReturn(new JobPost());
//		when(jobPostRepository.save(any(JobPost.class))).thenAnswer(invocation -> {
//			JobPost jobPost = invocation.getArgument(0);
//			jobPost.setId(1L);
//			jobPost.setJobTitle("Software Engineer");
//			jobPost.setJobDescription("Job Description");
//			jobPost.setOfficeLocation(new OfficeLocation());
//			return jobPost;
//		});
//		when(officeLocationRepository.findById(anyLong())).thenReturn(Optional.of(new OfficeLocation()));
//
//		// When
//		ResponseTemplate<JobPostResponse> result = jobPostService.createJobPost(jobPostRequest,
//			iconImage);
//
//		// Then
//		verify(jobPostRepository, times(1)).save(any(JobPost.class));
//		verify(tagRepository, times(1)).findAllById(anyList());
//		verify(cloudinaryService, times(1)).uploadImage(any(MultipartFile.class), anyString());
//		verify(officeLocationRepository, times(1)).findById(anyLong());
//		verify(jobPostMapper, times(1)).toJobPostEntity(any(JobPostRequest.class));
//		verify(jobPostMapper, times(1)).toJobPostToResponse(any(JobPost.class));
//
//		assertNotNull(result);
//		assertEquals(HttpStatus.CREATED.value(), result.getCode());
//		assertNotNull(result.getData());
//		assertEquals("Software Engineer", result.getData().getJobTitle());
//	}
//
//	@Test
//	void testCreateJobPostWithInvalidFileFormat() throws FileFormatException {
//		// Given
//		JobPostRequest jobPostRequest = new JobPostRequest();
//		jobPostRequest.setJobTitle("Job Title");
//		// ... Set other job post data
//		MultipartFile iconImage = mock(MultipartFile.class);
//
//		when(iconImage.getOriginalFilename()).thenReturn("file.pdf");
//
//		// When, Then
//		assertThrows(
//			FileFormatException.class,
//			() -> jobPostService.createJobPost(jobPostRequest, iconImage));
//	}
//
//	@Test
//	void testUpdateJobPost() throws FileFormatException {
//		// Given
//		Long jobPostId = 1L;
//		JobPost jobPost = new JobPost();
//		jobPost.setId(jobPostId);
//		when(jobPostRepository.findById(jobPostId)).thenReturn(Optional.of(jobPost));
//
//		JobPostRequest jobPostRequest = new JobPostRequest();
//		jobPostRequest.setJobTitle("Updated Job Title");
//
//		MultipartFile iconImage = mock(MultipartFile.class);
//
//		when(iconImage.isEmpty()).thenReturn(false);
//		when(cloudinaryService.uploadImage(any(MultipartFile.class), anyString())).thenReturn(
//			"publicId");
//		when(jobPostRepository.save(any(JobPost.class))).thenReturn(jobPost);
//
//		// When
//		ResponseTemplate<JobPostResponse> result = jobPostService.updateJobPost(jobPostId,
//			jobPostRequest, iconImage);
//
//		// Then
//		verify(jobPostRepository, times(1)).findById(jobPostId);
//		verify(jobPostRepository, times(1)).save(any(JobPost.class));
//		verify(cloudinaryService, times(1)).uploadImage(any(MultipartFile.class), anyString());
//
//		assertNotNull(result);
//		assertEquals(HttpStatus.OK.value(), result.getCode());
//		assertEquals("Updated Job Title", result.getData().getJobTitle());
//	}
//
//	@Test
//	void testSearchJobPosts() {
//		// Given
//		String keyword = "Engineer";
//		String location = "New York";
//		String employmentType = "Full-Time";
//		Integer salary = 50000;
//		String sortBy = "createdDate";
//		String sortDirection = "desc";
//		List<String> tags = List.of("Java", "Spring");
//		int page = 1;
//		int size = 10;
//
//		List<JobPost> jobPosts = new ArrayList<>();
//		for (int i = 1; i <= 10; i++) {
//			JobPost jobPost = new JobPost();
//			jobPost.setId((long) i);
//			jobPost.setJobTitle("Software Engineer " + i);
//			jobPost.setOfficeLocation(OfficeLocation.builder().city("New York").build());
//			jobPost.setEmploymentType("Full-Time");
//			jobPost.setExpectedSalary(60000);
//			jobPost.setTags(
//				List.of(Tag.builder().name("Java").build(), Tag.builder().name("Spring").build()));
//			jobPosts.add(jobPost);
//		}
//
//		// Create a specification
//		Specification<JobPost> specification = Specification.where(null);
//		specification = specification.and((root, query, builder) ->
//			builder.like(builder.lower(root.get("jobTitle")),
//				"%" + keyword.toLowerCase() + "%"));
//		specification = specification.and((root, query, builder) ->
//			builder.like(root.get("officeLocation").get("city"),
//				"%" + location + "%"));
//		specification = specification.and((root, query, builder) ->
//			builder.equal(root.get("employmentType"), employmentType));
//		specification = specification.and((root, query, builder) ->
//			builder.greaterThanOrEqualTo(root.get("expectedSalary"), salary));
//		specification = specification.and((root, query, builder) ->
//			root.join("tags").get("name").in(tags));
//
//		when(jobPostRepository.findAll(any(Specification.class), any(Pageable.class)))
//			.thenReturn(new PageImpl<>(jobPosts));
//
//		// When
//		PaginatedResponseTemplate<List<JobPostResponse>> result = jobPostService.searchJobPosts(
//			keyword, location, employmentType, salary, sortBy, sortDirection, tags, page, size);
//
//		// Then
//		assertNotNull(result);
//		assertEquals(HttpStatus.OK.value(), result.getCode());
//		assertEquals(10, result.getData().size());
//	}
//
//	@Test
//	void testUpdateJobPostWhenJobPostNotFound() {
//		// Given
//		Long jobPostId = 1L;
//		JobPostRequest jobPostRequest = new JobPostRequest();
//		MultipartFile iconImage = mock(MultipartFile.class);
//
//		when(jobPostRepository.findById(jobPostId)).thenReturn(Optional.empty());
//
//		// When, Then
//		assertThrows(ResourceNotFoundException.class,
//			() -> jobPostService.updateJobPost(jobPostId, jobPostRequest, iconImage));
//	}
//
//	@Test
//	void testSearchJobPostsWhenNoKeyword() {
//		// Given
//		String keyword = null;
//		String location = null;
//		String employmentType = null;
//		Integer salary = null;
//		String sortBy = "createdDate";
//		String sortDirection = "desc";
//		List<String> tags = new ArrayList<>();
//		int page = 1;
//		int size = 10;
//
//		List<JobPost> jobPosts = new ArrayList<>();
//		for (int i = 1; i <= 10; i++) {
//			JobPost jobPost = new JobPost();
//			jobPost.setId((long) i);
//			jobPost.setJobTitle("Job Post " + i);
//			jobPosts.add(jobPost);
//		}
//
//		// Mocking the search result
//		when(jobPostRepository.findAll(any(Specification.class), any(Pageable.class)))
//			.thenReturn(new PageImpl<>(jobPosts));
//
////		when(jobPostMapper.toJobPostToResponse(any(JobPost.class))).thenReturn(
////			new JobPostResponse());
//
//		// When
//		PaginatedResponseTemplate<List<JobPostResponse>> result = jobPostService.searchJobPosts(
//			keyword, location, employmentType, salary, sortBy, sortDirection, tags, page, size);
//
//		// Then
//		assertNotNull(result);
//		assertEquals(HttpStatus.OK.value(), result.getCode());
//		assertEquals(10, result.getData().size());
//	}
//
//	@Test
//	void testSearchJobPostsWhenNoLocation() {
//		// Given
//		String keyword = null;
//		String location = null;
//		String employmentType = null;
//		Integer salary = null;
//		String sortBy = "createdDate";
//		String sortDirection = "desc";
//		List<String> tags = new ArrayList<>();
//		int page = 1;
//		int size = 10;
//
//		List<JobPost> jobPosts = new ArrayList<>();
//		for (int i = 1; i <= 10; i++) {
//			JobPost jobPost = new JobPost();
//			jobPost.setId((long) i);
//			jobPost.setJobTitle("Job Post " + i);
//			jobPosts.add(jobPost);
//		}
//
//		// Mocking the search result
//		when(jobPostRepository.findAll(any(Specification.class), any(Pageable.class)))
//			.thenReturn(new PageImpl<>(jobPosts));
//
//		// When
//		PaginatedResponseTemplate<List<JobPostResponse>> result = jobPostService.searchJobPosts(
//			keyword, location, employmentType, salary, sortBy, sortDirection, tags, page, size);
//
//		// Then
//		assertNotNull(result);
//		assertEquals(HttpStatus.OK.value(), result.getCode());
//		assertEquals(10, result.getData().size());
//
//	}
//
//	@Test
//	void testDeleteJobPost() {
//		// Given
//		Long jobPostId = 1L;
//		JobPost jobPost = new JobPost();
//		jobPost.setId(jobPostId);
//		jobPost.setJobTitle("Software Engineer");
//		jobPost.setOfficeLocation(OfficeLocation.builder().city("New York").build());
//		jobPost.setEmploymentType("Full-Time");
//		jobPost.setExpectedSalary(60000);
//		jobPost.setTags(
//			List.of(Tag.builder().name("Java").build(), Tag.builder().name("Spring").build()));
//
//		when(jobPostRepository.findById(jobPostId)).thenReturn(Optional.of(jobPost));
//
//		// When
//		jobPostService.deleteJobPost(jobPostId);
//
//		// Then
//		verify(jobPostRepository, times(1)).delete(jobPost);
//	}
//
//	@Test
//	void testDeleteJobPostWhenJobPostNotFound() {
//		// Given
//		Long jobPostId = 1L;
//
//		when(jobPostRepository.findById(jobPostId)).thenReturn(Optional.empty());
//
//		// When, Then
//		assertThrows(ResourceNotFoundException.class,
//			() -> jobPostService.deleteJobPost(jobPostId));
//	}
//}