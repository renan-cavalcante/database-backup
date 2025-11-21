package com.renan_cavalcante.database_backup.controller;

import com.renan_cavalcante.database_backup.config.JwtUtil;
import com.renan_cavalcante.database_backup.domain.entity.Usuario;
import com.renan_cavalcante.database_backup.repository.UsuarioRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.web.bind.annotation.*;

import java.util.Optional;

@RestController
@RequestMapping("/auth")
public class AuthController {

    @Autowired
    private AuthenticationManager authManager;

    @Autowired
    private JwtUtil jwtUtil;

    @Autowired
    private UsuarioRepository usuarioRepository;

    @Autowired
    private PasswordEncoder passwordEncoder;

    @PostMapping("/login")
    public String login(@RequestParam String username, @RequestParam String password) {
        Authentication auth = authManager.authenticate(
                new UsernamePasswordAuthenticationToken(username, password)
        );

        Optional<Usuario> user = usuarioRepository.findByUsername(username);

        return jwtUtil.generateToken(user.get().getUsername());
    }

    @PostMapping("/register")
    public String register(@RequestParam String username, @RequestParam String password) {
        Usuario u = new Usuario();
        u.setUsername(username);
        u.setPassword(passwordEncoder.encode(password));
        usuarioRepository.save(u);
        return "Usuário registrado";
    }
}
