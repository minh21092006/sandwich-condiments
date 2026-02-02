package com.codegym.sandwichcondiments.controller;

import org.springframework.stereotype.Controller;
import org.springframework.ui.ModelMap;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;

@Controller
public class SandwichCondiments {
    @GetMapping("/")
    public String home(){
        return "index";
    }

    @RequestMapping("/save")
    public String save(@RequestParam(value = "condiment", required = false) String[] condiment, ModelMap modelMap){
        if (condiment != null) {
            modelMap.addAttribute("condiments", condiment);
        } else {
            modelMap.addAttribute("msg", "Bạn chưa chọn gia vị nào!");
        }

        return "result";
    }
}
