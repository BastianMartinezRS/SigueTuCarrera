package SigueTuCarrera.Asignatura.service;

import org.springframework.beans.factory.annotation.Autowired;

import SigueTuCarrera.Asignatura.model.Asignatura;
import SigueTuCarrera.Asignatura.repository.AsignaturaRepository;

public class AsignaturaService {

    @Autowired
    private AsignaturaRepository repository;

    public Asignatura guardarAsignatura(Asignatura asignatura){
        return repository.save(asignatura);
    }
    

}
