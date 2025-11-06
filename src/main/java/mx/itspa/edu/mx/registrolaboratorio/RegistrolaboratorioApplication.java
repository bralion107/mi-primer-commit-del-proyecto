package mx.itspa.edu.mx.registrolaboratorio;

import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;

import mx.itspa.edu.mx.registrolaboratorio.repositories.ICursoRepository;

@SpringBootApplication
public class RegistrolaboratorioApplication {

    public static void main(String[] args) {
        SpringApplication.run(RegistrolaboratorioApplication.class, args);
        System.out.println("Aplicación iniciada correctamente.");
    }

    @Bean
    public CommandLineRunner init(ICursoRepository cursoRepository) {
        return args -> {
            long total = cursoRepository.count();
            System.out.println("Número total de cursos en la base de datos: " + total);
        };
    }
}
