package com.leopoldo.literatura.Repository;

import com.leopoldo.literatura.Model.Autor;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.CrudRepository;

import java.util.List;

public interface AutorRepository extends JpaRepository<Autor, Long> {
    @Query("select a from Autor a where a.fechaDeNacimiento <= :anio and a.fechaDeMuerte >= :anio")
    List<Autor> obtenerAutoresVivosPorAnio(Long anio);
    @Query("select a from Autor a where a.nombre ilike %:nombre%")
    List<Autor> obtenerAutorPorNombre(String nombre);
}
