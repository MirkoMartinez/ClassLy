package com.example.classly.ui.viewmodels;

import android.util.Log;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import com.example.classly.data.models.ClassInfo;
import com.example.classly.data.repository.DataRepository;
import java.util.List;

/**
 * ViewModel encargado de la lógica de negocio y el estado del horario de clases.
 * 
 * Conceptos Demostrados:
 * - Hereda de BaseViewModel, aprovechando el ExecutorService para procesamiento asincrónico fuera del Hilo Principal.
 * - postValue(): Se utiliza dentro de hilos secundarios (background thread) para enviar actualizaciones seguras a LiveData hacia el Main Thread.
 * - setValue(): Se ejecuta directamente en el Hilo Principal para modificar LiveData.
 * - Auditoría con Logcat (Log.d, Log.i, Log.e) y gestión resiliente de excepciones mediante try/catch.
 */
public class ScheduleViewModel extends BaseViewModel {

    // Etiqueta para filtrado de registros de auditoría en Logcat
    private static final String TAG = "ClassLyDebug";

    // LiveData mutable para almacenar la lista de clases del día seleccionado
    private final MutableLiveData<List<ClassInfo>> classesLiveData = new MutableLiveData<>();
    // Guarda el índice del día seleccionado (0 = Lunes, 1 = Martes, etc.)
    private int currentDayIndex = 0;

    /**
     * Carga de forma asincrónica las clases pertenecientes al día indicado.
     *
     * @param dayIndex Índice del día de la semana.
     */
    public void loadClassesForDay(int dayIndex) {
        this.currentDayIndex = dayIndex;
        // Establecer estado de carga en el Hilo Principal
        uiStateLiveData.setValue(UiState.LOADING);
        Log.d(TAG, "ScheduleViewModel: Cargando clases para el día index " + dayIndex + " en hilo secundario.");

        // Ejecución en segundo plano mediante el pool de hilos de BaseViewModel
        executorService.execute(() -> {
            try {
                Thread.sleep(150); // Simulación de tiempo de respuesta de E/S fluida
                List<ClassInfo> classes = DataRepository.getInstance().getClassesByDay(dayIndex);
                
                // Publicar resultados desde el hilo secundario al Hilo Principal usando postValue()
                classesLiveData.postValue(classes);
                uiStateLiveData.postValue(UiState.SUCCESS);
                Log.i(TAG, "ScheduleViewModel: Clases cargadas exitosamente (" + classes.size() + " elementos).");
            } catch (Exception e) {
                Log.e(TAG, "ScheduleViewModel: Error cargando clases", e);
                uiStateLiveData.postValue(UiState.ERROR);
                errorMessageLiveData.postValue(e.getMessage());
            }
        });
    }

    /**
     * Retorna el LiveData público de solo lectura con las clases del día actual.
     */
    public LiveData<List<ClassInfo>> getClasses() {
        return classesLiveData;
    }

    /**
     * Agrega una nueva clase en segundo plano y recarga el listado.
     *
     * @param classInfo Objeto ClassInfo a agregar.
     */
    public void addClass(ClassInfo classInfo) {
        uiStateLiveData.setValue(UiState.LOADING);
        Log.d(TAG, "ScheduleViewModel: Añadiendo clase " + classInfo.getSubject());

        executorService.execute(() -> {
            try {
                DataRepository.getInstance().addClass(classInfo);
                loadClassesForDay(currentDayIndex);
                Log.i(TAG, "ScheduleViewModel: Clase añadida con éxito.");
            } catch (Exception e) {
                Log.e(TAG, "ScheduleViewModel: Error al añadir clase", e);
                uiStateLiveData.postValue(UiState.ERROR);
                errorMessageLiveData.postValue(e.getMessage());
            }
        });
    }

    /**
     * Actualiza una clase en segundo plano y notifica a los observadores.
     *
     * @param classInfo Objeto ClassInfo modificado.
     */
    public void updateClass(ClassInfo classInfo) {
        uiStateLiveData.setValue(UiState.LOADING);
        Log.d(TAG, "ScheduleViewModel: Actualizando clase ID " + classInfo.getId());

        executorService.execute(() -> {
            try {
                DataRepository.getInstance().updateClass(classInfo);
                loadClassesForDay(currentDayIndex);
                Log.i(TAG, "ScheduleViewModel: Clase actualizada con éxito.");
            } catch (Exception e) {
                Log.e(TAG, "ScheduleViewModel: Error al actualizar clase", e);
                uiStateLiveData.postValue(UiState.ERROR);
                errorMessageLiveData.postValue(e.getMessage());
            }
        });
    }

    /**
     * Elimina una clase de forma asincrónica basándose en su ID.
     *
     * @param id Clave primaria de la clase.
     */
    public void deleteClass(String id) {
        uiStateLiveData.setValue(UiState.LOADING);
        Log.d(TAG, "ScheduleViewModel: Eliminando clase ID " + id);

        executorService.execute(() -> {
            try {
                DataRepository.getInstance().deleteClass(id);
                loadClassesForDay(currentDayIndex);
                Log.i(TAG, "ScheduleViewModel: Clase eliminada con éxito.");
            } catch (Exception e) {
                Log.e(TAG, "ScheduleViewModel: Error al eliminar clase", e);
                uiStateLiveData.postValue(UiState.ERROR);
                errorMessageLiveData.postValue(e.getMessage());
            }
        });
    }
}
