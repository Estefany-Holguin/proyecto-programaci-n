package com.practicas.Controller;

import com.practicas.Model.Vacante;
import com.practicas.Model.Empresa;
import com.practicas.service.VacanteService;
import com.practicas.service.EmpresaService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

        import java.util.List;

@RestController
@RequestMapping("/api/vacantes")
public class VacanteController {
    @Autowired
    private VacanteService vacanteService;

    @Autowired
    private EmpresaService empresaService;

    @GetMapping
    public List<Vacante> all() { return vacanteService.findAll(); }

    @GetMapping("/{id}")
    public Vacante get(@PathVariable Long id) {
        return vacanteService.findById(id).orElse(null);
    }

    // Crear vacante: se espera un JSON con empresa.id o empresa completo
    @PostMapping
    public Vacante create(@RequestBody Vacante v) {
        // si trae empresa con id -> asociar
        if (v.getEmpresa() != null && v.getEmpresa().getId() != null) {
            Empresa e = empresaService.findById(v.getEmpresa().getId()).orElse(null);
            v.setEmpresa(e);
        }
        return vacanteService.save(v);
    }

    @PutMapping("/{id}")
    public Vacante update(@PathVariable Long id, @RequestBody Vacante v) {
        return vacanteService.findById(id).map(existing -> {
            existing.setTitulo(v.getTitulo());
            existing.setDescripcion(v.getDescripcion());
            existing.setRequisitos(v.getRequisitos());
            if (v.getEmpresa() != null && v.getEmpresa().getId() != null) {
                Empresa e = empresaService.findById(v.getEmpresa().getId()).orElse(null);
                existing.setEmpresa(e);
            }
            return vacanteService.save(existing);
        }).orElseGet(() -> {
            v.setId(id);
            return vacanteService.save(v);
        });
    }

    @DeleteMapping("/{id}")
    public void delete(@PathVariable Long id) { vacanteService.deleteById(id); }
}
