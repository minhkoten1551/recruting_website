package com.internship.jobportal.repository;

import com.internship.jobportal.model.Tag;
import java.util.Optional;
import org.jetbrains.annotations.NotNull;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.List;

public interface TagRepository extends JpaRepository<Tag, Long> {

    List<Tag> findAllByNameContainingIgnoreCase(String name);

    List<Tag> findAllByIdIn(List<Long> ids);

    Page<Tag> findAllByNameContainingIgnoreCase(String name, Pageable pageable);

    @NotNull Page<Tag> findAll(@NotNull Pageable pageable);

    boolean existsTagByNameEqualsIgnoreCase(String name);
}
