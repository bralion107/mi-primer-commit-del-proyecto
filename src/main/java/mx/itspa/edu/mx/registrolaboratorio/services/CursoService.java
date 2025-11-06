package mx.itspa.edu.mx.registrolaboratorio.services;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import mx.itspa.edu.mx.registrolaboratorio.models.Curso;
import mx.itspa.edu.mx.registrolaboratorio.repositories.ICursoRepository;


@Service
public class CursoService implements ICursoService {

    @Autowired
    private ICursoRepository cursoRepository;

    @Override
    public List<Curso> Todos() {
        return cursoRepository.encuentraTodos();
    }

    public List<Curso> TodosConEstudiantes() {
        return cursoRepository.encuentraCursosConEstudiantes();
    }

    @Override
    public Curso obtenerPorId(Long id) {
        return cursoRepository.findById(id).get();
    }

    public Curso obtenerPorIdConEstudiantes(Long id) {
        return cursoRepository.encuentraCursoConEstudiantesPorId(id).orElse(null);
    }

    @Override
    public Curso nuevo(Curso curso) {
        return cursoRepository.save(curso);
    }

    @Override
    public Curso actualizar(Curso curso) {
        return cursoRepository.save(curso);
    }

    @Override
    public void eliminar(Curso curso) {
        cursoRepository.delete(curso);
    }
     public List<Curso> TodosConRelaciones() {
        return cursoRepository.encuentraTodosConRelaciones();
    }
}
