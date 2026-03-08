package com.leopoldo.literatura.Model;
import jakarta.persistence.*;
import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

@Entity
@Table(name = "libros")
public class Libro {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    Long id;
    @Column(unique = true)
    String titulo;
    @ManyToMany(fetch = FetchType.EAGER, cascade = CascadeType.ALL)
    @JoinTable(
            name = "libro_autor",
            joinColumns = @JoinColumn(name = "libro_id"),
            inverseJoinColumns = @JoinColumn(name = "autor_id")
    )
    List<Autor> autores = new ArrayList<>();
    String lenguaje;
    Double descargas;

    public Libro(DatosLibro dLibro) {
        this.titulo =  dLibro.titulo();
        this.lenguaje = dLibro.lenguajes() != null && !dLibro.lenguajes().isEmpty() ? dLibro.lenguajes().get(0) : "";
        this.descargas = dLibro.descargas();
    }

    public Libro() {}

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    public String getTitulo() { return titulo; }
    public void setTitulo(String titulo) { this.titulo = titulo; }
    public List<Autor> getAutores() { return autores; }
    public void setAutores(List<Autor> autores) { this.autores = autores; }
    public String getLenguaje() { return lenguaje; }
    public void setLenguaje(String lenguaje) { this.lenguaje = lenguaje; }
    public Double getDescargas() { return descargas; }
    public void setDescargas(Double descargas) { this.descargas = descargas; }

    @Override
    public String toString() {
        String autoresStr = autores.stream()
                .map(a -> "Autor: " + a.getNombre())
                .collect(Collectors.joining("\n"));
        return "---Libro:---\n" +
                "Titulo: " + titulo + "\n" +
                autoresStr +
                "\nIdioma: " + lenguaje + "\n" +
                "Numero de descargas: " + descargas.toString();
    }
}