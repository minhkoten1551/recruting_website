package com.internship.jobportal.repository;

import com.internship.jobportal.model.post.OfficeLocation;
import java.util.Optional;
import org.jetbrains.annotations.NotNull;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;

public interface OfficeLocationRepository extends JpaRepository<OfficeLocation, Long>,
	JpaSpecificationExecutor<OfficeLocation> {

	@NotNull Optional<OfficeLocation> findById(@NotNull Long id);

	@NotNull Page<OfficeLocation> findAll(@NotNull Specification<OfficeLocation> spec,
		@NotNull Pageable pageable);
}
