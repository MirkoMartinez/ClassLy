package com.example.classly.data.local.room.daos;

import androidx.room.Dao;
import androidx.room.Insert;
import androidx.room.OnConflictStrategy;
import androidx.room.Query;
import androidx.room.Update;
import com.example.classly.data.local.room.entities.SubjectEntity;
import java.util.List;

/**
 * Data Access Object (DAO) para la entidad SubjectEntity.
 * 
 * Explicación de Anotaciones Room:
 * - @Dao: Define los métodos de acceso a la tabla 'subjects'.
 * - @Query: Define consultas SQL para lectura y borrado.
 * - @Insert: Inserta registros con estrategia REPLACE.
 * - @Update: Actualiza materias modificadas.
 */
@Dao
public interface SubjectDao {

    /**
     * Recupera todas las asignaturas almacenadas en la base de datos SQLite.
     * @return Lista de entidades SubjectEntity.
     */
    @Query("SELECT * FROM subjects")
    List<SubjectEntity> getAllSubjects();

    /**
     * Inserta una asignatura en SQLite. Reemplaza el registro en caso de duplicación de ID.
     * @param subject Entidad SubjectEntity a insertar.
     */
    @Insert(onConflict = OnConflictStrategy.REPLACE)
    void insertSubject(SubjectEntity subject);

    /**
     * Actualiza una asignatura previamente guardada.
     * @param subject Entidad SubjectEntity a actualizar.
     */
    @Update
    void updateSubject(SubjectEntity subject);

    /**
     * Elimina una asignatura de la base de datos filtrando por su ID.
     * @param id Identificador único de la materia.
     */
    @Query("DELETE FROM subjects WHERE id = :id")
    void deleteSubjectById(String id);
}
