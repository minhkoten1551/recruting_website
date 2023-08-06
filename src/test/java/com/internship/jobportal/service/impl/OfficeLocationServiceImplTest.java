package com.internship.jobportal.service.impl;

import static org.assertj.core.api.Assertions.assertThat;
import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.anyLong;
import static org.mockito.ArgumentMatchers.eq;
import static org.mockito.Mockito.times;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

import com.internship.jobportal.dto.template.PaginatedResponseTemplate;
import com.internship.jobportal.dto.template.ResponseTemplate;
import com.internship.jobportal.dto.post.OfficeLocationDto;
import com.internship.jobportal.exception.ResourceNotFoundException;
import com.internship.jobportal.mapper.OfficeLocationMapper;
import com.internship.jobportal.mapper.OfficeLocationMapperImpl;
import com.internship.jobportal.model.post.OfficeLocation;
import com.internship.jobportal.repository.OfficeLocationRepository;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.Spy;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageImpl;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.test.context.TestPropertySource;

@ExtendWith(MockitoExtension.class)
@TestPropertySource(locations = "classpath:application-test.yml", properties = "spring.config.location=classpath:application-test.yml")
public class OfficeLocationServiceImplTest {

	@Mock
	private OfficeLocationRepository officeLocationRepository;

	@Spy
	private OfficeLocationMapper officeLocationMapper = new OfficeLocationMapperImpl();

	@InjectMocks
	private OfficeLocationServiceImpl officeLocationService;

	@BeforeEach
	public void setUp() {

	}

	@Test
	public void testGetOfficeLocationByKeyword() {
		// Given
		String keyword = "City";
		int page = 1;
		int size = 10;
		List<OfficeLocation> officeLocations = new ArrayList<>();
		Pageable pageable = PageRequest.of(page, size);
		Page<OfficeLocation> officeLocationPage = new PageImpl<>(officeLocations, pageable, 0);
		when(officeLocationRepository.findAll(any(Specification.class), any(Pageable.class)))
			.thenReturn(officeLocationPage);

		// When
		PaginatedResponseTemplate<List<OfficeLocationDto>> result =
			officeLocationService.getOfficeLocationsByKeyword(keyword, page, size);

		// Then
		verify(officeLocationMapper, times(officeLocations.size())).toOfficeLocationDto(any());

		assertEquals(officeLocations.size(), result.getData().size());
		assertEquals(officeLocationPage.getTotalPages(), result.getTotalPages());
		assertEquals(officeLocationPage.getTotalElements(), result.getTotalElements());
		assertEquals(officeLocationPage.getNumber(), result.getPageNumber());
		assertEquals(officeLocationPage.getSize(), result.getPageSize());

	}

	@Test
	public void testGetOfficeLocationById() {
		// Given
		Long id = 1L;
		OfficeLocation officeLocation = new OfficeLocation();
		officeLocation.setId(id);
		officeLocation.setStreet("Street");
		officeLocation.setDistrict("District");
		officeLocation.setCity("City");
		officeLocation.setCountry("Country");

		Optional<OfficeLocation> officeLocationOptional = Optional.of(officeLocation);
		when(officeLocationRepository.findById(anyLong())).thenReturn(officeLocationOptional);

		// When
		ResponseTemplate<OfficeLocationDto> result = officeLocationService.getOfficeLocationById(
			id);

		// Then
		verify(officeLocationRepository).findById(anyLong());
		verify(officeLocationMapper).toOfficeLocationDto(any());

		assertEquals(officeLocationOptional.get().getStreet(), result.getData().getStreet());
		assertEquals(officeLocationOptional.get().getDistrict(), result.getData().getDistrict());
		assertEquals(officeLocationOptional.get().getCity(), result.getData().getCity());
		assertEquals(officeLocationOptional.get().getCountry(), result.getData().getCountry());
	}

	@Test
	public void testGetOfficeLocationByIdNotFound() {
		// Given
		Long id = -1L;
		when(officeLocationRepository.findById(anyLong())).thenReturn(Optional.empty());

		// When and Then
		assertThrows(ResourceNotFoundException.class,
			() -> officeLocationService.getOfficeLocationById(id));
	}

	@Test
	public void testCreateOfficeLocation() {
		// Given
		OfficeLocationDto officeLocationDto = new OfficeLocationDto();
		OfficeLocation officeLocationEntity = new OfficeLocation();
		officeLocationEntity.setId(1L);


		when(officeLocationMapper.toOfficeLocationEntity(any())).thenReturn(officeLocationEntity);
		when(officeLocationRepository.save(any())).thenReturn(officeLocationEntity);

		// When
		ResponseTemplate<OfficeLocationDto> result = officeLocationService.createOfficeLocation(
			officeLocationDto);

		// Then
		verify(officeLocationMapper).toOfficeLocationEntity(any());
		verify(officeLocationRepository).save(any());
		verify(officeLocationMapper).toOfficeLocationDto(any());

		assertThat(result.getData().getId()).isEqualTo(officeLocationEntity.getId());
	}

	@Test
	public void testUpdateOfficeLocation() {
		// Given
		Long id = 1L;
		OfficeLocationDto officeLocationDto = new OfficeLocationDto();
		officeLocationDto.setOfficeName("Updated Office");
		OfficeLocation officeLocationEntity = new OfficeLocation();
		when(officeLocationRepository.existsById(anyLong())).thenReturn(true);
		when(officeLocationRepository.findById(anyLong())).thenReturn(
			Optional.of(officeLocationEntity));
		when(officeLocationRepository.save(any(OfficeLocation.class))).thenReturn(officeLocationEntity);

		// When
		ResponseTemplate<OfficeLocationDto> result = officeLocationService.updateOfficeLocation(id,
			officeLocationDto);

		// Then
		verify(officeLocationRepository).existsById(anyLong());
		verify(officeLocationRepository).findById(anyLong());
		verify(officeLocationRepository).save(any());
		verify(officeLocationMapper).toOfficeLocationDto(any());

		assertEquals(officeLocationDto.getOfficeName(), result.getData().getOfficeName());
	}

	@Test
	public void testUpdateOfficeLocationNotFound() {
		// Given
		Long id = -1L;
		OfficeLocationDto officeLocationDto = new OfficeLocationDto();
		when(officeLocationRepository.existsById(anyLong())).thenReturn(false);

		// When and Then
		assertThrows(ResourceNotFoundException.class,
			() -> officeLocationService.updateOfficeLocation(id, officeLocationDto));
	}

	@Test
	public void testDeleteOfficeLocation() {
		// Given
		Long officeLocationId = 1L;
		OfficeLocation officeLocation = new OfficeLocation();
		when(officeLocationRepository.findById(eq(officeLocationId)))
			.thenReturn(Optional.of(officeLocation));

		// When
		ResponseTemplate<OfficeLocationDto> result =
			officeLocationService.deleteOfficeLocation(officeLocationId);

		// Then
		verify(officeLocationRepository).findById(eq(officeLocationId));
		verify(officeLocationRepository).delete(eq(officeLocation));
	}

	@Test
	public void testDeleteOfficeLocationNotFound() {
		// Given
		Long id = 1L;
		when(officeLocationRepository.findById(anyLong())).thenReturn(Optional.empty());

		// When and Then
		assertThrows(ResourceNotFoundException.class,
			() -> officeLocationService.deleteOfficeLocation(id));
	}
}