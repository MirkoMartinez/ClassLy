package com.example.classly.ui.adapters;

import android.view.LayoutInflater;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import com.example.classly.R;
import com.example.classly.data.models.SubjectInfo;
import com.example.classly.databinding.ItemSubjectBinding;
import java.util.List;

/**
 * Adaptador de RecyclerView para renderizar la lista de materias y asignaturas cursadas.
 * 
 * Lógica de Negocio en Adaptador:
 * - Calcula y muestra badges de estado de promoción: "Promocionando" (en verde) o "Va a Final" (en naranja)
 *   según si el promedio de calificaciones supera la nota exigida de promoción.
 * - Utiliza ViewBinding (ItemSubjectBinding) y la interfaz OnSubjectActionListener para comunicar eventos.
 */
public class SubjectsAdapter extends RecyclerView.Adapter<SubjectsAdapter.ViewHolder> {

    private List<SubjectInfo> subjects;
    private OnSubjectActionListener listener;

    /**
     * Interfaz de callbacks para las acciones sobre asignaturas.
     */
    public interface OnSubjectActionListener {
        void onEdit(SubjectInfo subjectInfo);
        void onDelete(SubjectInfo subjectInfo);
    }

    /**
     * Constructor del adaptador de materias.
     *
     * @param subjects Lista inicial de materias.
     * @param listener Callback para la atención de eventos.
     */
    public SubjectsAdapter(List<SubjectInfo> subjects, OnSubjectActionListener listener) {
        this.subjects = subjects;
        this.listener = listener;
    }

    /**
     * Actualiza el conjunto de datos y refresca la vista del RecyclerView.
     *
     * @param newSubjects Nueva lista de materias.
     */
    public void updateData(List<SubjectInfo> newSubjects) {
        this.subjects = newSubjects;
        notifyDataSetChanged();
    }

    @NonNull
    @Override
    public ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        ItemSubjectBinding binding = ItemSubjectBinding.inflate(LayoutInflater.from(parent.getContext()), parent, false);
        return new ViewHolder(binding);
    }

    @Override
    public void onBindViewHolder(@NonNull ViewHolder holder, int position) {
        var context = holder.itemView.getContext();
        SubjectInfo item = subjects.get(position);

        // Carga de información básica de la asignatura
        holder.binding.tvName.setText(item.getName());
        holder.binding.tvDetails.setText(context.getString(R.string.adapter_subject_details, item.getHours()));
        holder.binding.tvGrade.setText(String.valueOf(item.getAverageGrade()));

        // Evaluación de la condición de promoción y aplicación de estilos de color dinámicos
        if (item.isPromotional()) {
            holder.binding.tvPromoStatus.setVisibility(android.view.View.VISIBLE);
            if (item.getAverageGrade() >= item.getPromotionGrade()) {
                holder.binding.tvPromoStatus.setText(context.getString(R.string.status_promoting));
                holder.binding.tvPromoStatus.setBackgroundTintList(android.content.res.ColorStateList.valueOf(
                        context.getResources().getColor(android.R.color.holo_green_dark)));
            } else {
                holder.binding.tvPromoStatus.setText(context.getString(R.string.status_to_final));
                holder.binding.tvPromoStatus.setBackgroundTintList(android.content.res.ColorStateList.valueOf(
                        context.getResources().getColor(android.R.color.holo_orange_dark)));
            }
        } else {
            holder.binding.tvPromoStatus.setVisibility(android.view.View.GONE);
        }

        // Clics para editar y eliminar
        holder.binding.btnEdit.setOnClickListener(v -> {
            if (listener != null) listener.onEdit(item);
        });
        holder.binding.btnDelete.setOnClickListener(v -> {
            if (listener != null) listener.onDelete(item);
        });
    }

    @Override
    public int getItemCount() {
        return subjects != null ? subjects.size() : 0;
    }

    /**
     * ViewHolder contenedor de vistas.
     */
    public static class ViewHolder extends RecyclerView.ViewHolder {
        final ItemSubjectBinding binding;

        public ViewHolder(ItemSubjectBinding binding) {
            super(binding.getRoot());
            this.binding = binding;
        }
    }
}
