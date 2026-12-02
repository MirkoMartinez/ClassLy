package com.example.classly.data.repository;

import android.content.Context;
import android.util.Log;
import com.example.classly.data.local.room.AppDatabase;
import com.example.classly.data.local.room.entities.AssignmentEntity;
import com.example.classly.data.local.room.entities.ClassEntity;
import com.example.classly.data.local.room.entities.ExamEntity;
import com.example.classly.data.local.room.entities.SubjectEntity;
import com.example.classly.data.models.AssignmentInfo;
import com.example.classly.data.models.ClassInfo;
import com.example.classly.data.models.ExamInfo;
import com.example.classly.data.models.SubjectInfo;
import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

/**
 * Repositorio Central de Datos de la aplicación ClassLy.
 * 
 * Conceptos de Arquitectura y Patrones de Diseño:
 * 1. Patrón Singleton: Garantiza un único punto de acceso global y centralizado a todos los datos de la app.
 * 2. Patrón Repository: Abstrae el origen de los datos (ya sea la base de datos local Room/SQLite o listas en memoria),
 *    proporcionando una API limpia e uniforme a los ViewModels sin acoplarlos a los detalles de almacenamiento.
 * 3. Manejo de Hilos (Multi-threading): Ejecuta las operaciones de siembra e inicialización en hilos secundarios (new Thread)
 *    para evitar el bloqueo del Hilo Principal de Interfaz de Usuario (UI Main Thread).
 * 4. Resiliencia y Logcat: Incorpora bloques try/catch detallados con registros de depuración (Log.d, Log.i, Log.e).
 */
public class DataRepository {

    // Etiqueta para filtrado de registros de auditoría en Logcat
    private static final String TAG = "ClassLyDebug";
    // Instancia única (Singleton) del repositorio
    private static DataRepository instance;

    // Referencia a la base de datos local SQLite mediante el ORM Room
    private AppDatabase database;
    // Flag booleano que indica si Room ha sido inicializado correctamente
    private boolean useRoom = false;

    // Listas de respaldo en memoria principal para acceso inmediato y fallback offline
    private final List<ClassInfo> memoryClasses = new ArrayList<>();
    private final List<ExamInfo> memoryExams = new ArrayList<>();
    private final List<SubjectInfo> memorySubjects = new ArrayList<>();
    private final List<AssignmentInfo> memoryAssignments = new ArrayList<>();

    /**
     * Constructor privado para impedir la instanciación directa externa (Patrón Singleton).
     * Inicializa el conjunto de datos de prueba (dummy data).
     */
    private DataRepository() {
        initDummyData();
    }

    /**
     * Obtiene la instancia única Singleton de DataRepository de forma thread-safe (sincronizada).
     *
     * @return Instancia activa de DataRepository.
     */
    public static synchronized DataRepository getInstance() {
        if (instance == null) {
            instance = new DataRepository();
        }
        return instance;
    }

    /**
     * Inicializa la base de datos Room (SQLite ORM) utilizando el Contexto de la aplicación.
     * Si Room falla al cargarse, el repositorio continúa operando de forma transparente con la memoria.
     *
     * @param context Contexto de Android para construir la base de datos.
     */
    public static void init(Context context) {
        getInstance();
        if (!instance.useRoom && context != null) {
            try {
                // Obtención de la instancia Singleton de AppDatabase
                instance.database = AppDatabase.getInstance(context);
                instance.useRoom = true;
                // Siembra de datos iniciales en la base de datos en segundo plano
                instance.seedInitialDataIfNeeded();
                Log.i(TAG, "DataRepository: Base de datos Room (SQLite ORM) inicializada correctamente.");
            } catch (Exception e) {
                Log.e(TAG, "DataRepository: Error al inicializar Room Database", e);
            }
        }
    }

    /**
     * Carga datos iniciales ficticios (dummy data) en las listas en memoria.
     */
    private void initDummyData() {
        // Clases y horarios académicos iniciales
        memoryClasses.add(new ClassInfo("Matemáticas II", "08:00 - 10:00", "Aula 302", "Dr. García", 0));
        memoryClasses.add(new ClassInfo("Programación", "10:00 - 12:00", "Lab 1", "Ing. Pérez", 0));
        memoryClasses.add(new ClassInfo("Física I", "09:00 - 11:00", "Aula 201", "Lic. Blanco", 1));
        memoryClasses.add(new ClassInfo("Matemáticas II", "08:00 - 10:00", "Aula 302", "Dr. García", 2));
        memoryClasses.add(new ClassInfo("Sistemas", "14:00 - 16:00", "Aula 105", "Dra. Torres", 2));
        memoryClasses.add(new ClassInfo("Programación", "10:00 - 12:00", "Lab 1", "Ing. Pérez", 3));
        memoryClasses.add(new ClassInfo("Física I", "09:00 - 11:00", "Aula 201", "Lic. Blanco", 4));
        memoryClasses.add(new ClassInfo("Sistemas", "11:00 - 13:00", "Aula 105", "Dra. Torres", 4));

        // Exámenes iniciales
        memoryExams.add(new ExamInfo("Física I", "2026-09-25", "Parcial", "Termodinámica"));
        memoryExams.add(new ExamInfo("Matemáticas II", "2026-10-02", "Parcial", "Integrales Multiples"));
        memoryExams.add(new ExamInfo("Programación", "2026-10-10", "Final", "Estructuras de Datos"));

        // Asignaturas o materias iniciales
        memorySubjects.add(new SubjectInfo("Matemáticas II", 80, 8.5, true, 8.0));
        memorySubjects.add(new SubjectInfo("Física I", 64, 7.2, false, 0.0));
        memorySubjects.add(new SubjectInfo("Programación", 96, 9.0, true, 7.0));
        memorySubjects.add(new SubjectInfo("Sistemas", 64, 8.0, false, 0.0));

        // Trabajos prácticos iniciales
        memoryAssignments.add(new AssignmentInfo("Programación", "2026-09-28", "TP 1: Estructuras", "Implementar árboles binarios"));
        memoryAssignments.add(new AssignmentInfo("Física I", "2026-10-05", "Informe de Laboratorio", "Práctica de péndulo"));
    }

    /**
     * Siembra los datos de prueba iniciales en la base de datos SQLite con Room si está vacía.
     * Esta tarea se ejecuta expresamente en un hilo secundario (Thread) para no bloquear la UI.
     */
    private void seedInitialDataIfNeeded() {
        if (!useRoom || database == null) return;
        new Thread(() -> {
            try {
                // Verificar si la base de datos está vacía antes de insertar
                if (database.subjectDao().getAllSubjects().isEmpty()) {
                    for (SubjectInfo s : memorySubjects) {
                        database.subjectDao().insertSubject(new SubjectEntity(s.getId(), s.getName(), s.getHours(), s.getAverageGrade(), s.isPromotional(), s.getPromotionGrade(), s.getPartialsCount()));
                    }
                    for (ExamInfo e : memoryExams) {
                        database.examDao().insertExam(new ExamEntity(e.getId(), e.getSubject(), e.getDate(), e.getType(), e.getTopic(), e.getGrade()));
                    }
                    for (AssignmentInfo a : memoryAssignments) {
                        database.assignmentDao().insertAssignment(new AssignmentEntity(a.getId(), a.getSubject(), a.getDate(), a.getTitle(), a.getDescription(), a.isSubmitted(), a.getGrade()));
                    }
                    for (ClassInfo c : memoryClasses) {
                        database.classDao().insertClass(new ClassEntity(c.getId(), c.getSubject(), c.getTime(), c.getRoom(), c.getProfessor(), c.getDayIndex()));
                    }
                    Log.i(TAG, "DataRepository: Datos iniciales sembrados en SQLite con Room.");
                }
            } catch (Exception e) {
                Log.e(TAG, "DataRepository: Error al sembrar datos iniciales en Room", e);
            }
        }).start();
    }

    // ==========================================
    // OPERACIONES CRUD: CLASES Y HORARIOS
    // ==========================================

    /**
     * Obtiene las clases filtradas por el día de la semana.
     * Intenta consultar Room en primera instancia; si falla, filtra la lista en memoria.
     *
     * @param dayIndex Día de la semana (0 a 4).
     * @return Lista de clases del día.
     */
    public List<ClassInfo> getClassesByDay(int dayIndex) {
        try {
            if (useRoom && database != null) {
                List<ClassEntity> entities = database.classDao().getClassesByDay(dayIndex);
                List<ClassInfo> list = new ArrayList<>();
                for (ClassEntity ce : entities) {
                    list.add(new ClassInfo(ce.getSubject(), ce.getTime(), ce.getRoom(), ce.getProfessor(), ce.getDayIndex()));
                }
                return list;
            }
        } catch (Exception e) {
            Log.e(TAG, "DataRepository: Error al obtener clases de Room por día", e);
        }
        return memoryClasses.stream().filter(c -> c.getDayIndex() == dayIndex).collect(Collectors.toList());
    }

    /**
     * Agrega una nueva clase tanto a la memoria como a SQLite vía Room.
     * @param classInfo Objeto ClassInfo a agregar.
     */
    public void addClass(ClassInfo classInfo) {
        try {
            memoryClasses.add(classInfo);
            if (useRoom && database != null) {
                database.classDao().insertClass(new ClassEntity(classInfo.getId(), classInfo.getSubject(), classInfo.getTime(), classInfo.getRoom(), classInfo.getProfessor(), classInfo.getDayIndex()));
            }
            Log.d(TAG, "DataRepository: Clase añadida -> " + classInfo.getSubject());
        } catch (Exception e) {
            Log.e(TAG, "DataRepository: Error al añadir clase", e);
        }
    }

    /**
     * Actualiza los datos de una clase existente por su ID.
     * @param updatedClass Objeto ClassInfo con la información actualizada.
     */
    public void updateClass(ClassInfo updatedClass) {
        try {
            for (int i = 0; i < memoryClasses.size(); i++) {
                if (memoryClasses.get(i).getId().equals(updatedClass.getId())) {
                    memoryClasses.set(i, updatedClass);
                    break;
                }
            }
            if (useRoom && database != null) {
                database.classDao().updateClass(new ClassEntity(updatedClass.getId(), updatedClass.getSubject(), updatedClass.getTime(), updatedClass.getRoom(), updatedClass.getProfessor(), updatedClass.getDayIndex()));
            }
            Log.d(TAG, "DataRepository: Clase actualizada -> " + updatedClass.getSubject());
        } catch (Exception e) {
            Log.e(TAG, "DataRepository: Error al actualizar clase", e);
        }
    }

    /**
     * Elimina una clase de la base de datos y de la memoria por su ID.
     * @param id Clave primaria de la clase.
     */
    public void deleteClass(String id) {
        try {
            memoryClasses.removeIf(c -> c.getId().equals(id));
            if (useRoom && database != null) {
                database.classDao().deleteClassById(id);
            }
            Log.d(TAG, "DataRepository: Clase eliminada ID -> " + id);
        } catch (Exception e) {
            Log.e(TAG, "DataRepository: Error al eliminar clase", e);
        }
    }

    // ==========================================
    // OPERACIONES CRUD: EXÁMENES Y EVALUACIONES
    // ==========================================

    /**
     * Obtiene la lista completa de exámenes.
     * @return Lista de ExamInfo.
     */
    public List<ExamInfo> getExams() {
        try {
            if (useRoom && database != null) {
                List<ExamEntity> entities = database.examDao().getAllExams();
                List<ExamInfo> list = new ArrayList<>();
                for (ExamEntity ee : entities) {
                    list.add(new ExamInfo(ee.getSubject(), ee.getDate(), ee.getType(), ee.getTopic(), ee.getGrade()));
                }
                return list;
            }
        } catch (Exception e) {
            Log.e(TAG, "DataRepository: Error al obtener exámenes de Room", e);
        }
        return new ArrayList<>(memoryExams);
    }

    /**
     * Guarda un nuevo examen en el repositorio.
     * @param examInfo Objeto ExamInfo.
     */
    public void addExam(ExamInfo examInfo) {
        try {
            memoryExams.add(examInfo);
            if (useRoom && database != null) {
                database.examDao().insertExam(new ExamEntity(examInfo.getId(), examInfo.getSubject(), examInfo.getDate(), examInfo.getType(), examInfo.getTopic(), examInfo.getGrade()));
            }
            Log.d(TAG, "DataRepository: Examen añadido -> " + examInfo.getSubject());
        } catch (Exception e) {
            Log.e(TAG, "DataRepository: Error al añadir examen", e);
        }
    }

    /**
     * Actualiza la información de un examen existente.
     * @param updatedExam Examen modificado.
     */
    public void updateExam(ExamInfo updatedExam) {
        try {
            for (int i = 0; i < memoryExams.size(); i++) {
                if (memoryExams.get(i).getId().equals(updatedExam.getId())) {
                    memoryExams.set(i, updatedExam);
                    break;
                }
            }
            if (useRoom && database != null) {
                database.examDao().updateExam(new ExamEntity(updatedExam.getId(), updatedExam.getSubject(), updatedExam.getDate(), updatedExam.getType(), updatedExam.getTopic(), updatedExam.getGrade()));
            }
            Log.d(TAG, "DataRepository: Examen actualizado -> " + updatedExam.getSubject());
        } catch (Exception e) {
            Log.e(TAG, "DataRepository: Error al actualizar examen", e);
        }
    }

    /**
     * Elimina un examen por su ID.
     * @param id Clave primaria del examen.
     */
    public void deleteExam(String id) {
        try {
            memoryExams.removeIf(e -> e.getId().equals(id));
            if (useRoom && database != null) {
                database.examDao().deleteExamById(id);
            }
            Log.d(TAG, "DataRepository: Examen eliminado ID -> " + id);
        } catch (Exception e) {
            Log.e(TAG, "DataRepository: Error al eliminar examen", e);
        }
    }

    // ==========================================
    // OPERACIONES CRUD: ASIGNATURAS / MATERIAS
    // ==========================================

    /**
     * Obtiene todas las asignaturas.
     * @return Lista de SubjectInfo.
     */
    public List<SubjectInfo> getSubjects() {
        try {
            if (useRoom && database != null) {
                List<SubjectEntity> entities = database.subjectDao().getAllSubjects();
                List<SubjectInfo> list = new ArrayList<>();
                for (SubjectEntity se : entities) {
                    list.add(new SubjectInfo(se.getName(), se.getHours(), se.getAverageGrade(), se.isPromotional(), se.getPromotionGrade(), se.getPartialsCount()));
                }
                return list;
            }
        } catch (Exception e) {
            Log.e(TAG, "DataRepository: Error al obtener asignaturas de Room", e);
        }
        return new ArrayList<>(memorySubjects);
    }

    /**
     * Agrega una nueva materia a la base de datos y memoria.
     * @param subjectInfo Asignatura a guardar.
     */
    public void addSubject(SubjectInfo subjectInfo) {
        try {
            memorySubjects.add(subjectInfo);
            if (useRoom && database != null) {
                database.subjectDao().insertSubject(new SubjectEntity(subjectInfo.getId(), subjectInfo.getName(), subjectInfo.getHours(), subjectInfo.getAverageGrade(), subjectInfo.isPromotional(), subjectInfo.getPromotionGrade(), subjectInfo.getPartialsCount()));
            }
            Log.d(TAG, "DataRepository: Asignatura añadida -> " + subjectInfo.getName());
        } catch (Exception e) {
            Log.e(TAG, "DataRepository: Error al añadir asignatura", e);
        }
    }

    /**
     * Actualiza los datos de una materia guardada.
     * @param updatedSubject Materia modificada.
     */
    public void updateSubject(SubjectInfo updatedSubject) {
        try {
            for (int i = 0; i < memorySubjects.size(); i++) {
                if (memorySubjects.get(i).getId().equals(updatedSubject.getId())) {
                    memorySubjects.set(i, updatedSubject);
                    break;
                }
            }
            if (useRoom && database != null) {
                database.subjectDao().updateSubject(new SubjectEntity(updatedSubject.getId(), updatedSubject.getName(), updatedSubject.getHours(), updatedSubject.getAverageGrade(), updatedSubject.isPromotional(), updatedSubject.getPromotionGrade(), updatedSubject.getPartialsCount()));
            }
            Log.d(TAG, "DataRepository: Asignatura actualizada -> " + updatedSubject.getName());
        } catch (Exception e) {
            Log.e(TAG, "DataRepository: Error al actualizar asignatura", e);
        }
    }

    /**
     * Elimina una materia por su ID.
     * @param id Clave primaria de la asignatura.
     */
    public void deleteSubject(String id) {
        try {
            memorySubjects.removeIf(s -> s.getId().equals(id));
            if (useRoom && database != null) {
                database.subjectDao().deleteSubjectById(id);
            }
            Log.d(TAG, "DataRepository: Asignatura eliminada ID -> " + id);
        } catch (Exception e) {
            Log.e(TAG, "DataRepository: Error al eliminar asignatura", e);
        }
    }

    // ==========================================
    // OPERACIONES CRUD: TRABAJOS PRÁCTICOS (TPs)
    // ==========================================

    /**
     * Recupera todos los trabajos prácticos.
     * @return Lista de AssignmentInfo.
     */
    public List<AssignmentInfo> getAssignments() {
        try {
            if (useRoom && database != null) {
                List<AssignmentEntity> entities = database.assignmentDao().getAllAssignments();
                List<AssignmentInfo> list = new ArrayList<>();
                for (AssignmentEntity ae : entities) {
                    list.add(new AssignmentInfo(ae.getSubject(), ae.getDate(), ae.getTitle(), ae.getDescription()));
                }
                return list;
            }
        } catch (Exception e) {
            Log.e(TAG, "DataRepository: Error al obtener TPs de Room", e);
        }
        return new ArrayList<>(memoryAssignments);
    }

    /**
     * Agrega un trabajo práctico.
     * @param assignmentInfo Trabajo práctico a guardar.
     */
    public void addAssignment(AssignmentInfo assignmentInfo) {
        try {
            memoryAssignments.add(assignmentInfo);
            if (useRoom && database != null) {
                database.assignmentDao().insertAssignment(new AssignmentEntity(assignmentInfo.getId(), assignmentInfo.getSubject(), assignmentInfo.getDate(), assignmentInfo.getTitle(), assignmentInfo.getDescription(), assignmentInfo.isSubmitted(), assignmentInfo.getGrade()));
            }
            Log.d(TAG, "DataRepository: TP añadido -> " + assignmentInfo.getTitle());
        } catch (Exception e) {
            Log.e(TAG, "DataRepository: Error al añadir TP", e);
        }
    }

    /**
     * Actualiza un trabajo práctico existente.
     * @param updatedAssignment Trabajo práctico modificado.
     */
    public void updateAssignment(AssignmentInfo updatedAssignment) {
        try {
            for (int i = 0; i < memoryAssignments.size(); i++) {
                if (memoryAssignments.get(i).getId().equals(updatedAssignment.getId())) {
                    memoryAssignments.set(i, updatedAssignment);
                    break;
                }
            }
            if (useRoom && database != null) {
                database.assignmentDao().updateAssignment(new AssignmentEntity(updatedAssignment.getId(), updatedAssignment.getSubject(), updatedAssignment.getDate(), updatedAssignment.getTitle(), updatedAssignment.getDescription(), updatedAssignment.isSubmitted(), updatedAssignment.getGrade()));
            }
            Log.d(TAG, "DataRepository: TP actualizado -> " + updatedAssignment.getTitle());
        } catch (Exception e) {
            Log.e(TAG, "DataRepository: Error al actualizar TP", e);
        }
    }

    /**
     * Elimina un trabajo práctico por su ID.
     * @param id Clave de la tarea.
     */
    public void deleteAssignment(String id) {
        try {
            memoryAssignments.removeIf(a -> a.getId().equals(id));
            if (useRoom && database != null) {
                database.assignmentDao().deleteAssignmentById(id);
            }
            Log.d(TAG, "DataRepository: TP eliminado ID -> " + id);
        } catch (Exception e) {
            Log.e(TAG, "DataRepository: Error al eliminar TP", e);
        }
    }
}
