package com.internship.jobportal.repository.auth;

import com.internship.jobportal.model.User;
import com.internship.jobportal.model.auth.Token;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.List;
import java.util.Optional;

public interface TokenRepository extends JpaRepository<Token, Long> {
    @Query("""
            select t from Token t inner join User u on t.user.id = u.id
            where u.id = :userId and (t.expired = false or t.revoked = false)
                """)
    List<Token> findTokensByUser(@Param("userId") Long userId);

    Optional<Token> findByToken(@Param("token") String token);
}
