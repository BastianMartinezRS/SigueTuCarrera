package SigueTuCarrera.Estudiante.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import SigueTuCarrera.Estudiante.model.Estudiante;

@Repository
public interface EstudianteRepository extends JpaRepository<Estudiante,Long>{

}
