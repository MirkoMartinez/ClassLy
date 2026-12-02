package com.example.classly.data.local.room.daos;

import androidx.room.Dao;
import androidx.room.Insert;
import androidx.room.OnConflictStrategy;
import androidx.room.Query;
import androidx.room.Update;
import com.example.classly.data.local.room.entities.ClassEntity;
import java.util.List;

/**
 * Data Access Object (DAO) para la entidad ClassEntity.
 * 
 * Explicación de Anotaciones Room:
 * - @Dao: Marca esta interfaz como un objeto de acceso a datos para Room. Room genera la implementación en tiempo de compilación.
 * - @Query: Permite ejecutar sentencias SQL nativas para consultas avanzadas en SQLite.
 * - @Insert(onConflict = OnConflictStrategy.REPLACE): Inserta un nuevo registro en la tabla; si el ID ya existe, reemplaza la fila.
 * - @Update: Actualiza un registro existente basándose en su clave primaria.
 */
@Dao
public interface ClassDao {

    /**
     * Consulta SQL para obtener todas las clases guardadas en la base de datos.
     * @return Lista completa de entidades ClassEntity.
     */
    @Query("SELECT * FROM classes")
    List<ClassEntity> getAllClasses();

    /**
     * Consulta SQL filtrada por el día de la semana.
     * @param dayIndex Índice del día (0 para Lunes, 1 para Martes, etc.).
     * @return Lista de clases programadas para el día indicado.
     */
    @Query("SELECT * FROM classes WHERE dayIndex = :dayIndex")
    List<ClassEntity> getClassesByDay(int dayIndex);

    /**
     * Inserta una nueva clase en la base de datos SQLite. Si la clase ya existe (mismo ID), la reemplaza.
     * @param classEntity Entidad de clase a insertar.
     */
    @Insert(onConflict = OnConflictStrategy.REPLACE)
    void insertClass(ClassEntity classEntity);

    /**
     * Actualiza los datos de una clase existente en la base de datos.
     * @param classEntity Entidad de clase a actualizar.
     */
    @Update
    void updateClass(ClassEntity classEntity);

    /**
     * Consulta SQL para eliminar una clase de la base de datos por su ID.
     * @param id Identificador único de la clase a eliminar.
     */
    @Query("DELETE FROM classes WHERE id = :id")
    void deleteClassById(String id);
}
