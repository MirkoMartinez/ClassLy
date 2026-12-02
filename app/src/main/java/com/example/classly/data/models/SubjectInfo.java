package com.example.classly.data.models;

/**
 * Modelo del dominio que representa la información de una asignatura o materia cursada por el alumno.
 * 
 * Aplicación de Principios de POO:
 * - Herencia: Extiende de BaseEntity para disponer de una clave primaria única.
 * - Encapsulamiento: Mantiene atributos privados e interactúa mediante getters/setters.
 * - Sobrecarga de Constructores: Permite instanciar la materia especificando o no la cantidad de parciales.
 */
public class SubjectInfo extends BaseEntity {

    // Nombre completo de la materia (ej. "Programación")
    private String name;
    // Carga horaria total expresada en horas cátedra/reloj (ej. 96)
    private int hours;
    // Promedio de calificaciones acumulado
    private double averageGrade;
    // Indicador booleano que especifica si la materia es promocionable sin examen final
    private boolean isPromotional;
    // Nota mínima requerida para alcanzar la condición de promoción (ej. 8.0)
    private double promotionGrade;
    // Cantidad total de exámenes parciales estipulados para la materia
    private int partialsCount;

    /**
     * Constructor básico para crear una materia con valor por defecto de 2 parciales.
     *
     * @param name           Nombre de la asignatura.
     * @param hours          Carga horaria.
     * @param averageGrade   Promedio actual.
     * @param isPromotional  Si admite régimen de promoción.
     * @param promotionGrade Nota mínima para promocionar.
     */
    public SubjectInfo(String name, int hours, double averageGrade, boolean isPromotional, double promotionGrade) {
        super(); // Asigna el UUID heredado de BaseEntity
        this.name = name;
        this.hours = hours;
        this.averageGrade = averageGrade;
        this.isPromotional = isPromotional;
        this.promotionGrade = promotionGrade;
        this.partialsCount = 2; // Valor por defecto
    }

    /**
     * Constructor completo sobrecargado.
     *
     * @param name           Nombre de la asignatura.
     * @param hours          Carga horaria.
     * @param averageGrade   Promedio actual.
     * @param isPromotional  Si admite régimen de promoción.
     * @param promotionGrade Nota mínima para promocionar.
     * @param partialsCount  Cantidad de parciales programados.
     */
    public SubjectInfo(String name, int hours, double averageGrade, boolean isPromotional, double promotionGrade, int partialsCount) {
        super();
        this.name = name;
        this.hours = hours;
        this.averageGrade = averageGrade;
        this.isPromotional = isPromotional;
        this.promotionGrade = promotionGrade;
        this.partialsCount = partialsCount;
    }

    // Encapsulamiento: Getters y Setters públicos

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    public int getHours() { return hours; }
    public void setHours(int hours) { this.hours = hours; }

    public double getAverageGrade() { return averageGrade; }
    public void setAverageGrade(double averageGrade) { this.averageGrade = averageGrade; }

    public boolean isPromotional() { return isPromotional; }
    public void setPromotional(boolean promotional) { isPromotional = promotional; }

    public double getPromotionGrade() { return promotionGrade; }
    public void setPromotionGrade(double promotionGrade) { this.promotionGrade = promotionGrade; }

    public int getPartialsCount() { return partialsCount; }
    public void setPartialsCount(int partialsCount) { this.partialsCount = partialsCount; }
}
