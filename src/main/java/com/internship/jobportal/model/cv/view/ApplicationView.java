package com.internship.jobportal.model.cv.view;

import com.internship.jobportal.model.User;
import org.springframework.beans.factory.annotation.Value;

public interface ApplicationView {
    @Value("#{target.getCandidate().getId()}")
    Long getOwnerId();

    @Value("#{target.getCanddiate()}")
    User getOwner();
}
