package com.internship.jobportal.controller;

import com.internship.jobportal.dto.AccountDto;
import com.internship.jobportal.dto.PaginatedResponseTemplate;
import com.internship.jobportal.dto.profile.ProfileDto;
import com.internship.jobportal.dto.ResponseTemplate;
import com.internship.jobportal.dto.auth.AuthenticationResponse;
import com.internship.jobportal.dto.auth.RegisterRequest;
import com.internship.jobportal.model.User;
import com.internship.jobportal.service.AccountService;
import com.internship.jobportal.service.AuthenticationService;
import com.internship.jobportal.service.UserService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import jakarta.websocket.server.PathParam;
import lombok.RequiredArgsConstructor;
import org.hibernate.validator.constraints.Range;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Slice;
import org.springframework.data.domain.Sort;
import org.springframework.data.repository.query.Param;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import javax.naming.Name;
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
    private final UserService userService;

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
            @RequestParam(defaultValue = "1") @Range(min=1, max=1000) int page,
            @RequestParam(defaultValue = "10")@Range(min=1, max=50) int size
    ) {
        var pageFormat = PageRequest.of(page - 1, size);
        PaginatedResponseTemplate<List<AccountDto>> response = accountService.getAccounts(username, role, pageFormat);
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

    @DeleteMapping("/{id}")
    public ResponseEntity<ResponseTemplate<String>> deleteAccount(@PathVariable("id") Long id) {
        accountService.deleteAccount(id);
        return ResponseEntity.ok(ResponseTemplate.<String>builder()
                .code(HttpStatus.OK.value())
                .messages("Account Deleted")
                .build());
    }

    @GetMapping("/{accountType:interviewers|admins|candidates|recruiters}")
    public ResponseEntity<List<ProfileDto>> getAccountsByType(
            @PathVariable String accountType,
            @RequestParam(defaultValue = "1") @Range(min=1, max=10) int page,
            @RequestParam(defaultValue = "10")@Range(min=1, max=50) int size
    ){
        accountType = (String) accountType.subSequence(0, accountType.length()-1);
        PageRequest pageFormat = PageRequest.of(page-1, size, Sort.by("username"));
        List<ProfileDto> interviewers = accountService.getAccountsByType(accountType.toUpperCase(), pageFormat);
        return ResponseEntity.ok(interviewers);
    }
}
