package com.example.classly.ui.viewmodels;

/**
 * Enumeración que representa la máquina de estados de la Interfaz de Usuario (UI State Machine).
 * 
 * Permite gestionar de manera uniforme y declarativa el ciclo de vida de la presentación visual:
 * - LOADING: Se está ejecutando una operación asincrónica en segundo plano (ej. mostrando un ProgressBar).
 * - SUCCESS: La operación finalizó con éxito y los datos están listos para ser renderizados.
 * - ERROR: Ocurrió una excepción o fallo de red/persistencia (ej. mostrando un mensaje de error o Toast).
 */
public enum UiState {
    LOADING,
    SUCCESS,
    ERROR
}
