package com.practicas.Controller;


import com.practicas.Model.Empresa;
import com.practicas.service.EmpresaService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

        import java.util.List;

@RestController
@RequestMapping("/api/empresas")
public class EmpresaController {
    @Autowired
    private EmpresaService service;

    @GetMapping
    public List<Empresa> all() { return service.findAll(); }

    @GetMapping("/{id}")
    public Empresa get(@PathVariable Long id) {
        return service.findById(id).orElse(null);
    }

    @PostMapping
    public Empresa create(@RequestBody Empresa e) { return service.save(e); }

    @PutMapping("/{id}")
    public Empresa update(@PathVariable Long id, @RequestBody Empresa e) {
        return service.findById(id).map(existing -> {
            existing.setNombre(e.getNombre());
            existing.setNit(e.getNit());
            existing.setSector(e.getSector());
            return service.save(existing);
        }).orElseGet(() -> {
            e.setId(id);
            return service.save(e);
        });
    }

    @DeleteMapping("/{id}")
    public void delete(@PathVariable Long id) { service.deleteById(id); }
}
