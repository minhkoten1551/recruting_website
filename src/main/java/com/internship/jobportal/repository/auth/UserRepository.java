package com.internship.jobportal.repository.auth;

import com.internship.jobportal.model.User;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;

public interface UserRepository extends JpaRepository<User, Long> {
    Optional<User> findByEmail(String email);
    Optional<User> findByEmailOrUsername(String email, String username);
<<<<<<< HEAD
    User findByUsername(String username);

//    List<User> findAll(String aUsername);q
    List<User> findAllByUsername(String username);
    Optional<User> findById(Long id);

    void delete(User user);
=======
    Optional<User> findByUsername(String username);

//    List<User> findAll(String aUsername);
    List<User> findAllByUsername(String username);

>>>>>>> 5bddaf407533268bed19818ebdcf097cb61fff02
}
