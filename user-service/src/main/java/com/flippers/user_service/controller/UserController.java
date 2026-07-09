package com.flippers.user_service.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;

import jakarta.servlet.http.HttpSession;

import org.springframework.web.bind.annotation.*;
import org.springframework.web.client.ResourceAccessException;
import org.springframework.web.client.RestTemplate;

import com.flippers.user_service.model.ClassModel;
import com.flippers.user_service.model.UserModel;
import com.flippers.user_service.service.UserService;

// @RequestMapping
@Controller
public class UserController {

    @Autowired
    private RestTemplate restTemplate;

    @Autowired
    private UserService userService;

    @GetMapping("/")
    public String showHome(Model model) {

        // String url = "http://localhost:8082/api/class";
        // String url = "http://flippers-class-service:8082/api/class";
        String url = "http://flippers-ms-class-service:8082/api/class";

        ClassModel[] clases = new ClassModel[0]; // lista vacía por defecto

        try {
            clases = restTemplate.getForObject(url, ClassModel[].class);
        } catch (ResourceAccessException e) {
            System.out.println("Error al acceder al class-service: " + e.getMessage());
            model.addAttribute("classServiceError", "No se pudo obtener las clases en este momento.");
        }

        model.addAttribute("classModels", clases);

        return "home";
    }

    // Vista para registrar usuario
    @GetMapping("/register")
    public String showFormRegister() {
        System.out.println("Entrando a /register");
        return "client/register";
    }

    // Crear nuevo usuario
    @PostMapping("/register")
    public String createUser(@ModelAttribute UserModel userModel) {
        userService.saveUser(userModel);
        return "redirect:/";
    }

    // Vista para iniciar sesión
    @GetMapping("/login")
    public String showFormLogin() {
        return "client/login";
    }

    // Iniciar sesión
    @PostMapping("/login")
    public String loginUser(@RequestParam String nombreUsuario,
            @RequestParam String contraseñaUsuario,
            HttpSession session,
            Model model) {
        if (userService.authenticate(nombreUsuario, contraseñaUsuario)) {
            session.setAttribute("usuarioLogueado", userService.getUserByName(nombreUsuario));
            return "redirect:/";
        } else {
            model.addAttribute("error", "Credenciales incorrectas");
            return "client/login";
        }
    }

    // Cerrar sesión
    @GetMapping("/logout")
    public String logOutUser(HttpSession session) {
        session.invalidate();
        return "redirect:/";
    }

    // GESTIONES DE ADMIN

    // Vista CRUD usuarios - VER
    @GetMapping("/admin/usuario")
    public String showAdminUserInteface(Model model) {
        model.addAttribute("usuarioModels", userService.getAllUsers());
        return "admin/usuario";
    }

    // Vista CRUD usuarios - ELIMINAR
    @GetMapping("/admin/usuario/eliminar/{id}")
    public String deleteUser(@PathVariable Integer id) {
        userService.deleteUserById(id);
        return "redirect:/admin/usuario";
    }

    // Vista CRUD usuarios - VER EDITAR
    @GetMapping("/admin/usuario/editar/{id}")
    public String showAdminUserEditInterface(@PathVariable Integer id, Model model) {
        UserModel usuario = userService.getUserById(id);
        model.addAttribute("usuario", usuario);
        return "/admin/editar-usuario";
    }

    // Vista CRUD usuarios - EJECUTAR EDITAR
    @PostMapping("/admin/usuario/editar/{id}")
    public String editUser(@PathVariable Integer id, @ModelAttribute UserModel usuarioEditado) {

        UserModel usuarioOriginal = userService.getUserById(id);

        if (usuarioEditado.getContraseñaUsuario() == null || usuarioEditado.getContraseñaUsuario().isEmpty()) {
            usuarioEditado.setContraseñaUsuario(usuarioOriginal.getContraseñaUsuario());
        }

        usuarioEditado.setIdUsuario(id);
        userService.saveUser(usuarioEditado);
        return "redirect:/admin/usuario";
    }

}

