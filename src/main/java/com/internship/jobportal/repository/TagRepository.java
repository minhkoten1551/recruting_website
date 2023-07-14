package com.internship.jobportal.repository;

import com.internship.jobportal.model.Tag;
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

    @Query("SELECT t FROM Tag t WHERE lower(t.name) LIKE %:name%")
    List<Tag> findByName(@Param("name") String name);
}
