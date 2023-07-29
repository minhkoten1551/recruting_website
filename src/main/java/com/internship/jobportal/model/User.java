package com.internship.jobportal.model;

import com.internship.jobportal.model.auth.Role;
import com.internship.jobportal.model.auth.Token;
import com.internship.jobportal.model.contanst.Gender;
import com.internship.jobportal.model.post.JobPost;
import jakarta.persistence.*;
import lombok.*;
import org.hibernate.annotations.CreationTimestamp;
import org.hibernate.annotations.UpdateTimestamp;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.userdetails.UserDetails;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.*;

@Entity
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
@Table(name = "account")
public class User implements UserDetails {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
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
    private Gender gender;

    @Column(name = "phone_number")
    private String phoneNumber;

    @Column(nullable = false, unique = true)
    private String email;

    @Column(name = "first_name")
    private String firstName;

    @Column(name = "last_name")
    private String lastName;

    private LocalDate dob;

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

    @Column(name = "avatar_image_path")
    private String avatarImagePath;

    @OneToMany(mappedBy = "postedBy")
    private List<JobPost> jobPosts;

    // Authentication of the account---------------------------------------------------------
    @OneToMany(mappedBy = "user")
    private List<Token> tokens = new ArrayList<>();


    // Authorization information of the account---------------------------------------------
    @ManyToMany(
        fetch = FetchType.EAGER,
        cascade = CascadeType.MERGE)
    @JoinTable(
        name = "user_role",
        joinColumns = @JoinColumn(name = "_user", referencedColumnName = "id"),
        inverseJoinColumns = @JoinColumn(name = "_role", referencedColumnName = "id")
    )
    private Set<Role> roles;

<<<<<<< HEAD
    @OneToMany(mappedBy = "user")
    List<UserMeeting> userMeetingStatus;
<<<<<<< HEAD
    private boolean present;
=======
>>>>>>> 5bddaf407533268bed19818ebdcf097cb61fff02

=======
>>>>>>> 192277a0e67e0c7855a5dad644225a485a151bef
    // UserDetails implementations--------------------------------------------------------------
    @Override
    public Collection<? extends GrantedAuthority> getAuthorities() {
        var authorities = new ArrayList<SimpleGrantedAuthority>();
        for(var role : roles){
            authorities.add(new SimpleGrantedAuthority("ROLE_" + role.getName()));
            role.getPermissions().forEach(
                permission -> {
                    authorities.add(new SimpleGrantedAuthority(permission.getCode()));
                }
            );
        }
        return authorities;
    }

    @Override
    public String getUsername() {
        return this.username;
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
