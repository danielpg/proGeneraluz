package com.generaluz.service;

import java.util.List;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.generaluz.entity.Usuario;
import com.generaluz.repository.UsuarioRepository;

@Service
public class UsuarioService {

    private final UsuarioRepository usuarioRepository;

    public UsuarioService(UsuarioRepository usuarioRepository) {
        this.usuarioRepository = usuarioRepository;
    }

    @Transactional(readOnly = true)
    public List<Usuario> obtenerTodosUsuarios() {
        return this.usuarioRepository.findAll();
    }

    @Transactional
    public void eliminarUsuario(int id) {
        this.usuarioRepository.deleteById(id);
    }

    @Transactional
    public void agregarUsuario(String nombre, String email, String password) {
        Usuario usuario = new Usuario();
        usuario.setNombre(nombre);
        usuario.setEmail(email);
        usuario.setPassword(password);
        this.usuarioRepository.save(usuario);
    }

    @Transactional(readOnly = true)
    public Usuario obtenerUsuarioPorId(int id) {
        return this.usuarioRepository.findById(id).orElse(null);
    }

    @Transactional
    public void editarUsuario(int id, String nombre, String email, String password) {
        Usuario usuario = this.usuarioRepository.findById(id).orElse(null);
        if (usuario == null) {
            return;
        }

        usuario.setNombre(nombre);
        usuario.setEmail(email);
        if (password != null && !password.trim().isEmpty()) {
            usuario.setPassword(password);
        }
        this.usuarioRepository.save(usuario);
    }

    @Transactional(readOnly = true)
    public Usuario validarUsuario(String email, String password) {
        return this.usuarioRepository.findByEmail(email)
                .filter(usuario -> usuario.getPassword().equals(password))
                .orElse(null);
    }
}
