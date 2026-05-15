package org.lesson.java.hello_spring_mvc.controllers;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestParam;


@Controller
@RequestMapping("/")
public class HomeController {
    
    @GetMapping("/")
    public String home(){
        return "index";
    }

    @GetMapping("/products")
    public String prod(Model model,@RequestParam String product){
        model.addAttribute("product",product);
        return "products";
    }

    @GetMapping("/detail/{id}")
    public String detail(Model model,@PathVariable String id){
        model.addAttribute(id);
        return "detail";
    }

}
