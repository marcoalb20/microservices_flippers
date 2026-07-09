package com.flippers.class_service.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.flippers.class_service.model.ClassModel;

public interface ClassRepository extends JpaRepository<ClassModel, Integer> {

}
