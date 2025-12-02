package com.practicas.Controller;

import com.practicas.Model.Postulacion;
import com.practicas.Model.Estudiante;
import com.practicas.Model.Vacante;
import com.practicas.service.PostulacionService;
import com.practicas.service.EstudianteService;
import com.practicas.service.VacanteService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

        import java.time.LocalDate;
import java.util.List;

@RestController
@RequestMapping("/api/postulaciones")
public class PostulacionController {
    @Autowired
    private PostulacionService postulacionService;

    @Autowired
    private EstudianteService estudianteService;

    @Autowired
    private VacanteService vacanteService;

    @GetMapping
    public List<Postulacion> all() { return postulacionService.findAll(); }

    @PostMapping
    public Postulacion create(@RequestBody Postulacion p) {
        // Asociar estudiante y vacante por id si vienen
        if (p.getEstudiante() != null && p.getEstudiante().getId() != null) {
            Estudiante est = estudianteService.findById(p.getEstudiante().getId()).orElse(null);
            p.setEstudiante(est);
        }
        if (p.getVacante() != null && p.getVacante().getId() != null) {
            Vacante v = vacanteService.findById(p.getVacante().getId()).orElse(null);
            p.setVacante(v);
        }
        p.setFecha(LocalDate.now());
        return postulacionService.save(p);
    }

    @DeleteMapping("/{id}")
    public void delete(@PathVariable Long id) { postulacionService.deleteById(id); }
}
