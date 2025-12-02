package com.practicas.service;

import com.practicas.Model.Estudiante;
import com.practicas.Repository.EstudianteRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class EstudianteService {
    @Autowired
    private EstudianteRepository repo;

    public Estudiante save(Estudiante e) { return repo.save(e); }
    public List<Estudiante> findAll() { return repo.findAll(); }
    public Optional<Estudiante> findById(Long id) { return repo.findById(id); }
    public void deleteById(Long id) { repo.deleteById(id); }
}
