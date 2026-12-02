package com.example.classly.data.models;

import java.util.UUID;

/**
 * Clase base abstracta que representa una entidad de datos fundamental en el sistema.
 * 
 * Conceptos clave de Programación Orientada a Objetos (POO) demostrados:
 * 1. Abstracción: Al declararse como 'abstract', no se pueden crear instancias directas de BaseEntity;
 *    sirve como una plantilla estructural para entidades concretas (ClassInfo, ExamInfo, etc.).
 * 2. Encapsulamiento: El atributo 'id' está protegido ('protected'), restringiendo el acceso directo
 *    y permitiendo que las clases hijas lo hereden de forma segura.
 * 3. Herencia: Provee una identificación única universal (UUID) y métodos comunes de acceso (getters/setters)
 *    para evitar la duplicación de código en la capa de modelos.
 */
public abstract class BaseEntity {

    // Identificador único universal (UUID) codificado como String para cada entidad.
    protected String id;

    /**
     * Constructor por defecto.
     * Genera automáticamente un UUID aleatorio convirtiéndolo a String.
     */
    public BaseEntity() {
        // Asignación de identificador único utilizando java.util.UUID
        this.id = UUID.randomUUID().toString();
    }

    /**
     * Constructor sobrecargado.
     * Permite especificar un ID existente o generar uno nuevo si el parámetro es nulo.
     *
     * @param id Identificador único preexistente o null.
     */
    public BaseEntity(String id) {
        // Expresión ternaria para validar la existencia del ID recibido
        this.id = id != null ? id : UUID.randomUUID().toString();
    }

    /**
     * Obtiene el identificador único de la entidad.
     * @return El ID en formato String.
     */
    public String getId() {
        return id;
    }

    /**
     * Establece o actualiza el identificador de la entidad.
     * @param id El nuevo ID en formato String.
     */
    public void setId(String id) {
        this.id = id;
    }
}
