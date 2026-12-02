package com.example.classly.data.local;

import android.content.Context;
import android.content.SharedPreferences;

/**
 * Utilidad de persistencia ligera basada en Android SharedPreferences.
 * 
 * Utilidad:
 * Permite almacenar pares clave-valor (Key-Value) de manera síncrona/asíncrona en un archivo XML privado del sistema.
 * Es ideal para guardar preferencias de usuario, estados de sesión (tokens) y configuraciones visuales (modo oscuro),
 * cumpliendo con los requisitos obligatorios de persistencia local en Android.
 */
public class UserPreferencesHelper {

    // Nombre del archivo XML de SharedPreferences guardado internamente en el dispositivo.
    private static final String PREF_NAME = "ClassLyUserPrefs";
    // Claves (Keys) de almacenamiento
    private static final String KEY_USER_NAME = "user_name";
    private static final String KEY_DARK_MODE = "dark_mode_enabled";
    private static final String KEY_SESSION_TOKEN = "session_token";

    // Instancia privada de SharedPreferences
    private final SharedPreferences sharedPreferences;

    /**
     * Constructor de la clase helper.
     * Obtiene la instancia de SharedPreferences en modo privado (Context.MODE_PRIVATE)
     * garantizando que solo la propia aplicación pueda leer/escribir estos datos.
     *
     * @param context Contexto de la aplicación.
     */
    public UserPreferencesHelper(Context context) {
        this.sharedPreferences = context.getApplicationContext().getSharedPreferences(PREF_NAME, Context.MODE_PRIVATE);
    }

    /**
     * Guarda el nombre del usuario o estudiante en SharedPreferences de forma asincrónica (.apply()).
     * @param name Nombre del usuario a guardar.
     */
    public void saveUserName(String name) {
        sharedPreferences.edit().putString(KEY_USER_NAME, name).apply();
    }

    /**
     * Recupera el nombre del usuario guardado.
     * @return El nombre almacenado o "Estudiante" como valor por defecto si no existe.
     */
    public String getUserName() {
        return sharedPreferences.getString(KEY_USER_NAME, "Estudiante");
    }

    /**
     * Guarda la preferencia del modo oscuro.
     * @param enabled True si el modo oscuro está activo, false en caso contrario.
     */
    public void setDarkModeEnabled(boolean enabled) {
        sharedPreferences.edit().putBoolean(KEY_DARK_MODE, enabled).apply();
    }

    /**
     * Obtiene el estado del modo oscuro.
     * @return True si está activado, false por defecto.
     */
    public boolean isDarkModeEnabled() {
        return sharedPreferences.getBoolean(KEY_DARK_MODE, false);
    }

    /**
     * Almacena el token de sesión generado durante el inicio de sesión.
     * @param token String identificador de la sesión activa.
     */
    public void saveSessionToken(String token) {
        sharedPreferences.edit().putString(KEY_SESSION_TOKEN, token).apply();
    }

    /**
     * Recupera el token de sesión actual.
     * @return Token de sesión o String vacío si no hay sesión iniciada.
     */
    public String getSessionToken() {
        return sharedPreferences.getString(KEY_SESSION_TOKEN, "");
    }

    /**
     * Elimina todos los datos guardados en SharedPreferences (cierre de sesión).
     */
    public void clearSession() {
        sharedPreferences.edit().clear().apply();
    }
}
