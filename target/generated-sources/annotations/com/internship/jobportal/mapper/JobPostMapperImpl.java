package com.internship.jobportal.mapper;

import com.internship.jobportal.dto.TagDto;
import com.internship.jobportal.dto.UserDto;
import com.internship.jobportal.dto.post.JobPostRequestDto;
import com.internship.jobportal.dto.post.JobPostResponseDto;
import com.internship.jobportal.dto.post.OfficeLocationDto;
import com.internship.jobportal.model.Tag;
import com.internship.jobportal.model.User;
import com.internship.jobportal.model.post.JobPost;
import com.internship.jobportal.model.post.OfficeLocation;
import java.util.ArrayList;
import java.util.List;
import javax.annotation.processing.Generated;
import org.springframework.stereotype.Component;

@Generated(
    value = "org.mapstruct.ap.MappingProcessor",
    date = "2023-07-14T20:09:31+0700",
    comments = "version: 1.4.1.Final, compiler: javac, environment: Java 20.0.1 (Oracle Corporation)"
)
@Component
public class JobPostMapperImpl implements JobPostMapper {

    @Override
    public JobPost toJobPostEntity(JobPostRequestDto requestDto) {
        if ( requestDto == null ) {
            return null;
        }

        JobPost jobPost = new JobPost();

        jobPost.setJobTitle( requestDto.getJobTitle() );
        jobPost.setJobDescription( requestDto.getJobDescription() );
        jobPost.setOfficeLocation( toOfficeLocationEntity( requestDto.getOfficeLocation() ) );
        jobPost.setStartDate( requestDto.getStartDate() );
        jobPost.setEndDate( requestDto.getEndDate() );
        jobPost.setExpectedSalary( requestDto.getExpectedSalary() );
        jobPost.setApplicationLimit( requestDto.getApplicationLimit() );
        jobPost.setEmploymentType( requestDto.getEmploymentType() );

        return jobPost;
    }

    @Override
    public JobPostRequestDto jobPostToRequestDto(JobPost jobPost) {
        if ( jobPost == null ) {
            return null;
        }

        JobPostRequestDto jobPostRequestDto = new JobPostRequestDto();

        jobPostRequestDto.setJobTitle( jobPost.getJobTitle() );
        jobPostRequestDto.setJobDescription( jobPost.getJobDescription() );
        jobPostRequestDto.setOfficeLocation( toDto( jobPost.getOfficeLocation() ) );
        jobPostRequestDto.setStartDate( jobPost.getStartDate() );
        jobPostRequestDto.setEndDate( jobPost.getEndDate() );
        jobPostRequestDto.setApplicationLimit( jobPost.getApplicationLimit() );
        jobPostRequestDto.setExpectedSalary( jobPost.getExpectedSalary() );
        jobPostRequestDto.setEmploymentType( jobPost.getEmploymentType() );

        return jobPostRequestDto;
    }

    @Override
    public JobPostResponseDto jobPostToResponseDto(JobPost jobPost) {
        if ( jobPost == null ) {
            return null;
        }

        JobPostResponseDto jobPostResponseDto = new JobPostResponseDto();

        jobPostResponseDto.setId( jobPost.getId() );
        jobPostResponseDto.setJobTitle( jobPost.getJobTitle() );
        jobPostResponseDto.setJobDescription( jobPost.getJobDescription() );
        jobPostResponseDto.setOfficeLocation( toDto( jobPost.getOfficeLocation() ) );
        jobPostResponseDto.setStartDate( jobPost.getStartDate() );
        jobPostResponseDto.setEndDate( jobPost.getEndDate() );
        jobPostResponseDto.setApplicationLimit( jobPost.getApplicationLimit() );
        jobPostResponseDto.setExpectedSalary( jobPost.getExpectedSalary() );
        jobPostResponseDto.setEmploymentType( jobPost.getEmploymentType() );
        jobPostResponseDto.setPostedBy( toDto( jobPost.getPostedBy() ) );
        jobPostResponseDto.setCreatedAt( jobPost.getCreatedAt() );
        jobPostResponseDto.setUpdatedAt( jobPost.getUpdatedAt() );
        jobPostResponseDto.setTags( tagListToTagDtoList( jobPost.getTags() ) );

        return jobPostResponseDto;
    }

    @Override
    public List<JobPostResponseDto> jobPostToResponseDtoList(List<JobPost> jobPostList) {
        if ( jobPostList == null ) {
            return null;
        }

        List<JobPostResponseDto> list = new ArrayList<JobPostResponseDto>( jobPostList.size() );
        for ( JobPost jobPost : jobPostList ) {
            list.add( jobPostToResponseDto( jobPost ) );
        }

        return list;
    }

    @Override
    public OfficeLocationDto toDto(OfficeLocation officeLocation) {
        if ( officeLocation == null ) {
            return null;
        }

        OfficeLocationDto officeLocationDto = new OfficeLocationDto();

        officeLocationDto.setId( officeLocation.getId() );
        officeLocationDto.setOfficeName( officeLocation.getOfficeName() );
        officeLocationDto.setStreet( officeLocation.getStreet() );
        officeLocationDto.setDistrict( officeLocation.getDistrict() );
        officeLocationDto.setCity( officeLocation.getCity() );
        officeLocationDto.setCountry( officeLocation.getCountry() );

        return officeLocationDto;
    }

    @Override
    public OfficeLocation toOfficeLocationEntity(OfficeLocationDto officeLocationDto) {
        if ( officeLocationDto == null ) {
            return null;
        }

        OfficeLocation officeLocation = new OfficeLocation();

        officeLocation.setId( officeLocationDto.getId() );
        officeLocation.setOfficeName( officeLocationDto.getOfficeName() );
        officeLocation.setStreet( officeLocationDto.getStreet() );
        officeLocation.setDistrict( officeLocationDto.getDistrict() );
        officeLocation.setCity( officeLocationDto.getCity() );
        officeLocation.setCountry( officeLocationDto.getCountry() );

        return officeLocation;
    }

    @Override
    public UserDto toDto(User user) {
        if ( user == null ) {
            return null;
        }

        UserDto userDto = new UserDto();

        userDto.setId( user.getId() );
        userDto.setUsername( user.getUsername() );

        return userDto;
    }

    @Override
    public TagDto toDto(Tag tag) {
        if ( tag == null ) {
            return null;
        }

        TagDto tagDto = new TagDto();

        tagDto.setId( tag.getId() );
        tagDto.setName( tag.getName() );

        return tagDto;
    }

    protected List<TagDto> tagListToTagDtoList(List<Tag> list) {
        if ( list == null ) {
            return null;
        }

        List<TagDto> list1 = new ArrayList<TagDto>( list.size() );
        for ( Tag tag : list ) {
            list1.add( toDto( tag ) );
        }

        return list1;
    }
}
