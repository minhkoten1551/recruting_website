package com.internship.jobportal.model;

import com.internship.jobportal.model.post.JobPost;
import jakarta.persistence.*;
import lombok.*;

import java.io.Serializable;
import java.time.LocalDate;
import java.util.List;

@Entity
@Table(name = "account")
@NoArgsConstructor
@AllArgsConstructor
@Getter
@Setter
public class Account implements Serializable {

    @Id
    @SequenceGenerator(
        name = "account_id_seq",
        sequenceName = "account_id_seq",
        allocationSize = 1
    )
    @GeneratedValue(strategy = GenerationType.AUTO, generator = "account_id_seq")
    private Long id;

    @Column(name = "username", nullable = false, unique = true)
    private String username;

    @Column(name = "password", nullable = false)
    private String password;

    @Column(name = "gender", nullable = false)
    private String gender;

    @Column(name = "email", nullable = false, unique = true)
    private String email;

    @Column(name = "contact_number", nullable = false, unique = true)
    private String contactNumber;

    @Column(name = "email_notification_enabled", nullable = false)
    private boolean emailNotificationEnabled;

    @Column(name = "user_image_url", nullable = true)
    private String userImageUrl;

    @Column(name = "is_active", nullable = false)
    private Boolean isActive;

    @Column(name = "token", nullable = false)
    private String token;

    @Column(name = "created_date", nullable = false)
    private LocalDate createdDate;

    @Column(name = "updated_date", nullable = false)
    private LocalDate updatedDate;

    @OneToMany(mappedBy = "postedBy")
    private List<JobPost> jobPosts;


}
