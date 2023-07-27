//package com.internship.jobportal.model.post;
//
//import com.internship.jobportal.dto.TagDto;
//import com.internship.jobportal.dto.UserDto;
//import com.internship.jobportal.dto.post.OfficeLocationDto;
//import jakarta.persistence.Id;
//import java.time.LocalDate;
//import java.time.LocalDateTime;
//import java.util.List;
//import lombok.AllArgsConstructor;
//import lombok.Getter;
//import lombok.NoArgsConstructor;
//import lombok.Setter;
//import org.springframework.context.annotation.Profile;
//import org.springframework.data.elasticsearch.annotations.Document;
//import org.springframework.data.elasticsearch.annotations.Field;
//import org.springframework.data.elasticsearch.annotations.FieldType;
//
//@Document(indexName = "job_post")
//@Getter
//@Setter
//@NoArgsConstructor
//@AllArgsConstructor
////@Profile("!deployment")
//public class JobPostEs {
//
//	@Id
//	@Field(type = FieldType.Long)
//	private String id;
//	@Field(type = FieldType.Text)
//	private String jobTitle;
//	@Field(type = FieldType.Text)
//	private String jobDescription;
//	private OfficeLocationDto officeLocation;
//	@Field(type = FieldType.Date, format = {}, pattern = "uuuu-MM-dd")
//	private LocalDate startDate;
//	@Field(type = FieldType.Date, format = {}, pattern = "uuuu-MM-dd")
//	private LocalDate endDate;
//	private int applicationLimit;
//	private int expectedSalary;
//	private String employmentType;
//	private String iconImage;
//	private UserDto postedBy;
//	@Field(type = FieldType.Date, format = {}, pattern = "uuuu-MM-dd HH:mm:ss")
//	private LocalDateTime createdDate;
//	@Field(type = FieldType.Date, format = {}, pattern = "uuuu-MM-dd HH:mm:ss")
//	private LocalDateTime updatedDate;
//	private List<TagDto> tags;
//}