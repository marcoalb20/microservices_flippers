package com.flippers.user_service.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.flippers.user_service.model.UserModel;
import com.flippers.user_service.repository.UserRepository;

@Service
public class UserService {
    @Autowired
    private UserRepository userRepository;

    public List<UserModel> getAllUsers() {
        return userRepository.findAll();
    }

    public void saveUser(UserModel userModel) {
        userRepository.save(userModel);
    }

    public UserModel getUserById(Integer id) {
        return userRepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("ID inválido"));
    }

    public void deleteUserById(Integer id) {
        if (userRepository.existsById(id)) {
            userRepository.deleteById(id);
        }
    }

    public boolean authenticate(String nombre, String contrasena) {
        UserModel user = userRepository.findByNombreUsuario(nombre);
        return user != null && user.getContraseñaUsuario().equals(contrasena);
    }

    public UserModel getUserByName(String nombre) {
        return userRepository.findByNombreUsuario(nombre);
    }

}
