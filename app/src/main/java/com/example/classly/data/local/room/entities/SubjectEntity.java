package com.example.classly.data.local.room.entities;

import androidx.annotation.NonNull;
import androidx.room.Entity;
import androidx.room.PrimaryKey;

/**
 * Entidad de Room que mapea la tabla 'subjects' en la base de datos SQLite del dispositivo.
 * 
 * Explicación de Anotaciones Room:
 * - @Entity(tableName = "subjects"): Mapea esta clase a la tabla SQLite llamada "subjects".
 * - @PrimaryKey: Define la clave primaria irrepetible de cada materia.
 * - @NonNull: Impide valores nulos en el campo identificador.
 */
@Entity(tableName = "subjects")
public class SubjectEntity {

    // Clave primaria identificadora de la materia.
    @PrimaryKey
    @NonNull
    private String id;

    // Columna de nombre de asignatura
    private String name;
    // Columna de carga horaria
    private int hours;
    // Columna para el promedio de calificaciones
    private double averageGrade;
    // Columna booleana (0 o 1 en SQLite) que indica si es promocionable
    private boolean isPromotional;
    // Columna para la nota requerida de promoción
    private double promotionGrade;
    // Columna para la cantidad de parciales estipulados
    private int partialsCount;

    /**
     * Constructor utilizado por Room para reconstruir objetos SubjectEntity desde la base de datos.
     *
     * @param id             Clave única.
     * @param name           Nombre de la materia.
     * @param hours          Carga horaria.
     * @param averageGrade   Nota promedio.
     * @param isPromotional  Indicador de promoción.
     * @param promotionGrade Nota para promocionar.
     * @param partialsCount  Cantidad de parciales.
     */
    public SubjectEntity(@NonNull String id, String name, int hours, double averageGrade, boolean isPromotional, double promotionGrade, int partialsCount) {
        this.id = id;
        this.name = name;
        this.hours = hours;
        this.averageGrade = averageGrade;
        this.isPromotional = isPromotional;
        this.promotionGrade = promotionGrade;
        this.partialsCount = partialsCount;
    }

    // Getters y Setters públicos

    @NonNull
    public String getId() { return id; }
    public void setId(@NonNull String id) { this.id = id; }

    public String getName() { return name; }
    public int getHours() { return hours; }
    public double getAverageGrade() { return averageGrade; }
    public boolean isPromotional() { return isPromotional; }
    public double getPromotionGrade() { return promotionGrade; }
    public int getPartialsCount() { return partialsCount; }
}
