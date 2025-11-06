package mx.itspa.edu.mx.registrolaboratorio.controller;

// Importaciones necesarias para trabajar con Spring MVC y los modelos
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;

import mx.itspa.edu.mx.registrolaboratorio.models.Curso;
import mx.itspa.edu.mx.registrolaboratorio.models.Estudiante;
import mx.itspa.edu.mx.registrolaboratorio.models.Licenciatura;
import mx.itspa.edu.mx.registrolaboratorio.services.CursoService;
import mx.itspa.edu.mx.registrolaboratorio.services.EstudianteService;
import mx.itspa.edu.mx.registrolaboratorio.services.LicenciaturaService;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

@Controller // Indica que esta clase controlará las rutas web (controlador principal)
public class HomeController {

    // Con @Autowired Spring se encarga de crear los objetos de los servicios automáticamente
    @Autowired
    private CursoService cursoService;

    @Autowired
    private EstudianteService estudianteService;

    @Autowired
    private LicenciaturaService licenciaturaService;

    // ---------------- PÁGINA PRINCIPAL ----------------

    @GetMapping("/home") // Cuando se accede a /home se ejecuta este método
    public String init(Model model) {
        // Trae todos los cursos junto con sus estudiantes
        List<Curso> cursos = cursoService.TodosConEstudiantes();
        System.out.println("Cursos: " + cursos.size());

        // Se agregan datos que se mostrarán en la vista
        model.addAttribute("pageTitle", "Registro de Laboratorio");
        model.addAttribute("cursos", cursos);

        // Devuelve la plantilla llamada "index.html"
        return "index";
    }

    // ---------------- SECCIÓN DE ESTUDIANTES ----------------

    @GetMapping("/estudiantes") // Muestra la lista de todos los estudiantes
    public String goEstudiantes(Model model) {
        List<Estudiante> estudiantes = estudianteService.Todos();
        model.addAttribute("pageTitle", "Estudiantes Registrados");
        model.addAttribute("estudiantes", estudiantes);
        return "Estudiantes/index"; // Muestra la vista con la lista
    }

    @GetMapping("/estudiantes/form") // Muestra el formulario para agregar un nuevo estudiante
    public String nuevoEstudiante(Model model) {
        // Se crea un objeto vacío para rellenar el formulario
        model.addAttribute("estudiante", new Estudiante());
        model.addAttribute("pageTitle", "Nuevo Estudiante");
        return "Estudiantes/form"; // Muestra el formulario
    }

    @PostMapping("/estudiantes/guardar") // Se ejecuta al enviar el formulario
    public String guardarEstudiante(Model model, @ModelAttribute Estudiante estudiante) {
        // Muestra en consola los datos que vienen del formulario
        System.out.println("Nombre: " + estudiante.getNombre());
        System.out.println("Semestre: " + estudiante.getSemestre());
        System.out.println("Correo: " + estudiante.getEmail());

        // Guarda el estudiante usando el servicio
        estudianteService.nuevo(estudiante);

        // Redirige de nuevo a la lista de estudiantes
        return "redirect:/estudiantes";
    }

    @GetMapping("/estudiantes/editar") // Abre el formulario para editar un estudiante
    public String editarEstudiante(@RequestParam("id") Long id, Model model) {
        // Busca al estudiante por su id
        Estudiante estudiante = estudianteService.obtenerPorId(id);
        model.addAttribute("estudiante", estudiante);
        model.addAttribute("pageTitle", "Editar Estudiante");
        return "estudiantes/form"; // Muestra el mismo formulario, pero con los datos cargados
    }

    @GetMapping("/estudiantes/eliminar") // Elimina a un estudiante
    public String eliminarEstudiante(@RequestParam("id") Long id) {
        // Llama al servicio para borrar por id
        estudianteService.eliminarPorId(id);
        // Redirige otra vez a la lista
        return "redirect:/estudiantes";
    }

    // ---------------- SECCIÓN DE CURSOS ----------------

    @GetMapping("/cursos") // Muestra la lista de cursos
    public String goCursos(Model model) {
        // Trae todos los cursos junto con sus relaciones (por ejemplo licenciatura o estudiantes)
        List<Curso> cursos = cursoService.TodosConRelaciones();
        model.addAttribute("pageTitle", "Cursos Registrados");
        model.addAttribute("cursos", cursos);
        return "Cursos/index"; // Devuelve la vista donde se listan
    }

    @GetMapping("/cursos/form") // Formulario para crear un nuevo curso
    public String nuevoCurso(Model model) {
        // Crea un nuevo objeto Curso vacío
        model.addAttribute("curso", new Curso());
        model.addAttribute("pageTitle", "Nuevo Curso");

        // Agrega la lista de licenciaturas para seleccionar en el formulario
        model.addAttribute("licenciaturas", licenciaturaService.todos());
        return "Cursos/form"; // Muestra el formulario
    }

    @PostMapping("/cursos/guardar") // Guarda un curso nuevo o editado
    public String guardarCurso(Model model, @ModelAttribute Curso curso) {
        // Muestra en consola los datos recibidos
        System.out.println("Nombre: " + curso.getNombre());
        System.out.println("Creditos: " + curso.getCreditos());
        System.out.println("Unidades: " + curso.getUnidades());
        System.out.println("licenciatura: " + curso.getLicenciatura());

        // Llama al servicio para guardar en la base de datos
        cursoService.nuevo(curso);
        // Redirige a la lista de cursos
        return "redirect:/cursos";
    }

    @GetMapping("/cursos/editar/{id}") // Edita un curso usando el id en la URL
    public String editarCurso(@PathVariable Long id, Model model) {
        // Obtiene el curso que se quiere editar
        Curso curso = cursoService.obtenerPorId(id);

        // También se cargan las licenciaturas para el formulario
        List<Licenciatura> licenciaturas = licenciaturaService.todos();

        model.addAttribute("curso", curso);
        model.addAttribute("licenciaturas", licenciaturas);
        model.addAttribute("pageTitle", "Editar Curso");
        return "cursos/form"; // Reutiliza el mismo formulario
    }

    @GetMapping("/cursos/eliminar/{id}") // Elimina un curso por su id
    public String eliminar(@PathVariable Long id) {
        // Busca el curso
        Curso curso = cursoService.obtenerPorId(id);
        // Lo elimina
        cursoService.eliminar(curso);
        // Redirige a la lista de cursos
        return "redirect:/cursos";
    }

}
