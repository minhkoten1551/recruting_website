package com.internship.jobportal.model;

import com.internship.jobportal.model.post.JobPost;
import jakarta.persistence.*;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import lombok.*;

@Entity
@Table(name = "tag")
@Getter
@Setter
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class Tag implements Serializable {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "name", nullable = false, unique = true)
    private String name;

//    @OneToMany(mappedBy = "tag", cascade = CascadeType.ALL, orphanRemoval = true)
//    private List<JobPostTag> jobPostTags = new ArrayList<>();
//
//    @PreRemove
//    private void preRemove() {
//        for (JobPostTag jobPostTag : jobPostTags) {
//            jobPostTag.getJobPost().getTags().remove(this);
//        }
//    }
    @ManyToMany(mappedBy = "tags")
    List<JobPost> jobPosts = new ArrayList<>();

    @PreRemove
    public void removeUsers() {
        for (JobPost jobPost : jobPosts) {
            jobPost.getTags().remove(this);
        }
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (!(o instanceof Tag tag)) {
            return false;
        }
        return Objects.equals(id, tag.id) && Objects.equals(name, tag.name);
    }

    @Override
    public int hashCode() {
        return Objects.hash(id, name);
    }

    @Override
    public String toString() {
        return "Tag{" +
            "id=" + id +
            ", name='" + name + '\'' +
            '}';
    }
}
