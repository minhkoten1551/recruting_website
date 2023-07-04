package com.internship.jobportalfilterapi.controller;

import com.internship.jobportalfilterapi.entity.Location;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.web.bind.annotation.*;
import com.internship.jobportalfilterapi.repository.LocationRepo;
import com.internship.jobportalfilterapi.specification.LocationSpec;

import java.time.LocalDateTime;
import java.util.List;

@RestController
@RequestMapping("/search/*")
public class LocationController {
    @Autowired
    public LocationRepo locationRepo;

    @GetMapping("list")
    public List<Location> list(@RequestParam(value = "locationID", required = false)Integer locationID,
                               @RequestParam(value = "name", required = false)String name,
                               @RequestParam(value = "timeCreate", required = false)LocalDateTime timeCreate,
                               @RequestParam(value = "salary", required = false)Float salary,
                               @RequestParam(value = "minSalary", required = false)Float minSalary,
                               @RequestParam(value = "maxSalary", required = false)Float maxSalary){
        Specification<Location> specification = LocationSpec.getSpec(locationID, name, timeCreate, salary, minSalary, maxSalary);
        return locationRepo.findAll(specification);
    }
}
