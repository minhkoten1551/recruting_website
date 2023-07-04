package com.internship.jobportalfilterapi.repository;

import com.internship.jobportalfilterapi.entity.Location;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface LocationRepo extends JpaRepository<Location, Integer> {
//    @Query("SELECT * FROM locations l WHERE l.name ILIKE '%:query%'")
//    List<Location> searchLocation(@Param("query") String query);

    List<Location> findAll(Specification<Location> specification);
}
