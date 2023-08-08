package com.internship.jobportal.controller;

import com.cloudinary.provisioning.Account;
import com.fasterxml.jackson.annotation.JsonView;
import com.internship.jobportal.dto.AccountDto;
import com.internship.jobportal.dto.MeetingTime;
import com.internship.jobportal.dto.profile.ProfileEmail;
import com.internship.jobportal.dto.template.PaginatedResponseTemplate;
import com.internship.jobportal.dto.post.ApplicationResponse;
import com.internship.jobportal.dto.profile.ProfileDto;
import com.internship.jobportal.dto.template.ResponseTemplate;
import com.internship.jobportal.dto.auth.AuthenticationResponse;
import com.internship.jobportal.dto.auth.RegisterRequest;
import com.internship.jobportal.service.AccountService;
import com.internship.jobportal.service.ApplicationService;
import com.internship.jobportal.service.AuthenticationService;
import com.internship.jobportal.service.UserService;
import com.internship.jobportal.view.View;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Pattern.Flag;
import jakarta.validation.constraints.Size;
import lombok.RequiredArgsConstructor;
import org.hibernate.validator.constraints.Range;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Sort;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import javax.naming.Name;
import java.time.LocalDateTime;
import java.util.List;
import java.util.Objects;

@RestController
@RequestMapping("/api/v1/accounts")
@Tag(
	name = "Account API",
	description = "Admin can use this endpoints to carry out any CRUD operations involving accounts in the system."
)
@RequiredArgsConstructor
@Validated
public class AccountController {

	private final AuthenticationService authService;
	private final AccountService accountService;
	private final ApplicationService applicationService;

	@PostMapping
	public ResponseEntity<ResponseTemplate<AuthenticationResponse>> createInternalAcc(
		@Valid @RequestBody RegisterRequest request
	) {
		return ResponseEntity.status(HttpStatus.CREATED)
			.body(authService.register(request, true));
	}

	@Operation(summary = "Get all accounts",
		parameters = {
			@Parameter(name = "username", description = "Username of the account"),
			@Parameter(name = "role", description = "Role of the account (ADMIN, RECRUITER, INTERVIEWER, CANDIDATE)"),
			@Parameter(name = "page", description = "Page number"),
			@Parameter(name = "size", description = "Number of items per page")
		})
	@GetMapping
	public ResponseEntity<PaginatedResponseTemplate<List<AccountDto>>> getAccounts(
		@RequestParam(name = "username", required = false) String username,
		@RequestParam(name = "role", required = false) String role,
		@RequestParam(defaultValue = "1") @Range(min = 1, max = 1000) int page,
		@RequestParam(defaultValue = "10") @Range(min = 1, max = 50) int size
	) {
		var pageFormat = PageRequest.of(page - 1, size);
		PaginatedResponseTemplate<List<AccountDto>> response = accountService.getAccounts(username,
			role, pageFormat);
		return ResponseEntity.ok(response);
	}

	@GetMapping("/{id:[\\d]+}")
	public ResponseEntity<ResponseTemplate<AccountDto>> findAccount(@PathVariable("id") Long id) {
		AccountDto savedUser = accountService.getAccount(id);
		var result = ResponseTemplate.<AccountDto>builder()
			.data(savedUser)
			.messages("Retrieved Successfully")
			.code(HttpStatus.OK.value())
			.build();
		return ResponseEntity.ok(result);
	}

	@DeleteMapping("/{id:[\\d]+}")
	public ResponseEntity<ResponseTemplate<String>> deleteAccount(@PathVariable("id") Long id) {
		accountService.deleteAccount(id);
		return ResponseEntity.ok(ResponseTemplate.<String>builder()
			.code(HttpStatus.OK.value())
			.messages("Account Deleted")
			.build());
	}

    @Operation(
        summary = "Retrieve account list by role",
        description = """
						- Use this endpoint for admin to find account information by role
						- AccountType is one of the following values [interviewers, admins, candidates, recruiters]
						"""
    )
    @ApiResponse(
        responseCode = "201",
        description = "Retrieved Successfully"
    )
    @GetMapping("/{accountType:interviewers|admins|candidates|recruiters}")
    public ResponseEntity<List<?>> getAccountsByType(
			@PathVariable String accountType,
			@RequestParam(defaultValue = "1") @Range(min=1, max=10) int page,
			@RequestParam(defaultValue = "10")@Range(min=1, max=50) int size
			){
        accountType = (String) accountType.subSequence(0, accountType.length()-1);
		PageRequest pageFormat = PageRequest.of(page - 1, size, Sort.by("id"));
        var users = accountService.getAccountsByType(accountType.toUpperCase(), pageFormat);
        return ResponseEntity.ok(users);
    }
	@Operation(
			summary = "Retrieve available interviewers given a meeting time"
	)
	@ApiResponse(
			responseCode = "200",
			description = "Retrieved Successfully"
	)
	@JsonView(View.Summary.class)
	@GetMapping("/interviewers/available")
	public ResponseEntity<List<AccountDto>> getAvailableInterviewers(
			@RequestBody MeetingTime meetingTime,
			@RequestParam(defaultValue = "1") @Range(min=1, max=10) int page,
			@RequestParam(defaultValue = "10")@Range(min=1, max=50) int size
	){
		PageRequest pageFormat = PageRequest.of(page - 1, size, Sort.by("id"));
		return ResponseEntity.ok(accountService.getAvailableInterviewer(meetingTime, pageFormat));
	}

	@Operation(
			summary = "Retrieve applications of a candidate by explicitly specifying the his/her account id",
			description = """
						- Use this endpoint for admin to find account information by role
						- AccountType is one of the following values [interviewers, admins, candidates, recruiters]
						"""
	)
	@ApiResponse(
			responseCode = "201",
			description = "Retrieved Successfully"
	)
	@GetMapping("/{candidateId:[\\d]+}/applications")
	public ResponseEntity<PaginatedResponseTemplate<List<ApplicationResponse>>> getApplications(
		@PathVariable(name = "candidateId") Long candidateId,
        // Resume title
        @RequestParam(required = false)
        @Size(max = 100, message = "Resume title length must be less than or equal to 100 characters")
        String title,
        // Application status
        @RequestParam(required = false)
        @Pattern(regexp = "NEW|REVIEWED|IN_PROGRESS|REJECTED|HIRED", flags = Flag.CASE_INSENSITIVE, message = "Invalid status value. Status must be one of 'NEW', 'REVIEWED', 'IN_PROGRESS', 'REJECTED', or 'HIRED'")
        String status,
		@RequestParam(defaultValue = "1") @Range(min = 1, max = 1000) int page,
		@RequestParam(defaultValue = "10") @Range(min = 1, max = 50) int size
	) {
		PaginatedResponseTemplate<List<ApplicationResponse>> response = applicationService.getApplicationsByCandidateId(
			candidateId, title, status,
			page, size);
		return ResponseEntity.ok(response);
	}
}
