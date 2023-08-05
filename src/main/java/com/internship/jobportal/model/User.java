package com.internship.jobportal.model;

import com.fasterxml.jackson.annotation.JsonProperty;
import com.internship.jobportal.model.auth.Role;
import com.internship.jobportal.model.auth.Token;
import com.internship.jobportal.model.contanst.Gender;
import com.internship.jobportal.model.meeting.Meeting;
import com.internship.jobportal.model.post.JobPost;
import jakarta.persistence.*;
import jakarta.persistence.CascadeType;
import jakarta.persistence.Table;
import lombok.*;
import org.hibernate.annotations.*;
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
public class  User implements UserDetails {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false, unique = true)
    private String username;

    @Column(nullable = false)
    @JsonProperty(access = JsonProperty.Access.WRITE_ONLY)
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
    private boolean emailNotiEnabled = true;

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

    @OneToMany(mappedBy = "postedBy", fetch = FetchType.EAGER, cascade = CascadeType.ALL)
    private List<JobPost> jobPosts;

    // Authentication of the account---------------------------------------------------------
    @OneToMany(mappedBy = "user", cascade = CascadeType.ALL)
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

    // Involved meetings
    @OneToMany(mappedBy = "candidate", fetch = FetchType.LAZY)
    private Set<Meeting> meetingAsCandidate = new HashSet<>();

    @OneToMany(mappedBy = "interviewer", fetch = FetchType.LAZY)
    private Set<Meeting> meetingAsInterviewer = new HashSet<>();

    @OneToMany(mappedBy = "recruiter", fetch = FetchType.LAZY)
    private Set<Meeting> meetingsAsRecruiter = new HashSet<>();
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

    /**
     * On cascade set null for all meeting the user attends
     */
    @PreRemove
    public void clearDependencies(){
        for (Meeting meeting : meetingsAsRecruiter) {
            meeting.setRecruiter(null);
        }
        for (Meeting meeting : meetingAsCandidate) {
            meeting.setCandidate(null);
        }
        for (Meeting meeting : meetingAsInterviewer) {
            meeting.setInterviewer(null);
        }
    }
    @Override
    public boolean equals(Object target) {
        if (!(target instanceof User)) {
            return false;
        }
        return Objects.equals(this.id, ((User) target).getId());
    }

    public static boolean hasRole(User user, final String roleName) {

        Role proxy = Role.of(roleName);
        for (var role : user.getRoles()) {
            if(role.equals(proxy)){
                return true;
            }
        }
        return false;
    }
}
