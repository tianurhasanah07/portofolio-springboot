package com.example.portofolio.controller;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import com.example.portofolio.model.ContactMessage;
import com.example.portofolio.service.PortofolioService;

import jakarta.validation.Valid;

@Controller
public class PageController {

    private final PortofolioService service;

    public PageController(PortofolioService service) {
        this.service = service;
    }

    @GetMapping("/")
    public String home(Model model) {
        model.addAttribute("profile", service.getProfile());
        model.addAttribute("skills", service.getAllSkills());
        model.addAttribute("projects", service.getAllProjects());
        if (!model.containsAttribute("contactMessage")) {
            model.addAttribute("contactMessage", new ContactMessage());
        }
        return "index";
    }

    @PostMapping("/contact")
    public String submitContactForm(@Valid @ModelAttribute("contactMessage") ContactMessage contactMessage,
                                    BindingResult bindingResult,
                                    Model model,
                                    RedirectAttributes redirectAttributes) {
        if (bindingResult.hasErrors()) {
            model.addAttribute("profile", service.getProfile());
            model.addAttribute("skills", service.getAllSkills());
            model.addAttribute("projects", service.getAllProjects());
            return "index";
        }

        service.saveMessage(contactMessage);
        redirectAttributes.addFlashAttribute("successMessage", "Pesan berhasil dikirim! Terima kasih telah menghubungi.");
        return "redirect:/#contact";
    }
}
