package com.example.classly.data.remote;

import retrofit2.Retrofit;
import retrofit2.converter.gson.GsonConverterFactory;

/**
 * Cliente Singleton para la configuración y provisión centralizada de la instancia de Retrofit.
 * 
 * Explicación de Arquitectura:
 * - Implementa el patrón Singleton para reutilizar la misma instancia de Retrofit y el cliente HTTP underlying,
 *   optimizando el uso de sockets, memoria y conexiones de red en la aplicación.
 * - Configura la URL base de la API REST (BASE_URL) y el convertidor Gson (GsonConverterFactory)
 *   para transformar automáticamente las respuestas JSON en objetos de Java.
 */
public class RetrofitClient {

    // URL base para el consumo de servicios web JSON Placeholder de prueba.
    private static final String BASE_URL = "https://jsonplaceholder.typicode.com/";
    // Instancia estática única de Retrofit.
    private static Retrofit retrofit;

    /**
     * Retorna la instancia Singleton del servicio de API (ApiService).
     *
     * @return Instancia activa de ApiService lista para realizar peticiones de red.
     */
    public static ApiService getApiService() {
        if (retrofit == null) {
            // Construcción del cliente Retrofit mediante el patrón Builder
            retrofit = new Retrofit.Builder()
                    .baseUrl(BASE_URL) // Asignación de la URL base
                    .addConverterFactory(GsonConverterFactory.create()) // Conversor automático de JSON a Java
                    .build();
        }
        return retrofit.create(ApiService.class);
    }
}
