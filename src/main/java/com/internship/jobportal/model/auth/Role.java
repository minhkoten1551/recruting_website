package com.internship.jobportal.model.auth;

import com.internship.jobportal.model.User;
import jakarta.persistence.*;
import lombok.*;

import java.util.HashSet;
import java.util.List;
import java.util.Objects;
import java.util.Set;


@Entity
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Table(name = "_roles")
@Builder
public class Role {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false, unique = true)
    private String name;

    @ManyToMany(fetch = FetchType.EAGER,
            cascade = CascadeType.ALL)
    @JoinTable(
            name = "roles_permissions",
            joinColumns = @JoinColumn(name = "role_id", referencedColumnName = "id"),
            inverseJoinColumns = @JoinColumn(name = "permission_id", referencedColumnName = "id")
    )
    private List<Permission> permissions;

    @ManyToMany(mappedBy = "roles")
    private Set<User> owners = new HashSet<>();
    public static Role of(String roleName){
        var role = new Role();
        role.setName(roleName);
        return role;
    }

    @Override
    public boolean equals(Object target){
        if(!(target instanceof Role)){
            return false;
        }
        return Objects.equals(this.name, ((Role) target).getName());
    }
}
