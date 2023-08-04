package com.internship.jobportal.service;

import com.internship.jobportal.dto.template.PaginatedResponseTemplate;
import com.internship.jobportal.dto.template.ResponseTemplate;
import com.internship.jobportal.dto.post.OfficeLocationDto;

import java.util.List;

public interface OfficeLocationService {

	PaginatedResponseTemplate<List<OfficeLocationDto>> getOfficeLocationsByKeyword(String keyword,
		int page, int size);

	ResponseTemplate<OfficeLocationDto> getOfficeLocationById(Long id);

	ResponseTemplate<OfficeLocationDto> createOfficeLocation(OfficeLocationDto officeLocationDto);

	ResponseTemplate<OfficeLocationDto> updateOfficeLocation(Long id,
		OfficeLocationDto officeLocationDto);

	ResponseTemplate<OfficeLocationDto> deleteOfficeLocation(Long id);

}
