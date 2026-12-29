package com.curso.tareas.controller;

import com.curso.tareas.model.Tarea;
import com.curso.tareas.service.TareaService;
/* puede quedar de la siguiente manera o los import detallados*/
import org.springframework.web.bind.annotation.*;
/*
* import org.springframework.web.bind.annotation.GetMapping;
* import org.springframework.web.bind.annotation.PostMapping;
* import org.springframework.web.bind.annotation.RequestBody;
* import org.springframework.web.bind.annotation.RequestMapping;
* import org.springframework.web.bind.annotation.RestController;
*/

import java.util.List;

@RestController
@RequestMapping("/tareas")
public class TareaController {
    private final TareaService service;
    public TareaController(TareaService service) {
        this.service = service;
    }
    /* Listar las tareas */
    @GetMapping
    public List<Tarea> listar() {
        return service.listar();
    }
    /* Crear Tarea */
    @PostMapping
    public Tarea crear(@RequestBody Tarea tarea) {
        return service.crear(tarea.titulo());
    }
    /* Buscar tarea x ID */
    @GetMapping("/{id}")
    public Tarea buscarPorId(@PathVariable Long id) {
        return service.buscarPorId(id);
    }
    /* Completar Tarea */
    @PutMapping("/{id}/completar")
    public Tarea completar(@PathVariable Long id) {
        return service.completar(id);
    }
    /* Borrar Tarea */
    @DeleteMapping("/{id}")
    public void eliminar(@PathVariable Long id) {
        service.eliminar(id);
    }
}
