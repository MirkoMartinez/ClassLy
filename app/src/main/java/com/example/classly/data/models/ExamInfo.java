package com.example.classly.data.models;

import android.annotation.SuppressLint;
import java.time.LocalDate;
import java.time.temporal.ChronoUnit;

/**
 * Modelo del dominio que representa la información detallada de un examen o evaluación académica.
 * 
 * Conceptos clave de POO aplicados:
 * - Herencia: Hereda de BaseEntity obteniendo la gestión del identificador único (ID).
 * - Encapsulamiento: Mantiene atributos privados e interactúa mediante getters/setters.
 * - Sobrecarga de Constructores (Polimorfismo en tiempo de compilación): Provee múltiples constructores
 *   según si el examen ya posee calificación asignada o si es una evaluación futura.
 */
public class ExamInfo extends BaseEntity {

    // Nombre de la asignatura asociada al examen
    private String subject;
    // Fecha programada del examen en formato ISO ("YYYY-MM-DD")
    private String date;
    // Tipo o modalidad de evaluación (ej. "Parcial", "Final", "Recuperatorio")
    private String type;
    // Tema o contenidos específicos evaluados (ej. "Integrales Múltiples")
    private String topic;
    // Calificación numérica obtenida (Double envuelto que permite valor 'null' si está pendiente)
    private Double grade;

    /**
     * Constructor para exámenes pendientes (sin nota registrada).
     *
     * @param subject Asignatura a evaluar.
     * @param date    Fecha en formato String ("YYYY-MM-DD").
     * @param type    Tipo de examen.
     * @param topic   Tema o contenido.
     */
    public ExamInfo(String subject, String date, String type, String topic) {
        super(); // Invoca al constructor de BaseEntity para asignar ID único
        this.subject = subject;
        this.date = date;
        this.type = type;
        this.topic = topic;
        this.grade = null; // Inicializado explícitamente en nulo (pendiente)
    }

    /**
     * Constructor sobrecargado para exámenes con nota asignada.
     *
     * @param subject Asignatura evaluada.
     * @param date    Fecha en formato String ("YYYY-MM-DD").
     * @param type    Tipo de examen.
     * @param topic   Tema o contenido.
     * @param grade   Calificación obtenida.
     */
    public ExamInfo(String subject, String date, String type, String topic, Double grade) {
        super(); // Invoca al constructor de BaseEntity
        this.subject = subject;
        this.date = date;
        this.type = type;
        this.topic = topic;
        this.grade = grade;
    }

    // Getters y Setters encapsulados

    public String getSubject() { return subject; }
    public void setSubject(String subject) { this.subject = subject; }

    public String getDate() { return date; }
    public void setDate(String date) { this.date = date; }

    public String getType() { return type; }
    public void setType(String type) { this.type = type; }

    public String getTopic() { return topic; }
    public void setTopic(String topic) { this.topic = topic; }

    public Double getGrade() { return grade; }
    public void setGrade(Double grade) { this.grade = grade; }

    /**
     * Calcula los días restantes desde la fecha actual hasta el día del examen.
     * Utiliza la API moderna de fechas de Java (java.time.LocalDate) y ChronoUnit.DAYS.
     *
     * @return Cantidad de días restantes como entero (positivo si es futuro, negativo si ya pasó, 0 si hay error).
     */
    @SuppressLint("NewApi")
    public int getDaysRemaining() {
        try {
            // Conversión del String ISO "YYYY-MM-DD" a objeto LocalDate
            LocalDate examDate = LocalDate.parse(this.date);
            // Cálculo de diferencia en días entre la fecha actual del sistema y la del examen
            return (int) ChronoUnit.DAYS.between(LocalDate.now(), examDate);
        } catch (Exception e) {
            // En caso de error de parseo de fecha, retorna 0 de forma segura
            return 0;
        }
    }
}
