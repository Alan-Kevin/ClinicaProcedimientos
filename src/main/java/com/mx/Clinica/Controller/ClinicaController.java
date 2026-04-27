package com.mx.Clinica.Controller;

import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import com.mx.Clinica.Service.ClinicaService;
import com.mx.Clinica.dominio.Clinica;


@RestController
@RequestMapping("clinica")
public class ClinicaController {

    
    private ClinicaService service;
    
    public ClinicaController(ClinicaService service) {
		this.service = service;
	}

	@GetMapping("/listar")
    public List<Clinica> listar() {
        return service.listar();
    }

    @PostMapping("/guardar")
    public String guardar(@RequestBody Clinica clinica) {
        service.guardar(clinica);
        return "Paciente guardado exitosamente";
    }

    @GetMapping("/buscar/{id}")
    public Clinica buscar(@PathVariable Integer id) {
        return service.buscar(id);
    }

    @PutMapping("/editar")
    public String editar(@RequestBody Clinica clinica) {
        service.editar(clinica);
        return "Datos del paciente actualizados";
    }

    @DeleteMapping("/eliminar/{id}")
    public String eliminar(@PathVariable Integer id) {
        service.eliminar(id);
        return "Paciente eliminado de la base de datos";
    }
}