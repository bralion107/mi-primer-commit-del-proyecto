package mx.itspa.edu.mx.registrolaboratorio.models;

import jakarta.persistence.*;
import java.util.HashSet;
import java.util.Set;

// Esta clase representa la tabla "estudiantes" en la base de datos
@Entity
@Table(name = "estudiantes")
public class Estudiante {

    // ---------- CAMPOS DE LA TABLA ----------

    @Id // Indica que este campo es la clave primaria
    @GeneratedValue(strategy = GenerationType.IDENTITY) // Se genera automáticamente (autoincremental)
    @Column(name = "id") // Nombre de la columna en la base de datos
    private Long id;

    // Atributos principales del estudiante
    private String nombre;
    private Integer semestre;
    private String email;

    // Relación muchos a muchos con cursos
    // "mappedBy" indica que esta relación ya está mapeada en la clase Curso (para evitar duplicar la tabla intermedia)
    @ManyToMany(mappedBy = "estudiantes") 
    private Set<Curso> cursos = new HashSet<>(); // Se usa Set para evitar duplicados

    // ---------- CONSTRUCTORES ----------

    // Constructor vacío (necesario para JPA)
    public Estudiante() {}

    // Constructor con todos los campos, incluyendo los cursos
    public Estudiante(Long id, String nombre, Integer semestre, String email, Set<Curso> cursos) {
        this.id = id;
        this.nombre = nombre;
        this.semestre = semestre;
        this.email = email;
        this.cursos = cursos;
    }

    // Constructor sin cursos (más simple)
    public Estudiante(Long id, String nombre, String email, Integer semestre) {
        this.id = id;
        this.nombre = nombre;
        this.email = email;
        this.semestre = semestre;
    }

    // ---------- GETTERS Y SETTERS ----------
    // Métodos para acceder y modificar los datos del estudiante

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public String getNombre() { return nombre; }
    public void setNombre(String nombre) { this.nombre = nombre; }

    public Integer getSemestre() { return semestre; }
    public void setSemestre(Integer semestre) { this.semestre = semestre; }

    public String getEmail() { return email; }
    public void setEmail(String email) { this.email = email; }

    public Set<Curso> getCursos() { return cursos; }
    public void setCursos(Set<Curso> cursos) { this.cursos = cursos; }
}
