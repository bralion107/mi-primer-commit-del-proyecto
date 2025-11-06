package mx.itspa.edu.mx.registrolaboratorio.services;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import mx.itspa.edu.mx.registrolaboratorio.models.Licenciatura;
import mx.itspa.edu.mx.registrolaboratorio.repositories.ILicenciaturaRepository;

@Service
public class LicenciaturaService implements ILicenciaturaService{

    @Autowired
    private ILicenciaturaRepository licenciaturaRepository;

    public List<Licenciatura> todos() {
        return (List<Licenciatura>) licenciaturaRepository.findAll();
    }

    public Licenciatura obtenerPorId(Long id) {
        return licenciaturaRepository.findById(id).orElse(null);
    }

   

    @Override
    public Licenciatura nuevo(Licenciatura licenciatura) {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'nuevo'");
    }

    @Override
    public Licenciatura actualizar(Licenciatura licenciatura) {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'actualizar'");
    }

    @Override
    public void eliminar(Licenciatura Licenciatura) {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'eliminar'");
    }

}
