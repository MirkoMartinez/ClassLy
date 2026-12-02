package com.example.classly.data.local.room;

import android.content.Context;
import androidx.room.Database;
import androidx.room.Room;
import androidx.room.RoomDatabase;
import com.example.classly.data.local.room.daos.AssignmentDao;
import com.example.classly.data.local.room.daos.ClassDao;
import com.example.classly.data.local.room.daos.ExamDao;
import com.example.classly.data.local.room.daos.SubjectDao;
import com.example.classly.data.local.room.entities.AssignmentEntity;
import com.example.classly.data.local.room.entities.ClassEntity;
import com.example.classly.data.local.room.entities.ExamEntity;
import com.example.classly.data.local.room.entities.SubjectEntity;

/**
 * Clase principal de la Base de Datos Room (ORM sobre SQLite).
 * 
 * Explicación de Anotaciones y Patrones:
 * - @Database: Registra las entidades que formarán las tablas del esquema SQLite (SubjectEntity, ExamEntity, AssignmentEntity, ClassEntity),
 *   especifica la versión de la BD (version = 1) y deshabilita la exportación de esquemas (exportSchema = false).
 * - Patrón Singleton thread-safe: Garantiza que solo exista una única instancia activa de AppDatabase en toda la aplicación,
 *   evitando el alto costo de recrear la conexión a la base de datos de SQLite.
 * - 'volatile': Asegura que los cambios en la variable INSTANCE sean inmediatamente visibles para todos los hilos.
 * - 'synchronized': Previene condiciones de carrera (race conditions) durante la inicialización concurrente.
 */
@Database(entities = {SubjectEntity.class, ExamEntity.class, AssignmentEntity.class, ClassEntity.class}, version = 1, exportSchema = false)
public abstract class AppDatabase extends RoomDatabase {

    // Instancia única (Singleton) marcada como volatile para asegurar la visibilidad entre hilos.
    private static volatile AppDatabase INSTANCE;
    // Nombre del archivo de base de datos SQLite persistido en el dispositivo.
    private static final String DATABASE_NAME = "classly_db";

    // Métodos abstractos que exponen los DAOs (Data Access Objects) para la manipulación de datos.
    public abstract SubjectDao subjectDao();
    public abstract ExamDao examDao();
    public abstract AssignmentDao assignmentDao();
    public abstract ClassDao classDao();

    /**
     * Obtiene la instancia Singleton de AppDatabase, creándola si aún no existe.
     *
     * @param context Contexto de la aplicación.
     * @return Instancia única de AppDatabase.
     */
    public static AppDatabase getInstance(Context context) {
        if (INSTANCE == null) {
            // Bloque sincronizado para evitar que múltiples hilos creen instancias duplicadas.
            synchronized (AppDatabase.class) {
                if (INSTANCE == null) {
                    INSTANCE = Room.databaseBuilder(context.getApplicationContext(),
                            AppDatabase.class, DATABASE_NAME)
                            // Recrea la base de datos si las migraciones cambian sin un objeto de migración explícito.
                            .fallbackToDestructiveMigration()
                            .build();
                }
            }
        }
        return INSTANCE;
    }
}
