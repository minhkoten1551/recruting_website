package com.internship.jobportal.model.auth;

import com.internship.jobportal.model.contanst.Action;
import jakarta.persistence.*;
import lombok.*;

import java.util.HashSet;
import java.util.Set;


@Entity
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
@Table(name = "permission")
public class Permission {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    @Column(nullable = false)
    private String resource;
    @Column (nullable = false)
    @Enumerated(EnumType.STRING)
    private Action action;

    @ManyToMany(mappedBy = "permissions")
    private Set<Role> roles = new HashSet<>();

    public String getCode() {
        return String.format("%s::%s", resource, action.toString().toLowerCase());
    }
}
