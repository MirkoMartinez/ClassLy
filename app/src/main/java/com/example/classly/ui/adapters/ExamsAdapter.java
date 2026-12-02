package com.example.classly.ui.adapters;

import android.view.LayoutInflater;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.core.content.ContextCompat;
import androidx.recyclerview.widget.RecyclerView;
import com.example.classly.R;
import com.example.classly.data.models.ExamInfo;
import com.example.classly.databinding.ItemExamBinding;
import java.util.List;

/**
 * Adaptador de RecyclerView para renderizar la lista de exámenes y evaluaciones.
 * 
 * Aspectos Destacados de Arquitectura y UX:
 * 1. Mapeo de datos dinámico: Muestra asignatura, tipo de evaluación, fecha, temas y calificación.
 * 2. Feedback visual dinámico: Cambia el color del texto de días restantes a rojo si faltan menos de 7 días para el examen.
 * 3. Patrón ViewHolder con ViewBinding (ItemExamBinding).
 * 4. Interfaz de Callbacks (OnExamActionListener): Notifica al controlador sobre eventos de edición y eliminación.
 */
public class ExamsAdapter extends RecyclerView.Adapter<ExamsAdapter.ViewHolder> {

    private List<ExamInfo> exams;
    private OnExamActionListener listener;

    /**
     * Interfaz de callbacks para comunicar acciones sobre un examen hacia el Fragment controlador.
     */
    public interface OnExamActionListener {
        void onEdit(ExamInfo examInfo);
        void onDelete(ExamInfo examInfo);
    }

    /**
     * Constructor del adaptador.
     *
     * @param exams    Lista inicial de exámenes.
     * @param listener Callback de interacción.
     */
    public ExamsAdapter(List<ExamInfo> exams, OnExamActionListener listener) {
        this.exams = exams;
        this.listener = listener;
    }

    /**
     * Actualiza la lista de datos y redibuja la vista.
     *
     * @param newExams Nueva lista de exámenes.
     */
    public void updateData(List<ExamInfo> newExams) {
        this.exams = newExams;
        notifyDataSetChanged();
    }

    @NonNull
    @Override
    public ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        // Inflado seguro con ViewBinding
        ItemExamBinding binding = ItemExamBinding.inflate(LayoutInflater.from(parent.getContext()), parent, false);
        return new ViewHolder(binding);
    }

    @Override
    public void onBindViewHolder(@NonNull ViewHolder holder, int position) {
        var context = holder.itemView.getContext();
        ExamInfo item = exams.get(position);

        // Poblado de campos visuales
        holder.binding.tvSubject.setText(item.getSubject());
        holder.binding.tvBadge.setText(item.getType());
        holder.binding.tvDate.setText(context.getString(R.string.adapter_date, item.getDate()));
        holder.binding.tvTopic.setText(context.getString(R.string.adapter_topic, item.getTopic()));
        holder.binding.tvDaysRemaining.setText(context.getString(R.string.adapter_days_remaining, item.getDaysRemaining()));

        // Formateo condicional según si la nota fue cargada o está pendiente
        if (item.getGrade() != null) {
            holder.binding.tvGrade.setText(context.getString(R.string.adapter_exam_grade, String.valueOf(item.getGrade())));
        } else {
            holder.binding.tvGrade.setText(context.getString(R.string.adapter_exam_pending));
        }

        // Lógica visual: resalta en rojo urgencia si faltan menos de 7 días
        if (item.getDaysRemaining() < 7) {
            holder.binding.tvDaysRemaining.setTextColor(ContextCompat.getColor(context, android.R.color.holo_red_dark));
        } else {
            holder.binding.tvDaysRemaining.setTextColor(ContextCompat.getColor(context, android.R.color.darker_gray));
        }

        // Manejo de eventos de clic
        holder.binding.btnEdit.setOnClickListener(v -> {
            if (listener != null) listener.onEdit(item);
        });
        holder.binding.btnDelete.setOnClickListener(v -> {
            if (listener != null) listener.onDelete(item);
        });
    }

    @Override
    public int getItemCount() {
        return exams != null ? exams.size() : 0;
    }

    /**
     * ViewHolder con binding referenciado.
     */
    public static class ViewHolder extends RecyclerView.ViewHolder {
        final ItemExamBinding binding;

        public ViewHolder(ItemExamBinding binding) {
            super(binding.getRoot());
            this.binding = binding;
        }
    }
}
