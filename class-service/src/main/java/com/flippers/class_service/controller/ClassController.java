package com.flippers.class_service.controller;

// import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;

import org.springframework.web.bind.annotation.*;

import com.flippers.class_service.model.ClassModel;
import com.flippers.class_service.service.ClassService;

@Controller
@RequestMapping
public class ClassController {

    @Autowired
    private ClassService classService;

    // GESTIONES DE ADMIN

    // Vista CRUD clases - VER
    @GetMapping("/admin/clases")
    public String showAdminClassInterface(Model model) {
        model.addAttribute("clases", classService.getAllClasses());
        model.addAttribute("nuevaClase", new ClassModel());
        return "admin/clases";
    }

    // Vista CRUD clases - CREAR
    @PostMapping("/admin/clases/crear")
    public String createClass(@ModelAttribute("nuevaClase") ClassModel clase) {
        classService.saveClass(clase);
        return "redirect:/admin/clases";
    }

    // Vista CRUD clases - VER EDITAR
    @GetMapping("/admin/clases/editar/{id}")
    public String showAdminClassEditInterface(@PathVariable Integer id, Model model) {
        model.addAttribute("clase", classService.getClassById(id));
        return "admin/editar-clase";
    }

    // Vista CRUD clases - EJECUTAR EDITAR
    @PostMapping("/admin/clases/editar/{id}")
    public String editClass(@PathVariable Integer id, @ModelAttribute ClassModel clase) {
        clase.setIdClass(id);
        classService.saveClass(clase);
        return "redirect:/admin/clases";
    }

    // Vista CRUD clases - ELIMINAR
    @GetMapping("/admin/clases/eliminar/{id}")
    public String deleteClass(@PathVariable Integer id) {
        classService.deleteClass(id);
        return "redirect:/admin/clases";
    }
}
