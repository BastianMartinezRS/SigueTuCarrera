package SigueTuCarrera.Estudiante.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import SigueTuCarrera.Estudiante.model.Estudiante;
import SigueTuCarrera.Estudiante.service.EstudianteService;

@RestController
@RequestMapping("/api/v1/estudiantes")
public class EstudianteController {

    @Autowired
    private EstudianteService service;

    @PostMapping
    public ResponseEntity<Estudiante> registrarEstudiante(@RequestBody Estudiante estudiante){
        Estudiante es = service.registrarEstudiante(estudiante);

        return(es!= null)
            ?ResponseEntity.status(HttpStatus.CREATED).body(es)
            :ResponseEntity.status(HttpStatus.BAD_REQUEST).body(null);
    }

    @GetMapping("/{id}")
    public ResponseEntity<Estudiante> buscarPorId(@PathVariable long id){
        Estudiante es = service.buscarEstudiante(id);

        return(es!= null)
            ?ResponseEntity.status(HttpStatus.OK).body(es)
            :ResponseEntity.status(HttpStatus.NO_CONTENT).body(null);
    }
}
