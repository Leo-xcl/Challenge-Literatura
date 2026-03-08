package com.leopoldo.literatura.Repository;

import com.leopoldo.literatura.Model.Libro;
import org.aspectj.apache.bcel.util.Repository;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import java.util.List;
import java.util.Optional;

public interface LibroRepository extends JpaRepository<Libro, Long> {
    Optional<Libro> findByTituloContainsIgnoreCase(String nombreLibro);

    List<Libro> findLibroByLenguajeContainsIgnoreCase(String lenguaje);
    @Query("select l from Libro l order by l.descargas desc limit 10")
    List<Libro> top10LibrosMasDescargados();

}
