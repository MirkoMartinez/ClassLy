package com.example.classly.ui.viewmodels;

import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModel;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

/**
 * ViewModel base abstracto que establece la arquitectura multihilo y el manejo de estados de la UI.
 * 
 * Conceptos clave de Arquitectura Android (MVVM):
 * 1. ViewModel (androidx.lifecycle.ViewModel): Sobrevive a los cambios de configuración del dispositivo (como la rotación de pantalla),
 *    manteniendo los datos intactos sin necesidad de reconsultar la base de datos.
 * 2. ExecutorService (Multihilo): Provee un pool fijo de 4 hilos secundarios (background thread pool)
 *    para desligar tareas I/O intensivas del Hilo Principal (Main Thread/UI Thread), evitando congelamientos (ANR).
 * 3. LiveData / MutableLiveData: Patrón Observador (Observer). La vista (Fragment) observa LiveData sin modificarlo directamente.
 * 4. UiState Enum: Provee una máquina de estados limpia para indicar estado de CARGA (LOADING), ÉXITO (SUCCESS) o ERROR.
 * 5. Liberación de Recursos (onCleared): Al destruirse el ViewModel, se apaga el ExecutorService (shutdown) para prevenir fugas de memoria.
 */
public abstract class BaseViewModel extends ViewModel {

    // ExecutorService con pool fijo de 4 hilos para procesar tareas asincrónicas en segundo plano
    protected final ExecutorService executorService = Executors.newFixedThreadPool(4);

    // LiveData mutable interno para comunicar el estado de la UI (LOADING, SUCCESS, ERROR)
    protected final MutableLiveData<UiState> uiStateLiveData = new MutableLiveData<>(UiState.SUCCESS);

    // LiveData mutable interno para transmitir mensajes de error hacia la vista
    protected final MutableLiveData<String> errorMessageLiveData = new MutableLiveData<>();

    /**
     * Expone el estado actual de la interfaz de usuario como LiveData de solo lectura.
     * @return LiveData observable de UiState.
     */
    public LiveData<UiState> getUiState() {
        return uiStateLiveData;
    }

    /**
     * Expone los mensajes de error como LiveData de solo lectura para la vista.
     * @return LiveData observable con el mensaje de error.
     */
    public LiveData<String> getErrorMessage() {
        return errorMessageLiveData;
    }

    /**
     * Se invoca automáticamente cuando el ViewModel ya no está en uso y se destruye definitivamente.
     * Es crucial para cerrar hilos en segundo plano y liberar recursos del sistema.
     */
    @Override
    protected void onCleared() {
        super.onCleared();
        // Liberar el pool de hilos para evitar leaks de memoria cuando el ViewModel desaparece
        if (executorService != null && !executorService.isShutdown()) {
            executorService.shutdown();
        }
    }
}
