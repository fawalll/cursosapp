package com.fawal.cursosapp.model;

import jakarta.persistence.*;

@Entity
@Table(name = "curso")
public class Curso {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false, length = 200)
    private String titulo;

    @Column(nullable = false, length = 100)
    private String categoria;

    @Column(nullable = false)
    private Double precio;

    @Column(name = "duracion_horas", nullable = false)
    private Integer duracionHoras;

    @ManyToOne
    @JoinColumn(name = "profesor_id")
    private Profesor profesor;

    // Constructores
    public Curso() {}

    public Curso(String titulo, String categoria, Double precio, Integer duracionHoras, Profesor profesor) {
        this.titulo = titulo;
        this.categoria = categoria;
        this.precio = precio;
        this.duracionHoras = duracionHoras;
        this.profesor = profesor;
    }

    // Getters y Setters
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public String getTitulo() { return titulo; }
    public void setTitulo(String titulo) { this.titulo = titulo; }

    public String getCategoria() { return categoria; }
    public void setCategoria(String categoria) { this.categoria = categoria; }

    public Double getPrecio() { return precio; }
    public void setPrecio(Double precio) { this.precio = precio; }

    public Integer getDuracionHoras() { return duracionHoras; }
    public void setDuracionHoras(Integer duracionHoras) { this.duracionHoras = duracionHoras; }

    public Profesor getProfesor() { return profesor; }
    public void setProfesor(Profesor profesor) { this.profesor = profesor; }
}
