package com.practicas.Controller;

import com.practicas.Model.Estudiante;
import com.practicas.service.EstudianteService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

        import java.util.List;

@RestController
@RequestMapping("/api/estudiantes")
public class EstudianteController {
    @Autowired
    private EstudianteService service;

    @GetMapping
    public List<Estudiante> all() { return service.findAll(); }

    @GetMapping("/{id}")
    public Estudiante get(@PathVariable Long id) {
        return service.findById(id).orElse(null);
    }

    @PostMapping
    public Estudiante create(@RequestBody Estudiante e) { return service.save(e); }

    @PutMapping("/{id}")
    public Estudiante update(@PathVariable Long id, @RequestBody Estudiante e) {
        return service.findById(id).map(existing -> {
            existing.setNombre(e.getNombre());
            existing.setCorreo(e.getCorreo());
            existing.setPrograma(e.getPrograma());
            return service.save(existing);
        }).orElseGet(() -> {
            e.setId(id);
            return service.save(e);
        });
    }

    @DeleteMapping("/{id}")
    public void delete(@PathVariable Long id) { service.deleteById(id); }
}
