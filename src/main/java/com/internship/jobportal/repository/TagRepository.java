package com.internship.jobportal.repository;

import com.internship.jobportal.model.Tag;
import java.util.Optional;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
<<<<<<< HEAD
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
=======

import java.util.List;

>>>>>>> 5bddaf407533268bed19818ebdcf097cb61fff02
public interface TagRepository extends JpaRepository<Tag, Long> {

    List<Tag> findAllByNameContainingIgnoreCase(String name);

    List<Tag> findAllByIdIn(List<Long> ids);

    Page<Tag> findAllByNameContainingIgnoreCase(String name, Pageable pageable);

    boolean existsTagByNameEqualsIgnoreCase(String name);
}
