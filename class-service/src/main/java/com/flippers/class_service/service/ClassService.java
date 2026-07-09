package com.flippers.class_service.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.flippers.class_service.model.ClassModel;
import com.flippers.class_service.repository.ClassRepository;

@Service
public class ClassService {
    @Autowired
    private ClassRepository classRepository;

    public List<ClassModel> getAllClasses() {
        return classRepository.findAll();
    }

    public void saveClass(ClassModel clase) {
        classRepository.save(clase);
    }

    public ClassModel getClassById(Integer id) {
        return classRepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("Clase no encontrada"));

    }

    public void deleteClass(Integer id) {
        if (classRepository.existsById(id)) {
            classRepository.deleteById(id);
        } else {
            throw new IllegalArgumentException("Clase no encontrada para eliminar");
        }
    }

}
