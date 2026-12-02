package com.example.classly.data.local.room.daos;

import androidx.room.Dao;
import androidx.room.Insert;
import androidx.room.OnConflictStrategy;
import androidx.room.Query;
import androidx.room.Update;
import com.example.classly.data.local.room.entities.ExamEntity;
import java.util.List;

/**
 * Data Access Object (DAO) para la entidad ExamEntity.
 * 
 * Explicación de Anotaciones Room:
 * - @Dao: Interfaz que Room utiliza para generar el código de acceso a la tabla 'exams'.
 * - @Query: Sentencia SQL personalizada ejecutada directamente sobre la base de datos SQLite.
 * - @Insert: Operación de inserción con estrategia de reemplazo en caso de conflicto de IDs.
 * - @Update: Operación de actualización de registros existentes.
 */
@Dao
public interface ExamDao {

    /**
     * Consulta SQL para recuperar todos los exámenes guardados.
     * @return Lista de entidades ExamEntity.
     */
    @Query("SELECT * FROM exams")
    List<ExamEntity> getAllExams();

    /**
     * Inserta un examen en la tabla SQLite. Reemplaza el registro si existe conflicto de ID.
     * @param exam Entidad ExamEntity a guardar.
     */
    @Insert(onConflict = OnConflictStrategy.REPLACE)
    void insertExam(ExamEntity exam);

    /**
     * Actualiza un examen existente en la tabla SQLite.
     * @param exam Entidad ExamEntity modificada.
     */
    @Update
    void updateExam(ExamEntity exam);

    /**
     * Elimina un examen de la base de datos basándose en su ID único.
     * @param id Clave primaria del examen a eliminar.
     */
    @Query("DELETE FROM exams WHERE id = :id")
    void deleteExamById(String id);
}
