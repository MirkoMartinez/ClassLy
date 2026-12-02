package com.example.classly.data.local.room.entities;

import androidx.annotation.NonNull;
import androidx.room.Entity;
import androidx.room.PrimaryKey;

/**
 * Entidad de Room para la tabla 'assignments' de trabajos prácticos y tareas.
 * 
 * Explicación de Anotaciones Room:
 * - @Entity(tableName = "assignments"): Asocia la clase a la tabla SQLite "assignments".
 * - @PrimaryKey: Campo clave primaria único.
 * - @NonNull: Valida que la clave primaria sea distinta de null.
 */
@Entity(tableName = "assignments")
public class AssignmentEntity {

    // Clave primaria única del trabajo práctico.
    @PrimaryKey
    @NonNull
    private String id;

    // Columna para la materia asociada
    private String subject;
    // Columna para la fecha límite de entrega
    private String date;
    // Columna para el título del trabajo práctico
    private String title;
    // Columna para la descripción o consigna
    private String description;
    // Columna booleana para el estado de entrega (1 = entregado, 0 = pendiente en SQLite)
    private boolean isSubmitted;
    // Columna para la calificación (permite valor nulo)
    private Double grade;

    /**
     * Constructor para la rehidratación de la entidad por el motor ORM de Room.
     *
     * @param id          Identificador único.
     * @param subject     Asignatura.
     * @param date        Fecha de entrega.
     * @param title       Título del TP.
     * @param description Descripción de consigna.
     * @param isSubmitted Estado de entrega.
     * @param grade       Nota obtenida.
     */
    public AssignmentEntity(@NonNull String id, String subject, String date, String title, String description, boolean isSubmitted, Double grade) {
        this.id = id;
        this.subject = subject;
        this.date = date;
        this.title = title;
        this.description = description;
        this.isSubmitted = isSubmitted;
        this.grade = grade;
    }

    // Getters y Setters requeridos

    @NonNull
    public String getId() { return id; }
    public void setId(@NonNull String id) { this.id = id; }

    public String getSubject() { return subject; }
    public String getDate() { return date; }
    public String getTitle() { return title; }
    public String getDescription() { return description; }
    public boolean isSubmitted() { return isSubmitted; }
    public Double getGrade() { return grade; }
}
