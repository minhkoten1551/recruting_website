package com.internship.jobportal.dto.template;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class PaginatedResponseTemplate<T> {

	private int code;
	private String message;
	private Long totalElements;
	private int pageNumber;
	private int pageSize;
	private int totalPages;
	private T data;
}