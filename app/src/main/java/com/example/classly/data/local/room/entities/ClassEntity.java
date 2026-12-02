package com.example.classly.data.local.room.entities;

import androidx.annotation.NonNull;
import androidx.room.Entity;
import androidx.room.PrimaryKey;

/**
 * Entidad de persistencia de Room para mapear la tabla 'classes' en la base de datos SQLite local.
 * 
 * Explicación de Anotaciones Room:
 * - @Entity(tableName = "classes"): Define esta clase Java como una tabla relacional en la BD SQLite llamada "classes".
 * - @PrimaryKey: Marca la variable 'id' como la clave primaria única de cada fila en la tabla.
 * - @NonNull: Garantiza a nivel de código y base de datos que la clave primaria no pueda tomar valores nulos.
 */
@Entity(tableName = "classes")
public class ClassEntity {

    // Clave primaria de la tabla 'classes', no puede ser nula.
    @PrimaryKey
    @NonNull
    private String id;

    // Columna para el nombre de la asignatura
    private String subject;
    // Columna para el rango horario de la clase
    private String time;
    // Columna para la ubicación o aula
    private String room;
    // Columna para el nombre del docente
    private String professor;
    // Columna para el día de la semana (0 a 4)
    private int dayIndex;

    /**
     * Constructor utilizado por Room ORM para instanciar objetos a partir de los registros de la base de datos.
     *
     * @param id        Clave primaria única.
     * @param subject   Materia.
     * @param time      Horario.
     * @param room      Aula.
     * @param professor Docente.
     * @param dayIndex  Día de la semana.
     */
    public ClassEntity(@NonNull String id, String subject, String time, String room, String professor, int dayIndex) {
        this.id = id;
        this.subject = subject;
        this.time = time;
        this.room = room;
        this.professor = professor;
        this.dayIndex = dayIndex;
    }

    // Getters y Setters requeridos por Room para mapear los campos privados

    @NonNull
    public String getId() { return id; }
    public void setId(@NonNull String id) { this.id = id; }

    public String getSubject() { return subject; }
    public String getTime() { return time; }
    public String getRoom() { return room; }
    public String getProfessor() { return professor; }
    public int getDayIndex() { return dayIndex; }
}
