package com.example.demo.controller;

import com.example.demo.entity.Users;
import com.example.demo.repository.UserRepository;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.web.bind.annotation.RequestParam;

import java.util.Optional;

// import org.springframework.web.bind.annotation.RestController;

@Controller
public class AuthController {

    private final UserRepository userRepository;
    private final BCryptPasswordEncoder passwordEncoder;

    // constructor
    public AuthController(UserRepository userRepository, BCryptPasswordEncoder passwordEncoder) {
        this.userRepository = userRepository;
        this.passwordEncoder = passwordEncoder;
    }

    // show auth page
    @GetMapping("/")
    public String showAuthenticationPage() {
        return "authPage";
    }

    // handle login form post
    @PostMapping("/login")
    public String loginUser(@RequestParam("usernamelogin") String usernamelogin, @RequestParam("passwordlogin") String passwordlogin, Model model){
        Optional<Users> userOptional = userRepository.findByUsername(usernamelogin);

        // check if the user exists
        if (userOptional.isEmpty()) {
            model.addAttribute("loginError", "The username does not exist!");
            return "authPage";
        }

        Users user = userOptional.get();

        // check if password is the same as hashed password stored in the database
        if (!passwordEncoder.matches(passwordlogin , user.getPasswordHash())) {
            model.addAttribute("loginError", "Wrong password, try again!");
            return "authPage";
        }

        // login succesfully
        model.addAttribute("loginSuccess", "You are loged in!");

        return "redirect:/home";
    }

    // handle registration form post
    @PostMapping("/register")
    public String registerUser(@RequestParam("username") String username, @RequestParam("password") String password, Model model){
        // check if username is available
        if(userRepository.existsByUsername(username)){
            model.addAttribute("error", "This username  is already taken!");
            return "authPage";
        }
        else{
            model.addAttribute("succes", "Username is available. Registration starting...");
        }

        // set the username
        Users user = new Users();
        user.setUsername(username);

        // hash the password
        String hashedPassword = passwordEncoder.encode(password);
        user.setPasswordHash(hashedPassword);

        userRepository.save(user);

        return "redirect:/home";
    }

//    @GetMapping("/")
//    public String welcomeMessage(@RequestParam(value = "user-name", defaultValue = "World") String name){
//        return String.format("Welcome to %s", name);
//    }

}
