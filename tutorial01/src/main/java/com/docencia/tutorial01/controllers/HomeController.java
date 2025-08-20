package com.docencia.tutorial01.controllers;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.ui.Model;


@Controller 
public class HomeController {
    
    @GetMapping("/")
    public String index(Model model){
        model.addAttribute("title","Welcome to Spring Boot");
        model.addAttribute("subtitle","An Spring Boot Eafit App");
        return "home/index";
    }

    @GetMapping("/about")
    public String about(Model model) {
        model.addAttribute("title", "About Us - Online Store");
        model.addAttribute("subtitle", "About Us");
        model.addAttribute("description", "This is an about page ...");
        model.addAttribute("author", "Developed by: Isabella Idarraga");
        return "home/about";
    }

    @GetMapping("/contact")
    public String contact(Model model) {
        model.addAttribute("title", "Contact Us - Online Store");
        model.addAttribute("subtitle", "Contact Us");
        model.addAttribute("description", "This is a contact page ...");
        model.addAttribute("author", "Developed by: Isabella Idarraga");
        model.addAttribute("email", "paginaisabella@pagina.ejemplo.com");
        model.addAttribute("phone", "+57 123 4567890");
        model.addAttribute("address", "Carrera 123, Medellín, Colombia");
        return "home/contact";
    }

}
