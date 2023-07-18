package com.internship.jobportal.service;

import com.internship.jobportal.model.User;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public interface AccountService {

    List<User> getAccounts();
}
