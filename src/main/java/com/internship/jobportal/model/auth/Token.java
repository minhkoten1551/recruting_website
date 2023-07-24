package com.internship.jobportal.model.auth;

import com.internship.jobportal.model.contanst.TokenType;
import com.internship.jobportal.model.User;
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
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String token;
    @Enumerated(EnumType.STRING)
    private TokenType type= TokenType.BEARER;

    private boolean revoked = false;

    private boolean expired = false;
    @ManyToOne()
    @JoinColumn(name = "user_id")
    private User user;
}
