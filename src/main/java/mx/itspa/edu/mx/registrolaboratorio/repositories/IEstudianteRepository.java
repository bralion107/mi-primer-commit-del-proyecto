package mx.itspa.edu.mx.registrolaboratorio.repositories;

import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.CrudRepository;
import org.springframework.stereotype.Repository;

import mx.itspa.edu.mx.registrolaboratorio.models.Estudiante;

@Repository
public interface IEstudianteRepository extends CrudRepository<Estudiante, Long> {

    @Query("SELECT e FROM Estudiante e")
    List<Estudiante> encuentraTodos();

    @Query("SELECT NEW mx.itspa.edu.mx.registrolaboratorio.models.Estudiante(e.id, e.nombre, e.email, e.semestre) " +
           "FROM Estudiante e WHERE e.id = :id")
    Optional<Estudiante> encuentraPorId(Long id);

}
