package mx.itspa.edu.mx.registrolaboratorio.restcontrollers;

import java.util.List;

//import javax.swing.text.View;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.RestController;

import com.fasterxml.jackson.annotation.JsonView;

import mx.itspa.edu.mx.registrolaboratorio.commons.Views;
import mx.itspa.edu.mx.registrolaboratorio.models.Curso;
import mx.itspa.edu.mx.registrolaboratorio.models.Licenciatura;
//import mx.itspa.edu.mx.registrolaboratorio.models.Licenciatura;
import mx.itspa.edu.mx.registrolaboratorio.services.ICursoService;
import mx.itspa.edu.mx.registrolaboratorio.services.ILicenciaturaService;

import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
//import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMethod;


@CrossOrigin(methods = (RequestMethod.PUT))
@RestController
public class CursoRestController {
    @Autowired
    private ICursoService cursoService;

    @Autowired
    private ILicenciaturaService licenciaturaService;
    
    @GetMapping("/api/cursos/all")
    @JsonView(Views.Public.class)
    public List<Curso> obtenerTodos() {
        return cursoService.Todos();
    }

    @GetMapping("/api/cursos/{id}")
       @JsonView(Views.Public.class)
       public Curso obtenerPorId(@PathVariable Long id) {
       return cursoService.obtenerPorId(id);
       
    }

    @PostMapping("/api/cursos/save")
    @JsonView(Views.Public.class)
    public Curso guardaCurso(@RequestBody Curso curso){
        licenciaturaService.obtenerPorId(curso.getLicenciatura().getId());
        return cursoService.nuevo(curso);
    }

    
    @PutMapping("/api/cursos/update")
    @JsonView(Views.Public.class)
    public Curso actualizarCurso(@RequestBody Curso curso){
       Licenciatura licenciatura = licenciaturaService.obtenerPorId(curso.getLicenciatura().getId());
        curso.setLicenciatura(licenciatura);
        return cursoService.actualizar(curso);
    }
    

}

    
