package com.example.classly.ui.adapters;

import android.view.LayoutInflater;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.core.content.ContextCompat;
import androidx.recyclerview.widget.RecyclerView;
import com.example.classly.R;
import com.example.classly.data.models.AssignmentInfo;
import com.example.classly.databinding.ItemAssignmentBinding;
import java.util.List;

/**
 * Adaptador de RecyclerView para renderizar la lista de trabajos prácticos (TPs) y entregas.
 * 
 * Funcionalidades:
 * - Renderiza estado de entrega mediante CheckBox (cbSubmitted), materia, título, fecha y días restantes.
 * - Resalta alertas en rojo para trabajos sin entregar con vencimiento menor a 3 días.
 * - Utiliza ViewBinding (ItemAssignmentBinding) y patrón ViewHolder.
 */
public class AssignmentsAdapter extends RecyclerView.Adapter<AssignmentsAdapter.ViewHolder> {

    private List<AssignmentInfo> assignments;
    private OnAssignmentActionListener listener;

    /**
     * Interfaz de callbacks para las acciones sobre trabajos prácticos.
     */
    public interface OnAssignmentActionListener {
        void onEdit(AssignmentInfo assignmentInfo);
        void onDelete(AssignmentInfo assignmentInfo);
    }

    /**
     * Constructor del adaptador de trabajos prácticos.
     *
     * @param assignments Listado inicial de TPs.
     * @param listener    Callback para eventos de usuario.
     */
    public AssignmentsAdapter(List<AssignmentInfo> assignments, OnAssignmentActionListener listener) {
        this.assignments = assignments;
        this.listener = listener;
    }

    /**
     * Reemplaza el dataset de TPs y refresca la vista.
     *
     * @param newAssignments Lista actualizada.
     */
    public void updateData(List<AssignmentInfo> newAssignments) {
        this.assignments = newAssignments;
        notifyDataSetChanged();
    }

    @NonNull
    @Override
    public ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        ItemAssignmentBinding binding = ItemAssignmentBinding.inflate(LayoutInflater.from(parent.getContext()), parent, false);
        return new ViewHolder(binding);
    }

    @Override
    public void onBindViewHolder(@NonNull ViewHolder holder, int position) {
        var context = holder.itemView.getContext();
        AssignmentInfo item = assignments.get(position);

        // Poblado de vistas con ViewBinding
        holder.binding.tvSubject.setText(item.getSubject());
        holder.binding.tvTitle.setText(item.getTitle());
        holder.binding.tvDescription.setText(item.getDescription());
        holder.binding.tvDate.setText(context.getString(R.string.adapter_date, item.getDate()));
        holder.binding.tvDaysRemaining.setText(context.getString(R.string.adapter_days_remaining, item.getDaysRemaining()));

        // Estado del CheckBox según si fue entregado
        holder.binding.cbSubmitted.setChecked(item.isSubmitted());

        // Mostrar calificación si está presente
        if (item.getGrade() != null) {
            holder.binding.tvGrade.setVisibility(android.view.View.VISIBLE);
            holder.binding.tvGrade.setText(context.getString(R.string.adapter_exam_grade, String.valueOf(item.getGrade())));
        } else {
            holder.binding.tvGrade.setVisibility(android.view.View.VISIBLE);
            holder.binding.tvGrade.setText(context.getString(R.string.adapter_exam_pending));
        }

        // Resaltado visual en rojo si faltan menos de 3 días y el trabajo aún no fue entregado
        if (item.getDaysRemaining() < 3 && !item.isSubmitted()) {
            holder.binding.tvDaysRemaining.setTextColor(ContextCompat.getColor(context, android.R.color.holo_red_dark));
        } else {
            holder.binding.tvDaysRemaining.setTextColor(ContextCompat.getColor(context, android.R.color.darker_gray));
        }

        // Listeners para editar y eliminar
        holder.binding.btnEdit.setOnClickListener(v -> {
            if (listener != null) listener.onEdit(item);
        });
        holder.binding.btnDelete.setOnClickListener(v -> {
            if (listener != null) listener.onDelete(item);
        });
    }

    @Override
    public int getItemCount() {
        return assignments != null ? assignments.size() : 0;
    }

    /**
     * ViewHolder contenedor de referencias ViewBinding.
     */
    public static class ViewHolder extends RecyclerView.ViewHolder {
        final ItemAssignmentBinding binding;

        public ViewHolder(ItemAssignmentBinding binding) {
            super(binding.getRoot());
            this.binding = binding;
        }
    }
}
