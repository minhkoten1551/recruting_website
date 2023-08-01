package com.internship.jobportal.service;

import com.internship.jobportal.dto.PaginatedResponseTemplate;
import com.internship.jobportal.dto.ResponseTemplate;
import com.internship.jobportal.dto.post.OfficeLocationDto;
import com.internship.jobportal.model.post.OfficeLocation;
import java.util.List;
import org.springframework.stereotype.Service;

public interface OfficeLocationService {

	PaginatedResponseTemplate<List<OfficeLocationDto>> getOfficeLocationsByKeyword(String keyword,
		int page, int size);

	ResponseTemplate<OfficeLocationDto> getOfficeLocationById(Long id);

	ResponseTemplate<OfficeLocationDto> createOfficeLocation(OfficeLocationDto officeLocationDto);

	ResponseTemplate<OfficeLocationDto> updateOfficeLocation(Long id,
		OfficeLocationDto officeLocationDto);

	ResponseTemplate<OfficeLocationDto> deleteOfficeLocation(Long id);

}
