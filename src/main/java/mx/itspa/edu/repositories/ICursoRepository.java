package mx.itspa.edu.repositories;

import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;
import org.springframework.data.repository.CrudRepository;
import mx.itspa.edu.mx.registrolaboratorio.models.Curso;

@Repository
public interface ICursoRepository extends CrudRepository<Curso, Long> {

  @Query("SELECT NEW mx.itspa.edu.mx.registrolaboratorio.models.Curso(c.id, c.nombre, c.creditos, c.unidades) FROM Curso c")
  public List<Curso> encuentraTodos();

  @Query("SELECT NEW mx.itspa.edu.mx.registrolaboratorio.models.Curso(c.id, c.nombre, c.creditos, c.unidades) FROM Curso c WHERE c.id = :id")
  public Optional<Curso> encuentraPorId(@Param("id") Integer id);

  @Query("SELECT DISTINCT c FROM Curso c LEFT JOIN FETCH c.estudiantes LEFT JOIN FETCH c.licenciatura")
  List<Curso> encuentraCursosConEstudiantes();

  @Query("SELECT c FROM Curso c LEFT JOIN FETCH c.estudiantes LEFT JOIN FETCH c.licenciatura WHERE c.id = :id")
  Optional<Curso> encuentraCursoConEstudiantesPorId(@Param("id") Long id);
}
