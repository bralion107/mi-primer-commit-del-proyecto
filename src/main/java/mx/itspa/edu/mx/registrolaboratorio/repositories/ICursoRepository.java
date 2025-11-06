package mx.itspa.edu.mx.registrolaboratorio.repositories;

import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;
import org.springframework.data.repository.CrudRepository;
import mx.itspa.edu.mx.registrolaboratorio.models.Curso;

@Repository
public interface ICursoRepository extends CrudRepository<Curso, Long> {

    @Query("SELECT NEW mx.itspa.edu.mx.registrolaboratorio.models.Curso(c.id, c.nombre, c.creditos, c.unidades, c.licenciatura) FROM Curso c INNER JOIN c.licenciatura")
    List<Curso> encuentraTodos();

    @Query("SELECT NEW mx.itspa.edu.mx.registrolaboratorio.models.Curso(c.id, c.nombre, c.creditos, c.unidades, c.licenciatura) FROM Curso c INNER JOIN c.licenciatura WHERE c.id = :id")
    Optional<Curso> encuentraPorId(@Param("id") Integer id);

    @Query("SELECT DISTINCT c FROM Curso c LEFT JOIN FETCH c.estudiantes INNER JOIN FETCH c.licenciatura")
    List<Curso> encuentraCursosConEstudiantes();

    @Query("SELECT c FROM Curso c LEFT JOIN FETCH c.estudiantes LEFT JOIN FETCH c.licenciatura WHERE c.id = :id")
    Optional<Curso> encuentraCursoConEstudiantesPorId(@Param("id") Long id);

    @Query("SELECT DISTINCT c FROM Curso c LEFT JOIN FETCH c.estudiantes LEFT JOIN FETCH c.licenciatura")
    List<Curso> encuentraTodosConRelaciones();

}
