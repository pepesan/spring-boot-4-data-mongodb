package com.cursosdedesarrollo.springbootmongodb.repositories;

import com.cursosdedesarrollo.springbootmongodb.documents.Persona;
import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.data.mongodb.repository.Query;

import java.util.List;

public interface PersonaRepository extends MongoRepository<Persona, String> {
    @Query("{ 'nombre': ?0 }")
    List<Persona> buscarPorNombre(String nombre);

    @Query("{ 'nombre': { $regex: ?0, $options: 'i' } }")
    List<Persona> buscarPorNombreParcial(String texto);

    @Query(value = "{ 'nombre': ?0 }", fields = "{ 'nombre': 1 }")
    List<Persona> buscarSoloNombrePorNombre(String nombre);

    @Query(value = "{ 'nombre': ?0 }", count = true)
    long contarPorNombre(String nombre);
}