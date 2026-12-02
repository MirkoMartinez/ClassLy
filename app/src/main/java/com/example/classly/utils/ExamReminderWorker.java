package com.example.classly.utils;

import android.content.Context;
import androidx.annotation.NonNull;
import androidx.core.app.NotificationCompat;
import androidx.core.app.NotificationManagerCompat;
import androidx.work.Worker;
import androidx.work.WorkerParameters;
import com.example.classly.R;

/**
 * Tarea programada en segundo plano utilizando Android Jetpack WorkManager.
 * 
 * Conceptos clave:
 * 1. WorkManager: Garantiza la ejecución diferida y confiable de tareas en segundo plano incluso si la app se cierra o el dispositivo se reinicia.
 * 2. Worker / doWork(): Método sobreescrito que se ejecuta de forma asincrónica fuera del Hilo Principal.
 * 3. Captura de Excepciones: Envuelve la llamada a notify() en un bloque try/catch (SecurityException)
 *    para manejar de forma segura la falta de permisos POST_NOTIFICATIONS en Android 13+.
 */
public class ExamReminderWorker extends Worker {

    /**
     * Constructor requerido por el framework de WorkManager.
     */
    public ExamReminderWorker(@NonNull Context context, @NonNull WorkerParameters workerParams) {
        super(context, workerParams);
    }

    /**
     * Método principal donde se ejecuta el trabajo en segundo plano.
     * @return Result.success() indicando finalización exitosa.
     */
    @NonNull
    @Override
    public Result doWork() {
        // Recuperar parámetros de entrada pasados al Worker mediante Data
        String examName = getInputData().getString("exam_name");
        if (examName == null) examName = getApplicationContext().getString(R.string.default_exam_name);

        // Mostrar la notificación push local
        showNotification(examName);
        return Result.success();
    }

    /**
     * Construye y emite la notificación local utilizando NotificationCompat.Builder.
     *
     * @param examName Nombre de la asignatura o examen a recordar.
     */
    private void showNotification(String examName) {
        NotificationCompat.Builder builder = new NotificationCompat.Builder(getApplicationContext(), NotificationHelper.CHANNEL_ID)
                .setSmallIcon(android.R.drawable.ic_dialog_info)
                .setContentTitle(getApplicationContext().getString(R.string.notification_title))
                .setContentText(getApplicationContext().getString(R.string.notification_content, examName))
                .setPriority(NotificationCompat.PRIORITY_DEFAULT)
                .setAutoCancel(true);

        NotificationManagerCompat notificationManager = NotificationManagerCompat.from(getApplicationContext());
        try {
            notificationManager.notify((int) System.currentTimeMillis(), builder.build());
        } catch (SecurityException e) {
            // Captura silenciosa de la excepción si no se han concedido permisos de notificación en Android 13+
        }
    }
}
