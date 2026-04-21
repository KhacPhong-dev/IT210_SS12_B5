package org.example.ex_05.controller;
import org.example.ex_05.model.Doctor;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.List;

@Controller
@RequestMapping("/doctors")
public class DoctorController {

    private List<Doctor> doctors = new ArrayList<>();

    @Value("${hospital.name}")
    private String hospitalName;

    @GetMapping
    public String list(Model model) {
        model.addAttribute("doctors", doctors);
        model.addAttribute("hospitalName", hospitalName);
        return "list";
    }

    @GetMapping("/add")
    public String addForm(Model model) {
        model.addAttribute("doctor", new Doctor());
        return "form";
    }

    @PostMapping("/add")
    public String add(@ModelAttribute Doctor doctor) {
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

    @PostMapping("/update")
    public String update(@ModelAttribute Doctor doctor) {
        for (int i = 0; i < doctors.size(); i++) {
            if (doctors.get(i).getId().equals(doctor.getId())) {
                doctors.set(i, doctor);
            }
        }
        return "redirect:/doctors";
    }

    @GetMapping("/search")
    public String search(@RequestParam String phone, Model model) {
        List<Doctor> result = new ArrayList<>();
        for (Doctor d : doctors) {
            if (d.getPhone().contains(phone)) {
                result.add(d);
            }
        }
        model.addAttribute("doctors", result);
        return "list";
    }
}
