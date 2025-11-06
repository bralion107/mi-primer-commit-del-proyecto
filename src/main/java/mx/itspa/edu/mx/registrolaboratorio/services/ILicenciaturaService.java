package mx.itspa.edu.mx.registrolaboratorio.services;

import java.util.List;

import mx.itspa.edu.mx.registrolaboratorio.models.Licenciatura;

public interface ILicenciaturaService {
    List<Licenciatura> todos();
    Licenciatura obtenerPorId(Long id);
    Licenciatura nuevo(Licenciatura licenciatura);
    Licenciatura actualizar(Licenciatura licenciatura);
    void eliminar(Licenciatura Licenciatura);
}
