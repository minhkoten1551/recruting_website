package com.internship.jobportal.service.impl;

import static com.internship.jobportal.utils.FileFormatValidator.isSupportedImageFormat;
import static com.internship.jobportal.utils.UniqueFileNameGenerator.getFileExtension;

import com.internship.jobportal.dto.template.ResponseTemplate;
import com.internship.jobportal.dto.post.JobPostRequest;
import com.internship.jobportal.dto.post.JobPostResponse;
import com.internship.jobportal.dto.template.PaginatedResponseTemplate;
import com.internship.jobportal.exception.FileFormatException;
import com.internship.jobportal.exception.ResourceNotFoundException;
import com.internship.jobportal.mapper.JobPostMapper;
import com.internship.jobportal.model.Tag;
import com.internship.jobportal.model.User;
import com.internship.jobportal.repository.JobPostRepository;
import com.internship.jobportal.repository.OfficeLocationRepository;
import com.internship.jobportal.repository.TagRepository;
import com.internship.jobportal.service.CloudinaryService;
import com.internship.jobportal.service.JobPostService;
import com.internship.jobportal.model.post.JobPost;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.format.DateTimeParseException;
import java.util.Objects;
import java.util.Optional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;



import org.springframework.data.jpa.domain.Specification;
import org.springframework.http.HttpStatus;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Service;

import java.util.List;
import org.springframework.web.multipart.MultipartFile;

@Service
public class JobPostServiceImpl implements JobPostService {

	private static final String FOLDER_PATH = "icon/";
	private final JobPostRepository jobPostRepository;
	private final TagRepository tagRepository;
	private final OfficeLocationRepository officeLocationRepository;
	private final CloudinaryService cloudinaryService;
	private final JobPostMapper jobPostMapper;

	@Autowired
	public JobPostServiceImpl(
			@Qualifier("jpaJobPostRepository") JobPostRepository jobPostRepository,
			TagRepository tagRepository,
			OfficeLocationRepository officeLocationRepository,
			CloudinaryService cloudinaryService, JobPostMapper jobPostMapper
	) {
		this.jobPostRepository = jobPostRepository;
		this.tagRepository = tagRepository;
		this.officeLocationRepository = officeLocationRepository;
		this.cloudinaryService = cloudinaryService;
		this.jobPostMapper = jobPostMapper;
	}

	/**
	 * @param page: The page number for pagination
	 * @param size: The number of job posts for each page
	 * @return The list of job posts and metadata of the pagination
	 */
	public PaginatedResponseTemplate<List<JobPostResponse>> getJobPosts(int page, int size) {
		Sort sortByCreatedDate = Sort.by(Sort.Direction.DESC, "createdDate");
		if (page < 1) {
			page = 1;
		}

		Pageable pageable = PageRequest.of(page - 1, size, sortByCreatedDate);
		Page<JobPost> jobPostPage = jobPostRepository.findAll(pageable);

		List<JobPostResponse> jobPostResponseList = jobPostPage.getContent()
				.stream()
				.map(
						jobPost -> {
							JobPostResponse jobPostResponse = jobPostMapper.toJobPostToResponse(jobPost);
							if (jobPost.getIconImage() != null) {
								String iconImageUrl = cloudinaryService.getTransformedImageUrl(
										jobPost.getIconImage(), 200, 200);
								jobPostResponse.setIconImageUrl(iconImageUrl);
							}
							return jobPostResponse;
						}
				)
				.toList();

		return PaginatedResponseTemplate.<List<JobPostResponse>>builder()
				.code(HttpStatus.OK.value())
				.message("Get Job Posts Successfully")
				.totalElements(jobPostPage.getTotalElements())
				.pageNumber(page)
				.pageSize(size)
				.totalPages(jobPostPage.getTotalPages())
				.data(jobPostResponseList)
				.build();
	}

	/**
	 * @param id: The id of the job post
	 * @return The job post with the given id
	 * @throws ResourceNotFoundException if the job post with the given id is not found
	 */
	@Override
	public ResponseTemplate<JobPostResponse> getJobPostById(Long id) {
		JobPost jobPost = jobPostRepository.findById(id)
				.orElseThrow(() -> new ResourceNotFoundException(
						"Job Post not found with id: %s".formatted(id)
				));

		JobPostResponse jobPostToResponse = jobPostMapper.toJobPostToResponse(jobPost);

		if (jobPost.getIconImage() != null) {
			String iconImageUrl = cloudinaryService.getTransformedImageUrl(
					jobPost.getIconImage(), 200, 200);
			jobPostToResponse.setIconImageUrl(iconImageUrl);
		}

		return ResponseTemplate.<JobPostResponse>builder()
				.code(HttpStatus.OK.value())
				.messages("Get Job Post Successfully")
				.data(jobPostToResponse)
				.build();
	}

	@Override
	public List<JobPostResponse> postGetPostBySalary(Integer expectedSalary) {
		List<JobPost> jobPostList = jobPostRepository.getPostBySalary(expectedSalary);
		if (jobPostList == null) {
			throw new ResourceNotFoundException("No Job Post Found with Salary: " + expectedSalary);
		}
		return jobPostMapper.toJobPostToResponseList(jobPostList);
	}

	@Override
	public List<JobPostResponse> getPostBySalaryRange(Integer minSalary, Integer maxSalary) {
		if (minSalary > maxSalary) {
			throw new IllegalArgumentException("Minimum Salary Cannot be Higher than Maximum Salary!");
		}
		List<JobPost> jobPostList = jobPostRepository.getPostBySalaryRange(minSalary, maxSalary);
		if (jobPostList.isEmpty()) {
			throw new ResourceNotFoundException("No Job Post Found within Salary Range!");
		}
		return jobPostMapper.toJobPostToResponseList(jobPostList);
	}

	@Override
	public List<JobPostResponse> getPostByMinSalary(Integer minSalary) {
		List<JobPost> jobPostList = jobPostRepository.getPostByMinSalary(minSalary);
		return jobPostMapper.toJobPostToResponseList(jobPostList);
	}

	@Override
	public List<JobPostResponse> getPostByMaxSalary(Integer maxSalary) {
		List<JobPost> jobPostList = jobPostRepository.getPostByMaxSalary(maxSalary);
		return jobPostMapper.toJobPostToResponseList(jobPostList);
	}

	@Override
	public List<JobPostResponse> getPostByLocationName(String officeName) {
		List<JobPost> jobPostList = jobPostRepository.getPostByLocationName(officeName);
		if (jobPostList.isEmpty()) {
			throw new ResourceNotFoundException(
					"No Job Post Found with Location of: " + officeName);
		}
		return jobPostMapper.toJobPostToResponseList(jobPostList);
	}

	@Override
	public List<JobPostResponse> getPostByCreatedDate(LocalDate createdDate) {
		try {
			LocalDateTime createdAt = createdDate.atStartOfDay();
			List<JobPost> jobPostList = jobPostRepository.getPostByCreatedTime(createdAt);
			if (jobPostList.isEmpty()) {
				throw new ResourceNotFoundException("No Job Post Found after: " + createdDate);
			}
			return jobPostMapper.toJobPostToResponseList(jobPostList);
		} catch (DateTimeParseException e) {
			throw new IllegalArgumentException("Invalid Date Format: Should be YYYY-MM-DD");
		}
	}

	/**
	 * @param data:      The job post data contains the information of the job post
	 * @param imageFile: The icon image of the job post
	 * @return The created job post
	 * @throws FileFormatException if the icon image is not supported
	 */
	@Override
	public ResponseTemplate<JobPostResponse> createJobPost(JobPostRequest data,
														   MultipartFile imageFile
	) {

		String fileFormat = getFileExtension(
				Objects.requireNonNull(imageFile.getOriginalFilename()));

		if (!isSupportedImageFormat(fileFormat)) {
			throw new FileFormatException(
					"Unsupported file format: %s.".formatted(fileFormat)
			);
		}

		String publicId = cloudinaryService.uploadImage(imageFile, FOLDER_PATH);

		List<Tag> tags = tagRepository.findAllById(data.getTagIds());
		JobPost jobPost = jobPostMapper.toJobPostEntity(data);

		Authentication auth = SecurityContextHolder.getContext().getAuthentication();
		User user = ((User) auth.getPrincipal());

		jobPost.setIconImage(publicId);
		jobPost.setPostedBy(user);
		jobPost.setOfficeLocation(officeLocationRepository.findById(
				data.getOfficeLocationId()).get()
		);
		LocalDateTime now = LocalDateTime.now();
		jobPost.setCreatedDate(now);
		jobPost.setUpdatedDate(now);
		jobPost.setTags(tags);

		// save to Postgres
		JobPost savedJobPost = jobPostRepository.save(jobPost);

		JobPostResponse jobPostToResponse = jobPostMapper.toJobPostToResponse(savedJobPost);
		String iconImageUrl = cloudinaryService.getTransformedImageUrl(publicId, 200, 200);
		jobPostToResponse.setIconImageUrl(iconImageUrl);
		return ResponseTemplate.<JobPostResponse>builder()
				.code(HttpStatus.CREATED.value())
				.messages("Create Job Post Successfully")
				.data(jobPostToResponse)
				.build();
	}

	/**
	 * @param id:             The id of the job post
	 * @param jobPostRequest: The job post data contains the information of the job post
	 * @param iconImage:      The icon image of the job post
	 * @return The job post with updated information
	 * @throws ResourceNotFoundException if the job post with the given id is not found
	 * @throws FileFormatException       if the icon image is not supported
	 */
	@Override
	public ResponseTemplate<JobPostResponse> updateJobPost(Long id, JobPostRequest jobPostRequest,
														   MultipartFile iconImage) {
		JobPost jobPost = jobPostRepository.findById(id)
				.orElseThrow(() -> new ResourceNotFoundException(
						"Job Post not found with id: %s".formatted(id)
				));

		// Update the iconImage if a new one is provided
		if (iconImage != null && !iconImage.isEmpty()) {
			// Delete the old iconImage from Cloudinary (if it exists)
			if (jobPost.getIconImage() != null && !jobPost.getIconImage().isEmpty()) {
				cloudinaryService.deleteImage(jobPost.getIconImage());
			}
			// Upload the new iconImage to Cloudinary
			String publicId = cloudinaryService.uploadImage(iconImage, FOLDER_PATH);
			jobPost.setIconImage(publicId);
		}

		// update the fields with values form request, only if the fields are not null
		if (jobPostRequest.getJobTitle() != null) {
			jobPost.setJobTitle(jobPostRequest.getJobTitle().trim());
		}
		if (jobPostRequest.getJobDescription() != null) {
			jobPost.setJobDescription(jobPostRequest.getJobDescription().trim());
		}
		if (jobPostRequest.getOfficeLocationId() != null) {
			jobPost.setOfficeLocation(
					officeLocationRepository.findById(jobPostRequest.getOfficeLocationId()).get()
			);
		}
		if (jobPostRequest.getStartDate() != null) {
			jobPost.setStartDate(jobPostRequest.getStartDate());
		}
		if (jobPostRequest.getEndDate() != null) {
			jobPost.setEndDate(jobPostRequest.getEndDate());
		}

		Optional<Integer> expectedSalaryOpt = Optional.of(jobPostRequest.getExpectedSalary());
		expectedSalaryOpt.ifPresent(jobPost::setExpectedSalary);

		Optional<Integer> applicationLimitOpt = Optional.of(jobPostRequest.getApplicationLimit());
		applicationLimitOpt.ifPresent(jobPost::setApplicationLimit);

		if (jobPostRequest.getEmploymentType() != null) {
			jobPost.setEmploymentType(jobPostRequest.getEmploymentType().trim());
		}
		if (jobPostRequest.getTagIds() != null) {
			List<Tag> tags = tagRepository.findAllById(jobPostRequest.getTagIds());
			jobPost.setTags(tags);
		}

		jobPost.setUpdatedDate(LocalDateTime.now());

		// update to Postgres
		JobPost updatedJobPost = jobPostRepository.save(jobPost);

		return ResponseTemplate.<JobPostResponse>builder()
				.code(HttpStatus.OK.value())
				.messages("Update Job Post Successfully")
				.data(jobPostMapper.toJobPostToResponse(updatedJobPost))
				.build();
	}

	/**
	 * This method is used to delete a job post by id, and delete the icon image from Cloudinary,
	 * and delete the job post from Elasticsearch
	 *
	 * @param id: The id of the job post
	 * @return The response template with the message of the result
	 * @throws ResourceNotFoundException if the job post with the given id is not found
	 */
	@Override
	public ResponseTemplate<JobPostResponse> deleteJobPost(Long id) {
		JobPost jobPost = jobPostRepository.findById(id)
				.orElseThrow(() -> new ResourceNotFoundException("Job Post not found with id: " + id));

		if (jobPost.getIconImage() != null) {
			cloudinaryService.deleteImage(jobPost.getIconImage());
		}

		jobPostRepository.delete(jobPost);

		return ResponseTemplate.<JobPostResponse>builder()
				.code(HttpStatus.OK.value())
				.messages("Delete Job Post Successfully")
				.build();
	}

	/**
	 * This method is used to search for job posts by keyword, location, employment type, salary,
	 * tags, and sort the results by createdDate or expectedSalary with pagination. It uses the Spring
	 * Data JPA Specification to build the query.
	 *
	 * @param keyword:        The search keyword on job title (case-insensitive)
	 * @param location:       The location of the job (City)
	 * @param employmentType: The employment type of the job
	 * @param salary:         The minimum salary
	 * @param sortBy:         The field need to sorted (createdDate, expectedSalary)
	 * @param sortDirection:  Descending by default (asc, desc)
	 * @param tags:           The list of tag names to filter
	 * @param page:           The page number for pagination
	 * @param size:           The number of job posts for each page
	 * @return: The list of job posts and metadata of the search result
	 */
	public PaginatedResponseTemplate<List<JobPostResponse>> searchJobPosts(
			String keyword, String location, String employmentType, Integer salary,
			String sortBy, String sortDirection, List<String> tags, int page, int size) {

		// Request a specification
		Specification<JobPost> specification = Specification.where(null);

		// filters if given
		if (keyword != null && !keyword.isEmpty()) {
			specification = specification.and((root, query, builder) ->
					builder.like(builder.lower(root.get("jobTitle")),
							"%" + keyword.toLowerCase() + "%"));
		}

		if (location != null && !location.isEmpty()) {
			specification = specification.and((root, query, builder) ->
					builder.like(root.get("officeLocation").get("city"),
							"%" + location + "%"));
		}

		if (employmentType != null && !employmentType.isEmpty()) {
			specification = specification.and((root, query, builder) ->
					builder.equal(root.get("employmentType"), employmentType));
		}

		if (salary != null && salary > 0) {
			specification = specification.and((root, query, builder) ->
					builder.greaterThanOrEqualTo(root.get("expectedSalary"), salary));
		}

		if (tags != null && !tags.isEmpty()) {
			specification = specification.and((root, query, builder) ->
					root.join("tags").get("name").in(tags));
		}

		// Sorting
		Sort sort = null;
		if (sortBy != null && !sortBy.isEmpty()) {
			// Convert the sort direction to an enum (default to ascending)
			Sort.Direction direction =
					sortDirection != null && sortDirection.equalsIgnoreCase("desc")
							? Sort.Direction.DESC : Sort.Direction.ASC;
			String[] sortByProperties = sortBy.split(",");
			sort = Sort.by(direction, sortByProperties);
		}
		// Pagination
		Pageable pageable = PageRequest.of(page - 1, size);
		if (sort != null) {
			pageable = PageRequest.of(page - 1, size, sort);
		}

		// Perform the search with the built specification, sorting, and pagination
		Page<JobPost> jobPosts = jobPostRepository.findAll(specification, pageable);

		// Map the search results to a response object
		List<JobPostResponse> jobPostResponseList = jobPosts.getContent().stream()
				.map(
						jobPost -> {
							JobPostResponse jobPostResponse = jobPostMapper.toJobPostToResponse(jobPost);
							if (jobPost.getIconImage() != null) {
								String iconImageUrl = cloudinaryService.getTransformedImageUrl(
										jobPost.getIconImage(), 200, 200);
								jobPostResponse.setIconImageUrl(iconImageUrl);
							}
							return jobPostResponse;
						}
				)
				.toList();

		return PaginatedResponseTemplate.<List<JobPostResponse>>builder()
				.code(HttpStatus.OK.value())
				.message("Search Job Posts Successfully")
				.totalElements(jobPosts.getTotalElements())
				.pageNumber(page)
				.pageSize(size)
				.totalPages(jobPosts.getTotalPages())
				.data(jobPostResponseList)
				.build();
	}

	@Override
	public PaginatedResponseTemplate<List<JobPostResponse>> advancedSearchJobPosts(
			String keyword, String location, String employmentType, Integer salary,
			String sortBy, String sortDirection, List<String> tags, int page, int size) {

		return null;
	}

	/**
	 * This method is used to sanitize the input string from the user
	 *
	 * @param input: The input string from the user
	 * @return sanitized input
	 */
	private String sanitizeInput(String input) {
		if (input != null) {
			input = input.trim();
			input = input.toLowerCase();
			// remove if double spaces
			input = input.replaceAll("\\s+", " ");
			// remove special characters
			input = input.replaceAll("[^a-zA-Z0-9]", "");
		}
		return input;
	}
}
