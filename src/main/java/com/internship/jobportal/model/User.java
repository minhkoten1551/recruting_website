package com.internship.jobportal.model;

import com.internship.jobportal.model.auth.Role;
import com.internship.jobportal.model.auth.Token;
import com.internship.jobportal.model.contanst.Gender;
import com.internship.jobportal.model.meeting.UserMeeting;
import com.internship.jobportal.model.post.JobPost;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.hibernate.annotations.CreationTimestamp;
import org.hibernate.annotations.UpdateTimestamp;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.userdetails.UserDetails;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import java.util.Set;
import java.util.stream.Collectors;

@Entity
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
@Table(name = "account")
public class User implements UserDetails {
    @Id
    @GeneratedValue(strategy = GenerationType.SEQUENCE)
    private Long id;
<<<<<<< HEAD
    private boolean active;
=======
>>>>>>> 5bddaf407533268bed19818ebdcf097cb61fff02

    @Column(nullable = false, unique = true)
    private String username;

    @Column(nullable = false)
    private String password;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private Gender gender;

    @Column(name = "phone_number")
    private String phoneNumber;

    @Column(nullable = false, unique = true)
    private String email;

    @Column(name = "first_name", nullable = false)
    private String firstName;

    @Column(name = "last_name", nullable = false)
    private String lastName;


    // Optional fields----------------------------------------------------------------
    @Column(name = "email_notfi_enabled")
    private boolean emailNotiEnabled = false;

    private String street;

    private String district;

    private String city;

    @CreationTimestamp
    private LocalDate createdDate;

    @UpdateTimestamp
    private LocalDate lastAccess;

    private boolean enabled = true;

    @Lob
    private byte[] avatar;

    @OneToMany(mappedBy = "postedBy")
    private List<JobPost> jobPosts;

    // Authentication of the account---------------------------------------------------------
    @OneToMany(mappedBy = "user")
    private List<Token> tokens = new ArrayList<>();


    // Authorization information of the account---------------------------------------------
    @ManyToMany(
            fetch = FetchType.EAGER,
            cascade = CascadeType.ALL)
    @JoinTable(
            name = "users_roles",
            joinColumns = @JoinColumn(name = "_user", referencedColumnName = "id"),
            inverseJoinColumns = @JoinColumn(name = "_role", referencedColumnName = "id")
    )
    private Set<Role> roles;

    @OneToMany(mappedBy = "user")
    List<UserMeeting> userMeetingStatus;
<<<<<<< HEAD
    private boolean present;
=======
>>>>>>> 5bddaf407533268bed19818ebdcf097cb61fff02

    // UserDetails implementations--------------------------------------------------------------
    @Override
    public Collection<? extends GrantedAuthority> getAuthorities() {
        return roles.stream()
                .map(role -> new SimpleGrantedAuthority(role.getName()))
                .collect(Collectors.toList());
    }

    @Override
    public String getUsername() {
        return this.email;
    }

    @Override
    public boolean isAccountNonExpired() {
        return true;
    }

    @Override
    public boolean isAccountNonLocked() {
        return true;
    }

    @Override
    public boolean isCredentialsNonExpired() {
        return true;
    }

    @Override
    public boolean isEnabled() {
        return true;
    }
    @Override
    public String toString(){
        return String.format("User [id = %s, username = %s]", id, username);
    }
<<<<<<< HEAD
    @Column(name = "role")
    private String role;

    public String getRole() {
        return role;
    }

    public void setRole(String role) {
        this.role = role;
    }

    public boolean isPresent() {
        return present;
    }

    public void setPresent(boolean present) {
        this.present = present;
    }
=======

>>>>>>> 5bddaf407533268bed19818ebdcf097cb61fff02
}
