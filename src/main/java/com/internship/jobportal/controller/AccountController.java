package com.internship.jobportal.controller;

import com.internship.jobportal.dto.AccountDto;
import com.internship.jobportal.dto.profile.ProfileDto;
import com.internship.jobportal.dto.ResponseTemplate;
import com.internship.jobportal.dto.auth.AuthenticationResponse;
import com.internship.jobportal.dto.auth.RegisterRequest;
import com.internship.jobportal.service.AccountService;
import com.internship.jobportal.service.AuthenticationService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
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
import org.springframework.validation.annotation.Validated;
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
@Validated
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

    @Operation(
        summary = "Retrieve account list by role",
        description = "Use this endpoint for admin to find account information by role"
    )
    @ApiResponse(
        responseCode = "201",
        description = "Retrieved Successfully"
    )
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
