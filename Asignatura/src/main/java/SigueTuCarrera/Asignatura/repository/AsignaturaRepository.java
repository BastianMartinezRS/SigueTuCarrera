package SigueTuCarrera.Asignatura.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import SigueTuCarrera.Asignatura.model.Asignatura;

@Repository
public interface AsignaturaRepository extends JpaRepository<Asignatura,Long>{

}
