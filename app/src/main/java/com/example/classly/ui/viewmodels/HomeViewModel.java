package com.example.classly.ui.viewmodels;

import android.content.Context;
import android.util.Log;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import com.example.classly.data.local.UserPreferencesHelper;
import com.example.classly.data.models.ClassInfo;
import com.example.classly.data.models.ExamInfo;
import com.example.classly.data.remote.RetrofitClient;
import com.example.classly.data.repository.DataRepository;
import com.example.classly.utils.NetworkUtils;
import java.util.List;
import retrofit2.Response;

/**
 * ViewModel para el HomeFragment. Hereda de BaseViewModel aplicando asincronismo con ExecutorService
 * y máquina de estados (UiState). Integra SharedPreferences (UserPreferencesHelper), Retrofit (ApiService)
 * y gestión de conectividad (NetworkUtils).
 */
public class HomeViewModel extends BaseViewModel {
    private static final String TAG = "ClassLyDebug";

    private final MutableLiveData<ClassInfo> nextClassLiveData = new MutableLiveData<>();
    private final MutableLiveData<ExamInfo> nearestExamLiveData = new MutableLiveData<>();
    private final MutableLiveData<String> studentNameLiveData = new MutableLiveData<>();
    private final MutableLiveData<String> remoteAnnouncementLiveData = new MutableLiveData<>();

    public void loadHomeData(Context context) {
        uiStateLiveData.setValue(UiState.LOADING);
        Log.d(TAG, "HomeViewModel: Cargando datos de inicio en hilo secundario.");

        executorService.execute(() -> {
            try {
                // 1. Cargar nombre desde SharedPreferences
                if (context != null) {
                    UserPreferencesHelper userPrefs = new UserPreferencesHelper(context);
                    String name = userPrefs.getUserName();
                    studentNameLiveData.postValue(name);
                }

                // 2. Cargar clases y exámenes locales desde Room / DataRepository
                List<ClassInfo> todayClasses = DataRepository.getInstance().getClassesByDay(0);
                ClassInfo nextClass = todayClasses.isEmpty() ? null : todayClasses.get(0);
                nextClassLiveData.postValue(nextClass);

                List<ExamInfo> exams = DataRepository.getInstance().getExams();
                ExamInfo nearest = null;
                int minDays = Integer.MAX_VALUE;
                for (ExamInfo exam : exams) {
                    int days = exam.getDaysRemaining();
                    if (days >= 0 && days < minDays) {
                        minDays = days;
                        nearest = exam;
                    }
                }
                nearestExamLiveData.postValue(nearest);

                // 3. Consumo de API REST mediante Retrofit con verificación de red
                if (context != null && NetworkUtils.isNetworkAvailable(context)) {
                    Log.d(TAG, "HomeViewModel: Conexión activa. Consumiendo API REST vía Retrofit.");
                    try {
                        Response<Object> response = RetrofitClient.getApiService().getSampleData().execute();
                        if (response.isSuccessful()) {
                            remoteAnnouncementLiveData.postValue("Conectado a la Nube: Anuncios actualizados vía Retrofit");
                            Log.i(TAG, "HomeViewModel: Respuesta HTTP " + response.code() + " de Retrofit procesada.");
                        } else {
                            remoteAnnouncementLiveData.postValue("Modo Offline: Servidor remoto respondiendo");
                        }
                    } catch (Exception netEx) {
                        Log.w(TAG, "HomeViewModel: Fallo en llamada HTTP Retrofit, funcionando en modo offline", netEx);
                        remoteAnnouncementLiveData.postValue("Modo Offline: Datos servidos localmente");
                    }
                } else {
                    Log.i(TAG, "HomeViewModel: Sin conexión a internet. Operando en Modo Offline.");
                    remoteAnnouncementLiveData.postValue("Modo Offline: Sin conexión a internet");
                }

                uiStateLiveData.postValue(UiState.SUCCESS);
                Log.i(TAG, "HomeViewModel: Datos de inicio cargados con éxito.");
            } catch (Exception e) {
                Log.e(TAG, "HomeViewModel: Error cargando datos de inicio", e);
                uiStateLiveData.postValue(UiState.ERROR);
                errorMessageLiveData.postValue(e.getMessage());
            }
        });
    }

    public LiveData<ClassInfo> getNextClass() { return nextClassLiveData; }
    public LiveData<ExamInfo> getNearestExam() { return nearestExamLiveData; }
    public LiveData<String> getStudentName() { return studentNameLiveData; }
    public LiveData<String> getRemoteAnnouncement() { return remoteAnnouncementLiveData; }
}
