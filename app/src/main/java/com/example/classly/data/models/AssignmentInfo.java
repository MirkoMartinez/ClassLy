package com.example.classly.data.models;

import android.annotation.SuppressLint;
import java.time.LocalDate;
import java.time.temporal.ChronoUnit;

/**
 * Modelo del dominio que representa un trabajo práctico (TP), entrega o tarea académica.
 * 
 * Principios de POO aplicados:
 * - Herencia: Extiende de BaseEntity reutilizando la lógica del UUID único.
 * - Encapsulamiento: Protege el estado de la entrega (isSubmitted, grade, description, etc.).
 */
public class AssignmentInfo extends BaseEntity {

    // Nombre de la asignatura correspondiente
    private String subject;
    // Fecha límite de entrega en formato ISO ("YYYY-MM-DD")
    private String date;
    // Título descriptivo del trabajo práctico (ej. "TP 1: Estructuras")
    private String title;
    // Consigna o descripción detallada del trabajo práctico
    private String description;
    // Estado de la entrega (true = entregado, false = pendiente)
    private boolean isSubmitted;
    // Nota u observaciones de la calificación (Double para permitir valor nulo si no está corregido)
    private Double grade;

    /**
     * Constructor principal para instanciar un trabajo práctico en estado pendiente.
     *
     * @param subject     Nombre de la asignatura.
     * @param date        Fecha límite de entrega ("YYYY-MM-DD").
     * @param title       Título del TP.
     * @param description Consigna o descripción del trabajo.
     */
    public AssignmentInfo(String subject, String date, String title, String description) {
        super(); // Invoca a BaseEntity para autogenerar el ID
        this.subject = subject;
        this.date = date;
        this.title = title;
        this.description = description;
        this.isSubmitted = false; // Por defecto no está entregado
        this.grade = null;        // Sin nota inicial
    }

    // Getters y Setters encapsulados

    public String getSubject() { return subject; }
    public void setSubject(String subject) { this.subject = subject; }

    public String getDate() { return date; }
    public void setDate(String date) { this.date = date; }

    public String getTitle() { return title; }
    public void setTitle(String title) { this.title = title; }

    public String getDescription() { return description; }
    public void setDescription(String description) { this.description = description; }

    public boolean isSubmitted() { return isSubmitted; }
    public void setSubmitted(boolean submitted) { isSubmitted = submitted; }

    public Double getGrade() { return grade; }
    public void setGrade(Double grade) { this.grade = grade; }

    /**
     * Calcula los días restantes hasta la fecha límite de entrega del trabajo práctico.
     * Utiliza LocalDate y ChronoUnit de Java 8+.
     *
     * @return Días restantes (entero).
     */
    @SuppressLint("NewApi")
    public int getDaysRemaining() {
        try {
            LocalDate dueDate = LocalDate.parse(this.date);
            return (int) ChronoUnit.DAYS.between(LocalDate.now(), dueDate);
        } catch (Exception e) {
            return 0;
        }
    }
}
