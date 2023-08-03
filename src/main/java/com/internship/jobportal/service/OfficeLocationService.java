package com.internship.jobportal.service;

import com.internship.jobportal.dto.PaginatedResponseTemplate;
import com.internship.jobportal.dto.ResponseTemplate;
import com.internship.jobportal.dto.post.OfficeLocationDto;
import com.internship.jobportal.model.post.OfficeLocation;
import java.util.List;
import org.springframework.stereotype.Service;

public interface OfficeLocationService {

	/**
	 * This method is used to get all the office locations by keyword. If the keyword is null, it
	 * will return all the office locations
	 *
	 * @param keyword The keyword to search for. The keyword will be searched in the office name,
	 *                district,  city, and country
	 * @param page    The page number
	 * @param size    The page size
	 * @return A ResponseTemplate containing the office locations
	 */
	PaginatedResponseTemplate<List<OfficeLocationDto>> getOfficeLocationsByKeyword(String keyword,
		int page, int size);

	/**
	 * This method is used to get the details of an office location
	 *
	 * @param id The id of the office location
	 * @return A ResponseTemplate containing the office location details
	 */
	ResponseTemplate<OfficeLocationDto> getOfficeLocationById(Long id);

	/**
	 * This method is used to create an office location
	 *
	 * @param officeLocationDto The necessary details of the office location
	 * @return A ResponseTemplate containing the office location details
	 */
	ResponseTemplate<OfficeLocationDto> createOfficeLocation(OfficeLocationDto officeLocationDto);

	/**
	 * This method is used to update an office location
	 *
	 * @param id The id of the office location
	 * @param officeLocationDto The necessary details of the office location
	 * @return A ResponseTemplate containing the office location details
	 */
	ResponseTemplate<OfficeLocationDto> updateOfficeLocation(Long id,
		OfficeLocationDto officeLocationDto);

	/**
	 * This method is used to delete an office location
	 *
	 * @param id The id of the office location
	 * @return A ResponseTemplate containing the deletion message
	 */
	ResponseTemplate<OfficeLocationDto> deleteOfficeLocation(Long id);

}
