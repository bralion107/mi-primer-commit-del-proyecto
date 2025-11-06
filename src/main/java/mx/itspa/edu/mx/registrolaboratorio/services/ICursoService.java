package mx.itspa.edu.mx.registrolaboratorio.services;

import java.util.List;

import mx.itspa.edu.mx.registrolaboratorio.models.Curso;

public interface ICursoService {
    List<Curso> Todos();
    Curso obtenerPorId(Long id);
    Curso nuevo(Curso curso);
    Curso actualizar(Curso curso);
    void eliminar(Curso curso);
}
