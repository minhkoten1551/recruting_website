package com.intership.jobportal.Controller;

import com.intership.jobportal.FailureHandler.CustomAuthenticationFailureHandler;
import com.intership.jobportal.dto.UserDto;
import com.intership.jobportal.service.UserService;
import jakarta.validation.Valid;

import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.propertyeditors.StringTrimmerEditor;
import org.springframework.security.core.userdetails.User;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.validation.FieldError;
import org.springframework.web.bind.WebDataBinder;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import java.util.Optional;
import java.util.logging.Logger;

@Controller

public class AccountController {

    private static final Logger log = (Logger) LoggerFactory.getLogger(AccountController.class);
    private final UserService userService;
    private final CustomAuthenticationFailureHandler failureHandler;

    @Autowired
    public AccountController(UserService userService, CustomAuthenticationFailureHandler failureHandler){
        this.userService = userService;
        this.failureHandler = failureHandler;
    }


    @InitBinder
    public void initBinder(WebDataBinder dataBinder){
        StringTrimmerEditor stringTrimmerEditor = new StringTrimmerEditor(true);
        dataBinder.registerCustomEditor(String.class,stringTrimmerEditor );

    }

    @GetMapping("/register")
    public String register(@ModelAttribute UserDto userDto, Model model) {
        model.addAttribute("userDTO", userDto);
        return "register";
    }
    @PostMapping("/register")
    public String save (@Valid UserDto userDto, BindingResult bindingResult, RedirectAttributes redirectAttributes){
        // Check if the first name contains non-alphabetic characters
        if (!userDto.getFirstname().matches("[a-zA-Z]+")) {
            bindingResult.addError(new FieldError("userDto", "firstname", "First name is not allowed to contain non-alphabetic characters"));
        }

        //check if the users exists
        if(UserService.userExists(userDto.getEmail())){
            bindingResult.addError(new FieldError("userDto","email", "Email address already in use"));
        }

        //check if the password match
        if(UserDto.getPassword() != null && userDto.getReenterpassword() != null){
            if(!UserDto.getPassword().equals(userDto.getReenterpassword())){
                    bindingResult.addError(new FieldError("userDto","rpassword", "Passwords"));
                }
        }

        if(bindingResult.hasErrors()){
            return "register";
        }
        redirectAttributes.addFlashAttribute("message", "Success! your registration is now complete");
        userService.register(userDto);
        return "redirect:/login";

    }
    @PostMapping("/login")
    public String login(@RequestParam String email, @RequestParam String password, RedirectAttributes redirectAttributes) {
        Optional<User> user = userService.findUserByEmail(email);
        if (user.isEmpty()) {
            redirectAttributes.addFlashAttribute("error", "Non-registered account: The email does not exist");
            return "redirect:/login";
        }


        if (!passwordEncoder.matches(password, user.get().getPassword())) {
            redirectAttributes.addFlashAttribute("error", "Incorrect password");
            return "redirect:/login";
        }
        return "redirect:/dashboard";
    }
}
