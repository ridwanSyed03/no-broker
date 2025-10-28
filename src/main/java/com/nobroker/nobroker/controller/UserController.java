package com.nobroker.nobroker.controller;

import com.nobroker.nobroker.dto.CompleteSignupDto;
import com.nobroker.nobroker.dto.LoginRequestDto;
import com.nobroker.nobroker.entity.Property;
import com.nobroker.nobroker.entity.User;
import com.nobroker.nobroker.repository.UserRepository;
import com.nobroker.nobroker.config.TwilioConfig;
import com.nobroker.nobroker.service.PropertyService;
import com.nobroker.nobroker.service.UserService;
import jakarta.servlet.http.*;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.*;
import org.springframework.security.core.context.*;
import org.springframework.stereotype.*;
import org.springframework.ui.*;
import org.springframework.validation.*;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import java.util.List;
import java.util.Optional;

@Controller
public class UserController {

    private final TwilioConfig twilioConfig;
    private final UserService userService;
    private final PropertyService propertyService;

    public UserController(TwilioConfig twilioConfig, UserService userService, PropertyService propertyService) {
        this.twilioConfig = twilioConfig;
        this.userService = userService;
        this.propertyService = propertyService;
    }

    @GetMapping("/my-posts")
    public String myPosts(Model model){
        List<Property> properties = propertyService.getProperties();
        model.addAttribute("properties", properties);
        return "my-posts";
    }

    @GetMapping("/signup-login")
    public String showLoginForm(Model model, HttpSession session) {
        model.addAttribute("loginRequest", new LoginRequestDto());
        model.addAttribute("otpSectionVisible", false);
        return "signup-login";
    }
    @GetMapping("/signup")
    public String showsignUpForm(Model model, @ModelAttribute("phone") String phone) {
        CompleteSignupDto completeSignup = new CompleteSignupDto();
        completeSignup.setPhoneNo(phone);

        model.addAttribute("completeSignup",completeSignup);

        return "complete-signup";
    }

    @PostMapping("/login")
    public String login(@ModelAttribute LoginRequestDto loginRequest,Model model) {

            String fullPhone = "+91" + loginRequest.getPhoneNumber();
            String otp = twilioConfig.sendOtp(fullPhone);
            userService.insertOtp(fullPhone,otp);
            model.addAttribute("loginRequest", loginRequest);
            model.addAttribute("otpSectionVisible", true);
            return "signup-login";
        }

    @PostMapping("/verifyOtp")
    public String verifyOtp(@ModelAttribute LoginRequestDto loginRequest,
                            Model model,
                            RedirectAttributes redirectAttributes) {
        String screen = "";
        boolean authenticated = userService.authenticateUser(loginRequest);
        if(authenticated){
            Optional<User> user = userService.findByPhone("+91"+loginRequest.getPhoneNumber());
            if (user.isPresent()) {
                authenticateUser(user.get());
                return "redirect:/";
            }else {
                redirectAttributes.addFlashAttribute("phone", loginRequest.getPhoneNumber());
                return "redirect:/signup";
            }
        }
        return "redirect:/signup-login";
    }


    @PostMapping("/complete-signup")
    public String showCompleteSignup(Model model,
                                     @ModelAttribute() CompleteSignupDto completeSignupDto) {
        User user = new User();
        user.setEmail(completeSignupDto.getEmail());
        user.setPhone("+91"+completeSignupDto.getPhoneNo());
        user.setUsername(completeSignupDto.getUsername());
        userService.save(user);
        return "redirect:/";
    }


    private void authenticateUser(User user) {
        Authentication auth = new UsernamePasswordAuthenticationToken(
                new com.nobroker.nobroker.security.AppUserDetails(user),
                null,
                java.util.List.of(new org.springframework.security.core.authority.SimpleGrantedAuthority("ROLE_USER"))
        );
        SecurityContextHolder.getContext().setAuthentication(auth);
    }

}