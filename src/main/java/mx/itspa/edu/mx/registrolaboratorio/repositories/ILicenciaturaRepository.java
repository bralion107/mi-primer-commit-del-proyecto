package mx.itspa.edu.mx.registrolaboratorio.repositories;

import org.springframework.stereotype.Repository;
import org.springframework.data.repository.CrudRepository;
import mx.itspa.edu.mx.registrolaboratorio.models.Licenciatura;

@Repository
public interface ILicenciaturaRepository extends CrudRepository<Licenciatura, Long> {
    // findAll(), findById(Long id), save(Licenciatura l), deleteById(Long id)
}
