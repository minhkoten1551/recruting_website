package com.intership.jobportal.repository;

import com.intership.jobportal.dto.TagDto;
import com.intership.jobportal.model.Tag;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface TagRepository extends JpaRepository<Tag, Long> {

    @Query("SELECT t FROM Tag t WHERE lower(t.name) LIKE %:name%")
    List<Tag> findByName(@Param("name") String name);
}
