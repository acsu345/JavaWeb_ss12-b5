package org.example.session12.Bai5.controller;


import org.example.session12.Bai5.model.Doctor;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.util.*;

@Controller
@RequestMapping("/doctors")
public class DoctorController {

    private List<Doctor> doctors = new ArrayList<>();

    @GetMapping
    public String list(Model model) {
        model.addAttribute("doctors", doctors);
        return "list";
    }

    @GetMapping("/add")
    public String addForm(Model model) {
        model.addAttribute("doctor", new Doctor());
        return "form";
    }

    @PostMapping("/save")
    public String save(@ModelAttribute Doctor doctor) {
        doctors.add(doctor);
        return "redirect:/doctors";
    }

    @GetMapping("/edit/{id}")
    public String edit(@PathVariable String id, Model model) {
        for (Doctor d : doctors) {
            if (d.getId().equals(id)) {
                model.addAttribute("doctor", d);
                return "form";
            }
        }
        return "redirect:/doctors";
    }

    @GetMapping("/search")
    public String search(@RequestParam String phone, Model model) {
        List<Doctor> result = doctors.stream()
                .filter(d -> d.getPhone().equals(phone))
                .toList();

        model.addAttribute("doctors", result);
        return "list";
    }
}