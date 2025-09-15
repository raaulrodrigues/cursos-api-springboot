package com.example.cursos;

import com.example.cursos.model.Course;
import com.example.cursos.repository.CourseRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;

@SpringBootApplication
public class CursosApplication {

    public static void main(String[] args) {
        SpringApplication.run(CursosApplication.class, args);
    }

    @Bean
    CommandLineRunner initDatabase(CourseRepository courseRepository) {
        return args -> {
            Course c1 = new Course();
            c1.setName("API com Spring Boot");
            c1.setCategory("Back-end");

            Course c2 = new Course();
            c2.setName("Web com Angular");
            c2.setCategory("Front-end");

            courseRepository.save(c1);
            courseRepository.save(c2);
        };
    }
}