package com.curso.tareas.controller;

import com.curso.tareas.model.Tarea;
import com.curso.tareas.service.TareaService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/tareas")
public class TareaController {
    private final TareaService service;
    public TareaController(TareaService service) {
        this.service = service;
    }
    @GetMapping
    public List<Tarea> listar() {
        return service.listar();
    }
    @PostMapping
    public Tarea crear(@RequestBody Tarea tarea) {
        return service.crear(tarea.titulo());
    }
}
