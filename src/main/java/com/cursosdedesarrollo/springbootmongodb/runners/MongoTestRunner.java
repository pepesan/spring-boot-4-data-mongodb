package com.cursosdedesarrollo.springbootmongodb.runners;

import com.cursosdedesarrollo.springbootmongodb.documents.Persona;
import com.cursosdedesarrollo.springbootmongodb.repositories.PersonaRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import java.util.Optional;

@Configuration
public class MongoTestRunner {

    @Bean
    CommandLineRunner run(PersonaRepository repository) {
        return args -> {
            // ====== LIMPIEZA ======
            repository.deleteAll();
            System.out.println("Colección 'personas' vaciada.");

            // ====== CREATE ======
            Persona p1 = repository.save(new Persona("Prueba Mongo"));
            Persona p2 = repository.save(new Persona("Juan"));
            Persona p3 = repository.save(new Persona("Julia"));
            Persona p4 = repository.save(new Persona("JULIO"));

            System.out.println("Insertadas personas:");
            System.out.println(" - " + p1.getId() + " => " + p1.getNombre());
            System.out.println(" - " + p2.getId() + " => " + p2.getNombre());
            System.out.println(" - " + p3.getId() + " => " + p3.getNombre());
            System.out.println(" - " + p4.getId() + " => " + p4.getNombre());

            // ====== READ (findAll) ======
            System.out.println("\nListado completo (findAll):");
            repository.findAll().forEach(persona ->
                    System.out.println(" * " + persona.getId() + " => " + persona.getNombre())
            );

            // ====== READ (findById) ======
            System.out.println("\nLectura por id (findById) usando el id de Juan:");
            Optional<Persona> juanOpt = repository.findById(p2.getId());
            juanOpt.ifPresentOrElse(
                    persona -> System.out.println("Encontrado: " + persona.getId() + " => " + persona.getNombre()),
                    () -> System.out.println("No encontrado")
            );

            // ====== UPDATE ======
            System.out.println("\nUpdate: cambiando 'Juan' a 'Juan Actualizado'...");
            juanOpt.ifPresent(persona -> {
                persona.setNombre("Juan Actualizado");
                Persona actualizado = repository.save(persona);
                System.out.println("Actualizado: " + actualizado.getId() + " => " + actualizado.getNombre());
            });

            // ====== QUERY PERSONALIZADA: buscarPorNombre (exacto) ======
            System.out.println("\n@Query buscarPorNombre('Prueba Mongo'):");
            repository.buscarPorNombre("Prueba Mongo").forEach(persona ->
                    System.out.println(" - " + persona.getId() + " => " + persona.getNombre())
            );

            // ====== QUERY PERSONALIZADA: buscarPorNombreParcial (regex, i) ======
            System.out.println("\n@Query buscarPorNombreParcial('ju') (case-insensitive):");
            repository.buscarPorNombreParcial("ju").forEach(persona ->
                    System.out.println(" - " + persona.getId() + " => " + persona.getNombre())
            );

            // ====== QUERY PERSONALIZADA: contarPorNombre ======
            System.out.println("\n@Query contarPorNombre('Prueba Mongo'):");
            long count = repository.contarPorNombre("Prueba Mongo");
            System.out.println("Total: " + count);

            // ====== DELETE ======
            System.out.println("\nDelete: borrando 'Prueba Mongo' por id...");
            repository.deleteById(p1.getId());

            System.out.println("\nListado final tras delete:");
            repository.findAll().forEach(persona ->
                    System.out.println(" * " + persona.getId() + " => " + persona.getNombre())
            );

            System.out.println("\nFin de pruebas CRUD + queries personalizadas.");
        };
    }
}
