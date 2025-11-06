package mx.itspa.edu.mx.registrolaboratorio.services;

import java.util.List;

import mx.itspa.edu.mx.registrolaboratorio.models.Estudiante;

public interface IEstudianteService {
    List<Estudiante> Todos();
    Estudiante obtenerPorId(Long id);
    Estudiante nuevo(Estudiante estudiante);
    Estudiante actualizar(Estudiante estudiante);
    void eliminarPorId(Long Id);
}
