package com.flippers.user_service.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.flippers.user_service.model.UserModel;

public interface UserRepository extends JpaRepository<UserModel, Integer> {
    UserModel findByNombreUsuario(String nombreUsuario);

}
