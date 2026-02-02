package com.mminterio.controller;

import com.mminterio.dto.ContactRequest;
import jakarta.validation.Valid;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;

@Controller
@RequestMapping("/")
public class MainController {

    /**
     * Home Page
     */
    @GetMapping
    public String home(Model model) {
        model.addAttribute("title", "Home");
        return "index";
    }

    /**
     * About Us Page
     */
    @GetMapping("/about")
    public String about(Model model) {
        model.addAttribute("title", "About Us");
        return "about";
    }

    /**
     * Services Page
     */
    @GetMapping("/services")
    public String services(Model model) {
        model.addAttribute("title", "Services");
        return "services";
    }

    /**
     * Blogs Page
     */
    @GetMapping("/blogs")
    public String blogs(Model model) {
        model.addAttribute("title", "Blogs");
        return "blogs";
    }

    /**
     * Contact Us Page - GET
     */
    @GetMapping("/contact")
    public String contact(Model model) {
        model.addAttribute("title", "Contact Us");
        model.addAttribute("contactRequest", new ContactRequest());
        return "contact";
    }

    /**
     * Contact Us Page - POST (Form Submission)
     */
    @PostMapping("/contact")
    public String submitContact(@Valid @ModelAttribute("contactRequest") ContactRequest contactRequest,
                                BindingResult bindingResult,
                                Model model) {
        if (bindingResult.hasErrors()) {
            model.addAttribute("title", "Contact Us");
            return "contact";
        }

        // Process the contact request (you can add email sending, database saving here)
        model.addAttribute("title", "Contact Us");
        model.addAttribute("successMessage", "Thank you for reaching out! We will get back to you soon.");
        model.addAttribute("contactRequest", new ContactRequest());
        return "contact";
    }
}
