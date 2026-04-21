package org.example.service;

import org.example.repository.UsuarioRepository;
import org.springframework.stereotype.Service;

@Service
public class UsuarioService {

    private final UsuarioRepository usuarioRepository;

    public UsuarioService(UsuarioRepository usuarioRepository) {
        this.usuarioRepository = usuarioRepository;
    }

    public String validarLogin(String user, String passPlana) {
        return usuarioRepository.findByUsuario(user)
                .filter(u -> u.getPassword().equals(passPlana))
                .map(u -> u.getRol())
                .orElse(null);
    }
}