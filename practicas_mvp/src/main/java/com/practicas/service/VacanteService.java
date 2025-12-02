package com.practicas.service;

import com.practicas.Model.Vacante;
import com.practicas.Repository.VacanteRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class VacanteService {
    @Autowired
    private VacanteRepository repo;

    public Vacante save(Vacante v) { return repo.save(v); }
    public List<Vacante> findAll() { return repo.findAll(); }
    public Optional<Vacante> findById(Long id) { return repo.findById(id); }
    public void deleteById(Long id) { repo.deleteById(id); }
}
