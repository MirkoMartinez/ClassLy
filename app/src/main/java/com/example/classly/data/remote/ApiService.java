package com.example.classly.data.remote;

import retrofit2.Call;
import retrofit2.http.GET;

/**
 * Interfaz Retrofit para la declaración de servicios web y APIs REST externas.
 * 
 * Explicación de Anotaciones Retrofit:
 * - @GET("posts/1"): Anotación que mapea una solicitud HTTP GET hacia el endpoint relativo "posts/1".
 * - Retrofit convierte esta interfaz en código ejecutable en tiempo de ejecución, gestionando llamadas asíncronas
 *   y la serialización/deserialización de JSON mediante convertidores como GsonConverterFactory.
 */
public interface ApiService {

    /**
     * Realiza una petición HTTP GET de prueba hacia el servidor remoto.
     * @return Un objeto de llamada Retrofit (Call<Object>) genérico que puede ser ejecutado.
     */
    @GET("posts/1")
    Call<Object> getSampleData();
}
