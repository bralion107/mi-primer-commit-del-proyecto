package mx.itspa.edu.mx.registrolaboratorio.models;

// Importaciones necesarias
import java.util.HashSet;
import java.util.Set;

import com.fasterxml.jackson.annotation.JsonView;

import jakarta.persistence.*;
import mx.itspa.edu.mx.registrolaboratorio.commons.Views;

// Esta clase representa la tabla "cursos" dentro de la base de datos
@Entity
@Table(name = "cursos")
public class Curso {

    // ---------- CAMPOS DE LA TABLA ----------
    @JsonView(Views.Public.class)
    @Id // Indica que este campo es la clave primaria
    @GeneratedValue(strategy = GenerationType.IDENTITY) // Se genera automáticamente (autoincremental)
    @Column(name = "id") // Nombre de la columna en la base de datos
    private Long id;

    // Atributos simples del curso
     @JsonView(Views.Public.class)
    @Column(name="nombre")
    private String nombre;
    @Column(name="creditos")
    private Integer creditos;
    @Column(name="unidades")
    @JsonView(Views.Public.class)
    private Integer unidades;

    // Relación muchos a uno: muchos cursos pueden pertenecer a una misma licenciatura
    @JsonView(Views.Public.class)
    @ManyToOne
    @JoinColumn(name = "licenciatura_id") // Nombre de la columna que almacena el id de la licenciatura
    private Licenciatura licenciatura;

    // Relación muchos a muchos: un curso puede tener varios estudiantes, y un estudiante puede tener varios cursos
    @JsonView(Views.Private.class)
    @ManyToMany
    @JoinTable( // Define la tabla intermedia que une cursos y estudiantes
        name = "cursos_estudiantes", // Nombre de la tabla puente
        joinColumns = @JoinColumn(name = "cursos_id"), // Columna que apunta al id del curso
        inverseJoinColumns = @JoinColumn(name = "estudiante_id") // Columna que apunta al id del estudiante
    )
    private Set<Estudiante> estudiantes = new HashSet<>(); // Se usa un Set para evitar duplicados

    // ---------- CONSTRUCTORES ----------

    // Constructor vacío (obligatorio para JPA)
    public Curso() {}

    // Constructor con todos los campos, incluyendo licenciatura y estudiantes
    public Curso(Long id, String nombre, Integer creditos, Integer unidades, Licenciatura licenciatura,
                 Set<Estudiante> estudiantes) {
        this.id = id;
        this.nombre = nombre;
        this.creditos = creditos;
        this.unidades = unidades;
        this.licenciatura = licenciatura;
        this.estudiantes = estudiantes;
    }

    // Constructor sin licenciatura ni estudiantes (más básico)
    public Curso(Long id, String nombre, Integer creditos, Integer unidades) {
        this.id = id;
        this.nombre = nombre;
        this.creditos = creditos;
        this.unidades = unidades;
    }

    // Constructor con licenciatura pero sin estudiantes
    public Curso(Long id, String nombre, Integer creditos, Integer unidades, Licenciatura licenciatura) {
        this.id = id;
        this.nombre = nombre;
        this.creditos = creditos;
        this.unidades = unidades;
        this.licenciatura = licenciatura;
    }

    // ---------- GETTERS Y SETTERS ----------
    // Sirven para acceder y modificar los atributos del curso desde fuera de la clase

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public String getNombre() { return nombre; }
    public void setNombre(String nombre) { this.nombre = nombre; }

    public Integer getCreditos() { return creditos; }
    public void setCreditos(Integer creditos) { this.creditos = creditos; }

    public Integer getUnidades() { return unidades; }
    public void setUnidades(Integer unidades) { this.unidades = unidades; }

    public Licenciatura getLicenciatura() { return licenciatura; }
    public void setLicenciatura(Licenciatura licenciatura) { this.licenciatura = licenciatura; }

    public Set<Estudiante> getEstudiantes() { return estudiantes; }
    public void setEstudiantes(Set<Estudiante> estudiantes) { this.estudiantes = estudiantes; }
}
