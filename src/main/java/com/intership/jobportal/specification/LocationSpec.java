package com.internship.jobportalfilterapi.specification;

import com.internship.jobportalfilterapi.entity.Location;
import jakarta.persistence.criteria.Predicate;
import org.springframework.data.jpa.domain.Specification;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

public class LocationSpec {
    public static Specification<Location> getSpec(Integer locationID, String name, LocalDateTime timeCreate, Float salary, Float minSalary, Float maxSalary){
        return ((root, query, criteriaBuilder) -> {
            List<Predicate> predicate = new ArrayList<>();

            if(locationID != null){
                predicate.add(criteriaBuilder.equal(root.get("locationID"), locationID));
            }
            if(name != null && !(name.isEmpty())){
                predicate.add(criteriaBuilder.like(root.get("name"), "%"+name+"%"));
            }
            if(timeCreate != null){
                predicate.add(criteriaBuilder.equal(root.get("timeCreate"), timeCreate));
            }
            if(salary != null){
                predicate.add(criteriaBuilder.equal(root.get("salary"), salary));
            }

//            if (minSalary != null && maxSalary != null){
//                predicate.add(criteriaBuilder.between(root.get("salary"), minSalary, maxSalary));
//            }
//            else if (minSalary != null) {
//                predicate.add(criteriaBuilder.greaterThanOrEqualTo(root.get("salary"), minSalary));
//                predicate.add(criteriaBuilder.lessThanOrEqualTo(root.get("salary"), maxSalary));
//            } else if (maxSalary != null) {
//                predicate.add(criteriaBuilder.lessThanOrEqualTo(root.get("salary"), maxSalary));
//            }

            return criteriaBuilder.and(predicate.toArray(new Predicate[0]));
        });
    }
}
