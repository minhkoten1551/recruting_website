package com.internship.jobportal.controller;

import com.internship.jobportal.dto.AccountDto;
import com.internship.jobportal.dto.profile.ProfileDto;
import com.internship.jobportal.dto.ResponseTemplate;
import com.internship.jobportal.dto.auth.AuthenticationResponse;
import com.internship.jobportal.dto.auth.RegisterRequest;
import com.internship.jobportal.service.AccountService;
import com.internship.jobportal.service.AuthenticationService;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.hibernate.validator.constraints.Range;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Slice;
import org.springframework.data.repository.query.Param;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/v1/accounts")
@Tag(
        name = "Account API",
        description = "Admin can use this endpoints to carry out any CRUD operations involving accounts in the system."
)
@RequiredArgsConstructor
public class AccountController {
    private final AuthenticationService authService;
    private final AccountService accountService;

    @PostMapping
    public ResponseEntity<ResponseTemplate<AuthenticationResponse>> createInternalAcc(
            @Valid @RequestBody RegisterRequest request
    ) {
        return ResponseEntity.status(HttpStatus.CREATED)
                .body(authService.register(request, true));
    }

    @GetMapping
    public ResponseEntity<List<AccountDto>> getAccounts(
            @RequestParam(defaultValue = "1") @Range(min=1, max=10) int page,
            @RequestParam(defaultValue = "10")@Range(min=1, max=50) int size
    ) {
        var pageFormat = PageRequest.of(page - 1, size);
        List<AccountDto> accounts = accountService.getAccounts(pageFormat);
        return ResponseEntity.ok(accounts);
    }

    @GetMapping("/{id}")
    public ResponseEntity<ResponseTemplate<AccountDto>> findAccount(@PathVariable("id") Long id) {
        AccountDto savedUser = accountService.getAccount(id);
        var result = ResponseTemplate.<AccountDto>builder()
                .data(savedUser)
                .messages("Retrieved Successfully")
                .code(HttpStatus.OK.value())
                .build();
        return ResponseEntity.ok(result);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<ResponseTemplate<String>> deleteAccount(@PathVariable("id") Long id) {
        accountService.deleteAccount(id);
        return ResponseEntity.ok(ResponseTemplate.<String>builder()
                .code(HttpStatus.OK.value())
                .messages("Account Deleted")
                .build());
    }

    @GetMapping("/interviewers")
    public ResponseEntity<List<ProfileDto>> getInterviewers(){
        List<ProfileDto> interviewers = accountService.getAccountsByType("INTERVIEWER");
        return ResponseEntity.ok(interviewers);
    }
    @GetMapping("/interviewers/{id}")
    public ResponseEntity<ProfileDto> getInterviewerDetail(
            @PathVariable("id") Long id
    ){
        var savedInterviewer = accountService.getProfile(id);
        return ResponseEntity.ok(savedInterviewer);
    }
}
