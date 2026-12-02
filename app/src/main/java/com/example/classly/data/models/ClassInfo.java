package com.example.classly.data.models;

/**
 * Modelo de datos del dominio que representa la información de una clase o cursada académica.
 * 
 * Conceptos clave de POO aplicados:
 * - Herencia: Extiende de BaseEntity, heredando la propiedad de identificación única (ID).
 * - Encapsulamiento: Los atributos de la clase son privados ('private') y solo pueden ser consultados
 *   o modificados mediante sus correspondientes métodos getters y setters públicos.
 */
public class ClassInfo extends BaseEntity {

    // Nombre de la asignatura o materia (ej. "Matemáticas II")
    private String subject;
    // Rango horario de cursada (ej. "08:00 - 10:00")
    private String time;
    // Ubicación o número de aula/laboratorio (ej. "Aula 302")
    private String room;
    // Nombre del docente a cargo de la comisión (ej. "Dr. García")
    private String professor;
    // Índice del día de la semana (0 = Lunes, 1 = Martes, ..., 4 = Viernes)
    private int dayIndex;

    /**
     * Constructor principal para inicializar una nueva clase académica.
     * Invoca al constructor de la clase madre (BaseEntity) mediante 'super()' para asignar el UUID.
     *
     * @param subject   Nombre de la materia.
     * @param time      Rango horario.
     * @param room      Aula o laboratorio.
     * @param professor Docente a cargo.
     * @param dayIndex  Índice numérico del día de cursada (0 a 4).
     */
    public ClassInfo(String subject, String time, String room, String professor, int dayIndex) {
        super(); // Llamada explícita al constructor de BaseEntity para generar el ID único
        this.subject = subject;
        this.time = time;
        this.room = room;
        this.professor = professor;
        this.dayIndex = dayIndex;
    }

    // Métodos Accesores (Getters) y Modificadores (Setters) con encapsulamiento

    public String getSubject() { return subject; }
    public void setSubject(String subject) { this.subject = subject; }

    public String getTime() { return time; }
    public void setTime(String time) { this.time = time; }

    public String getRoom() { return room; }
    public void setRoom(String room) { this.room = room; }

    public String getProfessor() { return professor; }
    public void setProfessor(String professor) { this.professor = professor; }

    public int getDayIndex() { return dayIndex; }
    public void setDayIndex(int dayIndex) { this.dayIndex = dayIndex; }
}
