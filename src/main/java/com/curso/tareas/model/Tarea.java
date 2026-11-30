package com.curso.tareas.model;

public record Tarea(Long id, String titulo, boolean hecha) {

    public Tarea(Long id, String titulo) {
        this(id, titulo, false);
    }

    public Tarea completada() {
        return new Tarea(id, titulo, true);
    }

    public Tarea conId(Long nuevoId) {
        return new Tarea(nuevoId, titulo, hecha);
    }

    @Override
    public String toString() {
        return (hecha ? "[x] " : "[ ] ") + id + " - " + titulo;
    }

}
/* Antes =========================
public class Tarea {
    private final Long id;
    private final String titulo;
    private boolean hecha;

    public Tarea(Long id, String titulo) {
        this.id = id;
        this.titulo = titulo;
        this.hecha = false;
    }
    public Long getId() {
        return id;
    }
    public String getTitulo() {
        return titulo;
    }
    public boolean isHecha() {
        return hecha;
    }
    public void completar() {
        hecha = true;
    }
    @Override
    public String toString() {
        return (hecha ? "[X] " : "[ ] ") + id + " - " + titulo;
    }
}
*/
