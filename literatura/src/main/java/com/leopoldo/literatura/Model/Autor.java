package com.leopoldo.literatura.Model;
import jakarta.persistence.*;
import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

@Entity
@Table(name = "autores")
public class Autor {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    @Column
    private String nombre;
    private Integer fechaDeNacimiento;
    public Integer fechaDeMuerte;
    @ManyToMany(mappedBy = "autores", fetch = FetchType.EAGER)
    private List<Libro> libros = new ArrayList<>();

    public Autor() {}

    public Autor(DatosAutor datosAutor) {
        this.nombre = datosAutor.nombre();
        this.fechaDeNacimiento = datosAutor.fechaDeNacimiento();
        this.fechaDeMuerte = datosAutor.fechaDeMuerte();
    }

    public Long getId()
    { return id; }
    public void setId(Long id)
    { this.id = id; }
    public String getNombre()
    { return nombre; }
    public void setNombre(String nombre)
    { this.nombre = nombre; }
    public Integer getFechaDeNacimiento()
    { return fechaDeNacimiento; }
    public void setFechaDeNacimiento(Integer fechaDeNacimiento) {
        this.fechaDeNacimiento = fechaDeNacimiento; }
    public Integer getFechaDeMuerte()
    { return fechaDeMuerte; }
    public void setFechaDeMuerte(Integer fechaDeMuerte)
    { this.fechaDeMuerte = fechaDeMuerte; }
    public List<Libro> getLibros()
    { return libros; }
    public void setLibros(List<Libro> libros)
    { this.libros = libros; }

    @Override
    public String toString() {
        String librosStr = libros.stream()
                .map(l -> "Libro: " + l.getTitulo())
                .collect(Collectors.joining("\n"));
        return "---Autor:---" +
                "\nNombre: " + nombre + "\n" +
                librosStr+
                "\nAño de nacimiento: " + (fechaDeNacimiento != null ? fechaDeNacimiento : "Desconocido") + "\n" +
                "Año de muerte: " + (fechaDeMuerte != null ? fechaDeMuerte : "Desconocido");
    }
}