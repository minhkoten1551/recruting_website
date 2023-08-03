package com.internship.jobportal.service.impl;

import com.internship.jobportal.dto.PaginatedResponseTemplate;
import com.internship.jobportal.dto.ResponseTemplate;
import com.internship.jobportal.dto.post.OfficeLocationDto;
import com.internship.jobportal.exception.DuplicateResourceException;
import com.internship.jobportal.exception.ResourceNotFoundException;
import com.internship.jobportal.mapper.OfficeLocationMapper;
import com.internship.jobportal.model.cv.Application;
import com.internship.jobportal.model.post.OfficeLocation;
import com.internship.jobportal.repository.OfficeLocationRepository;
import com.internship.jobportal.service.OfficeLocationService;
import com.internship.jobportal.utils.DtoUtil;
import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class OfficeLocationServiceImpl implements OfficeLocationService {

	private final OfficeLocationRepository officeLocationRepository;
	private final OfficeLocationMapper officeLocationMapper;

	@Override
	public PaginatedResponseTemplate<List<OfficeLocationDto>> getOfficeLocationsByKeyword(
		String keyword, int page, int size) {
		Specification<OfficeLocation> specification = Specification.where(null);

		if (keyword != null && !keyword.isEmpty()) {
			specification = specification.and(
				// filter by office name, street, district, city, country
				(Specification<OfficeLocation>) (root, criteriaQuery, criteriaBuilder) -> criteriaBuilder
					.or(criteriaBuilder.like(root.get("officeName"), "%" + keyword + "%"),
						criteriaBuilder.like(root.get("street"), "%" + keyword + "%"),
						criteriaBuilder.like(root.get("district"), "%" + keyword + "%"),
						criteriaBuilder.like(root.get("city"), "%" + keyword + "%"),
						criteriaBuilder.like(root.get("country"), "%" + keyword + "%")));
		}

		Pageable pageable = PageRequest.of(page - 1, size);
		Page<OfficeLocation> officeLocationPage = officeLocationRepository
			.findAll(specification, pageable);

		List<OfficeLocationDto> officeLocationDtoList = officeLocationPage.getContent()
			.stream()
			.map(officeLocationMapper::toOfficeLocationDto)
			.toList();

		return PaginatedResponseTemplate.<List<OfficeLocationDto>>builder()
			.code(HttpStatus.OK.value())
			.message("Successfully retrieved office locations")
			.totalElements(officeLocationPage.getTotalElements())
			.pageNumber(page)
			.pageSize(size)
			.totalPages(officeLocationPage.getTotalPages())
			.data(officeLocationDtoList)
			.build();
	}

	@Override
	public ResponseTemplate<OfficeLocationDto> getOfficeLocationById(Long id) {

		Optional<OfficeLocation> officeLocationOptional = officeLocationRepository.findById(id);
		OfficeLocation officeLocation = officeLocationOptional.orElseThrow(() ->
			new ResourceNotFoundException("Office location not found with id: " + id));

		return ResponseTemplate.<OfficeLocationDto>builder()
			.code(HttpStatus.OK.value())
			.messages("Successfully retrieved office location")
			.data(officeLocationMapper.toOfficeLocationDto(officeLocation))
			.build();
	}

	@Override
	public ResponseTemplate<OfficeLocationDto> createOfficeLocation(
		OfficeLocationDto officeLocation) {

		OfficeLocation newOfficeLocation = officeLocationMapper.toOfficeLocationEntity(
			officeLocation);
		// set created and updated time
		newOfficeLocation.setCreatedAt(LocalDateTime.now());
		newOfficeLocation.setUpdatedAt(LocalDateTime.now());
		// save new office location
		OfficeLocation savedOfficeLocation = officeLocationRepository
			.save(newOfficeLocation);

		return ResponseTemplate.<OfficeLocationDto>builder()
			.code(HttpStatus.CREATED.value())
			.messages("Successfully created office location")
			.data(officeLocationMapper.toOfficeLocationDto(savedOfficeLocation))
			.build();
	}

	@Override
	public ResponseTemplate<OfficeLocationDto> updateOfficeLocation(Long id,
		OfficeLocationDto officeLocationDto) {
		if (!officeLocationRepository.existsById(id)) {
			throw new ResourceNotFoundException(
				"Office location not found with id: %s".formatted(id));
		}

		OfficeLocation updatedOfficeLocation = officeLocationRepository.findById(id).get();

		if (officeLocationDto.getOfficeName() != null && !officeLocationDto.getOfficeName()
			.isEmpty()) {
			updatedOfficeLocation.setOfficeName(officeLocationDto.getOfficeName().trim());
		}
		if (officeLocationDto.getStreet() != null && !officeLocationDto.getStreet().isEmpty()) {
			updatedOfficeLocation.setStreet(officeLocationDto.getStreet().trim());
		}
		if (officeLocationDto.getDistrict() != null && !officeLocationDto.getDistrict().isEmpty()) {
			updatedOfficeLocation.setDistrict(officeLocationDto.getDistrict().trim());
		}
		if (officeLocationDto.getCity() != null && !officeLocationDto.getCity().isEmpty()) {
			updatedOfficeLocation.setCity(officeLocationDto.getCity().trim());
		}
		if (officeLocationDto.getCountry() != null && !officeLocationDto.getCountry().isEmpty()) {
			updatedOfficeLocation.setCountry(officeLocationDto.getCountry().trim());
		}
		officeLocationRepository.save(updatedOfficeLocation);

		return ResponseTemplate.<OfficeLocationDto>builder()
			.code(HttpStatus.OK.value())
			.messages("Successfully updated office location")
			.data(officeLocationMapper.toOfficeLocationDto(updatedOfficeLocation))
			.build();

	}

	@Override
	public ResponseTemplate<OfficeLocationDto> deleteOfficeLocation(Long id) {
		OfficeLocation officeLocation = officeLocationRepository.findById(id)
			.orElseThrow(() -> new ResourceNotFoundException(
				"Office location not found with id: %s".formatted(id)));

		officeLocationRepository.delete(officeLocation);

		return ResponseTemplate.<OfficeLocationDto>builder()
			.code(HttpStatus.OK.value())
			.messages("Successfully deleted office location")
			.build();
	}
}
