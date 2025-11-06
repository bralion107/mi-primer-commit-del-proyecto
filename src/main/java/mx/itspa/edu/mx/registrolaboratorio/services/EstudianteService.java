package mx.itspa.edu.mx.registrolaboratorio.services;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import jakarta.transaction.Transactional;
import mx.itspa.edu.mx.registrolaboratorio.models.Estudiante;
import mx.itspa.edu.mx.registrolaboratorio.repositories.IEstudianteRepository;
import mx.itspa.edu.mx.registrolaboratorio.services.EstudianteService;


@Service
public class EstudianteService implements IEstudianteService {

    @Autowired
    private IEstudianteRepository estudianteRepository;

    @Override
    public List<Estudiante> Todos() {
        return estudianteRepository.encuentraTodos();
    }

    @Override
    public Estudiante obtenerPorId(Long id) {
        return estudianteRepository.findById(id).orElse(null);
    }

    @Override
    public Estudiante nuevo(Estudiante estudiante) {
        return estudianteRepository.save(estudiante);
    }

    @Override
    public Estudiante actualizar(Estudiante estudiante) {
        return estudianteRepository.save(estudiante);
    }

    @Transactional
    public void eliminarPorId(Long id) {
        Estudiante estudiante = estudianteRepository.findById(id).orElse(null);
        if (estudiante != null) {
            estudiante.getCursos().forEach(curso -> curso.getEstudiantes().remove(estudiante));
            estudiante.getCursos().clear();

            estudianteRepository.delete(estudiante);
        }
    }
}
