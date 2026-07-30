package com.example;


import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class HomeController
{
    @GetMapping("/")
    public String home(Model model)
    {
        model.addAttribute("name","Abhirat_Bawane");
        model.addAttribute("role","Java & Devops Learner");

        return "index";
    }

}
