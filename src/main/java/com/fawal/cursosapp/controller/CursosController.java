package com.fawal.cursosapp.controller;

import com.fawal.cursosapp.model.Curso;
import com.fawal.cursosapp.model.Profesor;
import com.fawal.cursosapp.repository.CursoRepository;
import com.fawal.cursosapp.repository.ProfesorRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
public class CursosController {

    @Autowired
    private CursoRepository cursoRepository;

    @Autowired
    private ProfesorRepository profesorRepository;

    // GET /inicio → página principal
    @GetMapping("/inicio")
    public String inicio() {
        return "inicio";
    }

    @GetMapping("/")
    public String root() {
        return "redirect:/inicio";
    }

    // GET /listadoCurso → tabla de todos los cursos
    @GetMapping("/listadoCurso")
    public String listadoCursos(Model model) {
        model.addAttribute("cursos", cursoRepository.findAll());
        return "listadoCurso";
    }

    // GET /listadoProfesor → tabla de todos los profesores
    @GetMapping("/listadoProfesor")
    public String listadoProfesores(Model model) {
        model.addAttribute("profesores", profesorRepository.findAll());
        return "listadoProfesor";
    }

    // GET /altaCurso → formulario de alta de curso
    @GetMapping("/altaCurso")
    public String altaCursoForm(Model model) {
        model.addAttribute("curso", new Curso());
        model.addAttribute("profesores", profesorRepository.findAll());
        return "altaCurso";
    }

    // POST /altaCurso → guardar curso en BD
    // @ModelAttribute recoge titulo/categoria/precio/duracionHoras del th:field del form
    // profesorId viene del <select name="profesorId"> separado (no es campo directo de Curso)
    @PostMapping("/altaCurso")
    public String altaCursoSubmit(
            @ModelAttribute Curso curso,
            @RequestParam(value = "profesorId", required = false) Long profesorId) {

        if (profesorId != null) {
            profesorRepository.findById(profesorId).ifPresent(curso::setProfesor);
        }
        cursoRepository.save(curso);
        return "redirect:/listadoCurso";
    }

    // GET /altaProfesor → formulario de alta de profesor
    @GetMapping("/altaProfesor")
    public String altaProfesorForm(Model model) {
        model.addAttribute("profesor", new Profesor());
        return "altaProfesor";
    }

    // POST /altaProfesor → guardar profesor en BD
    @PostMapping("/altaProfesor")
    public String altaProfesorSubmit(@ModelAttribute Profesor profesor) {
        profesorRepository.save(profesor);
        return "redirect:/listadoProfesor";
    }
}
