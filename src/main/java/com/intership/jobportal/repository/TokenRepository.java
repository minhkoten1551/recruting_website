package com.intership.jobportal.repository;

import com.learning.springsecurity.greeting.model.Token;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import java.util.List;
import java.util.Optional;

public interface TokenRepository extends JpaRepository<Token, Long> {
    @Query("""
            select t from Token t inner join User u on t.user.id = u.id
            where u.id = :userId and (t.expired = false or t.revoked = false)
                """)
    List<Integer> findAllValidUserByTokens(Long userId);

    Optional<Token> findByToken(String token);
}
