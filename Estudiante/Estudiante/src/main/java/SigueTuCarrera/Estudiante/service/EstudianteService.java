package SigueTuCarrera.Estudiante.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import SigueTuCarrera.Estudiante.model.Estudiante;
import SigueTuCarrera.Estudiante.repository.EstudianteRepository;
import jakarta.transaction.Transactional;

@Service
@Transactional
public class EstudianteService {

    @Autowired
    private EstudianteRepository repository;

    public Estudiante registrarEstudiante(Estudiante estudiante){
        return repository.save(estudiante);
    }

    public Estudiante buscarEstudiante(Long id){
        return repository.findById(id).orElse(null);
    }

}
