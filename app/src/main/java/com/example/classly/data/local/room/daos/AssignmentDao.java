package com.example.classly.data.local.room.daos;

import androidx.room.Dao;
import androidx.room.Insert;
import androidx.room.OnConflictStrategy;
import androidx.room.Query;
import androidx.room.Update;
import com.example.classly.data.local.room.entities.AssignmentEntity;
import java.util.List;

/**
 * Data Access Object (DAO) para la entidad AssignmentEntity.
 * 
 * Explicación de Anotaciones Room:
 * - @Dao: Interfaz que mapea las operaciones sobre la tabla 'assignments'.
 * - @Query: Consultas SQL directas sobre la base de datos SQLite.
 * - @Insert: Inserción de trabajos prácticos con estrategia de resolución de conflictos.
 * - @Update: Actualización de datos de tareas.
 */
@Dao
public interface AssignmentDao {

    /**
     * Consulta SQL para obtener todos los trabajos prácticos registrados.
     * @return Lista de entidades AssignmentEntity.
     */
    @Query("SELECT * FROM assignments")
    List<AssignmentEntity> getAllAssignments();

    /**
     * Inserta un nuevo trabajo práctico en SQLite. Reemplaza registros con la misma clave primaria.
     * @param assignment Entidad AssignmentEntity.
     */
    @Insert(onConflict = OnConflictStrategy.REPLACE)
    void insertAssignment(AssignmentEntity assignment);

    /**
     * Actualiza la información de un trabajo práctico existente.
     * @param assignment Entidad AssignmentEntity con los datos actualizados.
     */
    @Update
    void updateAssignment(AssignmentEntity assignment);

    /**
     * Elimina un trabajo práctico por su ID.
     * @param id Identificador clave del trabajo práctico.
     */
    @Query("DELETE FROM assignments WHERE id = :id")
    void deleteAssignmentById(String id);
}
