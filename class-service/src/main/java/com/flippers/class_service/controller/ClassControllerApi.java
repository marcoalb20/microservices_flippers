package com.flippers.class_service.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import com.flippers.class_service.model.ClassModel;
import com.flippers.class_service.service.ClassService;

@RestController
@RequestMapping("/api/class")
public class ClassControllerApi {
    @Autowired
    private ClassService classService;

    @GetMapping
    public List<ClassModel> listarClases() {
        return classService.getAllClasses();
    }

}
