package com.intership.jobportal.model.auth;

import com.intership.jobportal.model.User;
import com.intership.jobportal.model.contansts.TokenType;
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
