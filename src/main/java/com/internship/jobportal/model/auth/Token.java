package com.internship.jobportal.model.auth;

import com.internship.jobportal.model.User;
import com.internship.jobportal.model.contanst.TokenType;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
@Entity
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class Token {
    @Id
    @GeneratedValue
    private Long id;
    private String token;
    @Enumerated(EnumType.STRING)
    private TokenType type;

    private boolean revoked;

    private boolean expired;
    @ManyToOne()
    @JoinColumn(name = "user_id")
    private User user;
}
