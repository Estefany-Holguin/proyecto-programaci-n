package com.practicas.service;

import com.practicas.Model.Usuario;
import com.practicas.Repository.UsuarioRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class UsuarioService {
    @Autowired
    private UsuarioRepository repo;

    public boolean login(String username, String password) {
        Usuario u = repo.findByUsername(username);
        return u != null && u.getPassword().equals(password);
    }
}
