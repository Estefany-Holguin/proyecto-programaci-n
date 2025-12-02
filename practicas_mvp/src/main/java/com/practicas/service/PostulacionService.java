package com.practicas.service;

import com.practicas.Model.Postulacion;
import com.practicas.Repository.PostulacionRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class PostulacionService {
    @Autowired
    private PostulacionRepository repo;

    public Postulacion save(Postulacion p) { return repo.save(p); }
    public List<Postulacion> findAll() { return repo.findAll(); }
    public Optional<Postulacion> findById(Long id) { return repo.findById(id); }
    public void deleteById(Long id) { repo.deleteById(id); }
}
