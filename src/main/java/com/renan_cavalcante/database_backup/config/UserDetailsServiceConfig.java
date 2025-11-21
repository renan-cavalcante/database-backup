package com.renan_cavalcante.database_backup.config;

import com.renan_cavalcante.database_backup.domain.entity.Usuario;
import com.renan_cavalcante.database_backup.repository.UsuarioRepository;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.core.userdetails.User;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;

@Configuration
public class UserDetailsServiceConfig {

    private final UsuarioRepository usuarioRepository;

    public UserDetailsServiceConfig(UsuarioRepository usuarioRepository) {
        this.usuarioRepository = usuarioRepository;
    }

    @Bean
    public UserDetailsService userDetailsService() {
        return username -> {
            Usuario u = usuarioRepository.findByUsername(username)
                    .orElseThrow(() -> new UsernameNotFoundException("Usuário não encontrado: " + username));

            UserDetails userDetails = User.withUsername(u.getUsername())
                    .password(u.getPassword()) // hash BCrypt
                    .build();

            return userDetails;
        };
    }
}
