package com.logistica.logistica.security;


import com.logistica.logistica.entity.Usuario;
import com.logistica.logistica.repository.UsuarioRepository;
import com.logistica.logistica.security.JwtUtil;
import org.springframework.web.bind.annotation.*;

import java.util.Map;

@RestController
@RequestMapping("/auth")
@CrossOrigin(origins = "http://localhost:4200")
public class AuthController {

    private final JwtUtil jwtUtil;
    private final UsuarioRepository usuarioRepository;

    public AuthController(JwtUtil jwtUtil, UsuarioRepository usuarioRepository) {
        this.jwtUtil = jwtUtil;
        this.usuarioRepository = usuarioRepository;
    }

    @PostMapping("/login")
    public Map<String, String> login(@RequestBody Map<String, String> request) {

        String username = request.get("username").trim();
        String password = request.get("password").trim();

        System.out.println(usuarioRepository.findAll());

        Usuario usuario = usuarioRepository
                .findByUsernameIgnoreCase(username)
                .orElseThrow(() -> new RuntimeException("Usuario no encontrado"));
        System.out.println("Username recibido: [" + username + "]");


        if (!usuario.getPassword().equals(password)) {
            throw new RuntimeException("Credenciales inválidas");
        }


        String token = jwtUtil.generateToken(username);

        return Map.of("token", token);
    }
}

