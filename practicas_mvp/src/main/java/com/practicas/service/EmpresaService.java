package com.practicas.service;

import com.practicas.Model.Empresa;
import com.practicas.Repository.EmpresaRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class EmpresaService {
    @Autowired
    private EmpresaRepository repo;

    public Empresa save(Empresa e) { return repo.save(e); }
    public List<Empresa> findAll() { return repo.findAll(); }
    public Optional<Empresa> findById(Long id) { return repo.findById(id); }
    public void deleteById(Long id) { repo.deleteById(id); }
}
