package com.example.controller;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.util.*;

@Controller
public class viewcontroller {

    private List<Map<String, Object>> people = new ArrayList<>();


    private void addPerson(String name, int age) {
        Map<String, Object> person = new HashMap<>();
        person.put("name", name);
        person.put("age", age);
        people.add(person);
    }

    @GetMapping("/people")
    public String showPeople(Model model, @RequestParam(required = false) String error) {
        model.addAttribute("people", people);
        model.addAttribute("error", error); 
        return "view";
    }

}
