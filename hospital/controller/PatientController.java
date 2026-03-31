package com.Hospital.hospital.controller;


import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import com.Hospital.hospital.model.Patient;
import com.Hospital.hospital.service.PatientService;

@Controller
public class PatientController {

    @Autowired
    private PatientService service;

    @GetMapping("/")
    public String home() {
        return "index";
    }

    @GetMapping("/add")
    public String addForm(Model model) {
        model.addAttribute("patient", new Patient());
        return "add";
    }

    @PostMapping("/save")
    public String save(@ModelAttribute Patient p) {
        service.save(p);
        return "redirect:/view";
    }

    @GetMapping("/view")
    public String view(Model model) {
        model.addAttribute("list", service.getAll());
        return "view";
    }

    @GetMapping("/edit/{id}")
    public String edit(@PathVariable int id, Model model) {
        model.addAttribute("patient", service.getById(id));
        return "update";
    }

    @PostMapping("/update")
    public String update(@ModelAttribute Patient p) {
        service.save(p);
        return "redirect:/view";
    }

    @GetMapping("/delete/{id}")
    public String delete(@PathVariable int id) {
        service.delete(id);
        return "redirect:/view";
    }
}
