package mx.itspa.edu.mx.registrolaboratorio.models;

import jakarta.persistence.*;
import mx.itspa.edu.mx.registrolaboratorio.commons.Views;

import java.util.Set;

import com.fasterxml.jackson.annotation.JsonView;

// Esta clase representa la entidad "Licenciatura" en la base de datos
@Entity
@Table(name = "licenciaturas")
public class Licenciatura {

    // Clave primaria autoincremental
    @JsonView(Views.Public.class)
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id")
    private Long id;

    // Nombre de la licenciatura (ej. Ingeniería en Sistemas)
    @JsonView(Views.Public.class)
    private String nombre;

    // Especialidad dentro de la licenciatura
    @JsonView(Views.Public.class)
    private String especialidad;

    // Relación uno a muchos: una licenciatura puede tener varios cursos
    @JsonView(Views.Private.class)
    @OneToMany(mappedBy = "licenciatura", cascade = CascadeType.ALL)
    private Set<Curso> cursos;

    // Constructor vacío requerido por JPA
    public Licenciatura() {
    }

    // Constructor con parámetros
    public Licenciatura(Long id, String nombre, String especialidad, Set<Curso> cursos) {
        this.id = id;
        this.nombre = nombre;
        this.especialidad = especialidad;
        this.cursos = cursos;
    }

    // Métodos getter y setter para acceder y modificar los atributos
    public Long getId() {
        return id;
    }
    public void setId(Long id) {
        this.id = id;
    }

    public String getNombre() {
        return nombre;
    }
    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getEspecialidad() {
        return especialidad;
    }
    public void setEspecialidad(String especialidad) {
        this.especialidad = especialidad;
    }

    public Set<Curso> getCursos() {
        return cursos;
    }
    public void setCursos(Set<Curso> cursos) {
        this.cursos = cursos;
    }
}
