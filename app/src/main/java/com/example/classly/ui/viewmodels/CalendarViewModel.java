package com.example.classly.ui.viewmodels;

import android.util.Log;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import com.example.classly.data.models.AssignmentInfo;
import com.example.classly.data.models.ExamInfo;
import com.example.classly.data.repository.DataRepository;
import java.util.List;
import java.util.stream.Collectors;

/**
 * ViewModel que gestiona de manera unificada los eventos de exámenes y trabajos prácticos para el CalendarFragment.
 * 
 * Desacoplamiento MVVM:
 * Elimina todo acceso directo desde el Fragment hacia el repositorio, canalizando las consultas, filtrados por fecha
 * e inserciones a través de hilos secundarios con ExecutorService y postValue().
 */
public class CalendarViewModel extends BaseViewModel {

    private static final String TAG = "ClassLyDebug";

    private final MutableLiveData<List<ExamInfo>> allExamsLiveData = new MutableLiveData<>();
    private final MutableLiveData<List<AssignmentInfo>> allAssignmentsLiveData = new MutableLiveData<>();

    private final MutableLiveData<List<ExamInfo>> examsForDateLiveData = new MutableLiveData<>();
    private final MutableLiveData<List<AssignmentInfo>> assignmentsForDateLiveData = new MutableLiveData<>();

    /**
     * Carga de forma asincrónica todos los exámenes y TPs para decorar los días del calendario.
     */
    public void loadAllEventDays() {
        uiStateLiveData.setValue(UiState.LOADING);
        executorService.execute(() -> {
            try {
                List<ExamInfo> exams = DataRepository.getInstance().getExams();
                List<AssignmentInfo> assignments = DataRepository.getInstance().getAssignments();
                allExamsLiveData.postValue(exams);
                allAssignmentsLiveData.postValue(assignments);
                uiStateLiveData.postValue(UiState.SUCCESS);
            } catch (Exception e) {
                Log.e(TAG, "CalendarViewModel: Error cargando días de eventos", e);
                uiStateLiveData.postValue(UiState.ERROR);
                errorMessageLiveData.postValue(e.getMessage());
            }
        });
    }

    /**
     * Filtra en un hilo secundario los exámenes y TPs correspondientes a la fecha seleccionada.
     *
     * @param dateStr Fecha en formato "YYYY-MM-DD".
     */
    public void loadEventsForDate(String dateStr) {
        uiStateLiveData.setValue(UiState.LOADING);
        Log.d(TAG, "CalendarViewModel: Cargando eventos para la fecha " + dateStr + " en hilo secundario.");

        executorService.execute(() -> {
            try {
                Thread.sleep(100);
                List<ExamInfo> filteredExams = DataRepository.getInstance().getExams().stream()
                        .filter(exam -> dateStr.equals(exam.getDate()))
                        .collect(Collectors.toList());
                examsForDateLiveData.postValue(filteredExams);

                List<AssignmentInfo> filteredAssignments = DataRepository.getInstance().getAssignments().stream()
                        .filter(a -> dateStr.equals(a.getDate()))
                        .collect(Collectors.toList());
                assignmentsForDateLiveData.postValue(filteredAssignments);

                uiStateLiveData.postValue(UiState.SUCCESS);
                Log.i(TAG, "CalendarViewModel: Eventos cargados para la fecha " + dateStr);
            } catch (Exception e) {
                Log.e(TAG, "CalendarViewModel: Error cargando eventos de calendario", e);
                uiStateLiveData.postValue(UiState.ERROR);
                errorMessageLiveData.postValue(e.getMessage());
            }
        });
    }

    public LiveData<List<ExamInfo>> getAllExams() { return allExamsLiveData; }
    public LiveData<List<AssignmentInfo>> getAllAssignments() { return allAssignmentsLiveData; }
    public LiveData<List<ExamInfo>> getExamsForDate() { return examsForDateLiveData; }
    public LiveData<List<AssignmentInfo>> getAssignmentsForDate() { return assignmentsForDateLiveData; }

    public void addAssignment(AssignmentInfo assignmentInfo, String currentDateStr) {
        uiStateLiveData.setValue(UiState.LOADING);
        executorService.execute(() -> {
            try {
                DataRepository.getInstance().addAssignment(assignmentInfo);
                loadAllEventDays();
                loadEventsForDate(currentDateStr);
            } catch (Exception e) {
                Log.e(TAG, "CalendarViewModel: Error añadiendo TP", e);
                uiStateLiveData.postValue(UiState.ERROR);
                errorMessageLiveData.postValue(e.getMessage());
            }
        });
    }

    public void updateAssignment(AssignmentInfo assignmentInfo, String currentDateStr) {
        uiStateLiveData.setValue(UiState.LOADING);
        executorService.execute(() -> {
            try {
                DataRepository.getInstance().updateAssignment(assignmentInfo);
                loadAllEventDays();
                loadEventsForDate(currentDateStr);
            } catch (Exception e) {
                Log.e(TAG, "CalendarViewModel: Error actualizando TP", e);
                uiStateLiveData.postValue(UiState.ERROR);
                errorMessageLiveData.postValue(e.getMessage());
            }
        });
    }

    public void updateExam(ExamInfo examInfo, String currentDateStr) {
        uiStateLiveData.setValue(UiState.LOADING);
        executorService.execute(() -> {
            try {
                DataRepository.getInstance().updateExam(examInfo);
                loadAllEventDays();
                loadEventsForDate(currentDateStr);
            } catch (Exception e) {
                Log.e(TAG, "CalendarViewModel: Error actualizando examen", e);
                uiStateLiveData.postValue(UiState.ERROR);
                errorMessageLiveData.postValue(e.getMessage());
            }
        });
    }

    public void deleteExam(String id, String currentDateStr) {
        uiStateLiveData.setValue(UiState.LOADING);
        executorService.execute(() -> {
            try {
                DataRepository.getInstance().deleteExam(id);
                loadAllEventDays();
                loadEventsForDate(currentDateStr);
            } catch (Exception e) {
                Log.e(TAG, "CalendarViewModel: Error eliminando examen", e);
                uiStateLiveData.postValue(UiState.ERROR);
                errorMessageLiveData.postValue(e.getMessage());
            }
        });
    }

    public void deleteAssignment(String id, String currentDateStr) {
        uiStateLiveData.setValue(UiState.LOADING);
        executorService.execute(() -> {
            try {
                DataRepository.getInstance().deleteAssignment(id);
                loadAllEventDays();
                loadEventsForDate(currentDateStr);
            } catch (Exception e) {
                Log.e(TAG, "CalendarViewModel: Error eliminando TP", e);
                uiStateLiveData.postValue(UiState.ERROR);
                errorMessageLiveData.postValue(e.getMessage());
            }
        });
    }
}
