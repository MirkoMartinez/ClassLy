package com.example.classly.data.local.room.entities;

import androidx.annotation.NonNull;
import androidx.room.Entity;
import androidx.room.PrimaryKey;

/**
 * Entidad de Room que representa la tabla 'exams' en la base de datos SQLite.
 * 
 * Explicación de Anotaciones Room:
 * - @Entity(tableName = "exams"): Declara la estructura de la tabla relacional "exams".
 * - @PrimaryKey: Clave primaria de SQLite basada en el UUID único del examen.
 * - @NonNull: Restringe la columna clave impidiendo que almacene valores nulos.
 */
@Entity(tableName = "exams")
public class ExamEntity {

    // Clave primaria obligatoria de la tabla de exámenes.
    @PrimaryKey
    @NonNull
    private String id;

    // Columna de asignatura asociada
    private String subject;
    // Columna de fecha del examen ("YYYY-MM-DD")
    private String date;
    // Columna de tipo de evaluación (Parcial/Final)
    private String type;
    // Columna de temas o contenidos evaluados
    private String topic;
    // Columna para la calificación (permite valor nulo en SQLite si no fue cargada aún)
    private Double grade;

    /**
     * Constructor utilizado por el ORM de Room para mapear filas SQL a instancias de ExamEntity.
     *
     * @param id      Clave primaria.
     * @param subject Materia.
     * @param date    Fecha.
     * @param type    Tipo de examen.
     * @param topic   Contenido evaluado.
     * @param grade   Calificación obtenida.
     */
    public ExamEntity(@NonNull String id, String subject, String date, String type, String topic, Double grade) {
        this.id = id;
        this.subject = subject;
        this.date = date;
        this.type = type;
        this.topic = topic;
        this.grade = grade;
    }

    // Métodos de acceso accesibles para el motor de Room

    @NonNull
    public String getId() { return id; }
    public void setId(@NonNull String id) { this.id = id; }

    public String getSubject() { return subject; }
    public String getDate() { return date; }
    public String getType() { return type; }
    public String getTopic() { return topic; }
    public Double getGrade() { return grade; }
}
