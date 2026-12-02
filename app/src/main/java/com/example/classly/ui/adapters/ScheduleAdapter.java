package com.example.classly.ui.adapters;

import android.view.LayoutInflater;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import com.example.classly.R;
import com.example.classly.data.models.ClassInfo;
import com.example.classly.databinding.ItemClassBinding;
import java.util.List;

/**
 * Adaptador de RecyclerView encargado de renderizar la lista de clases y horarios académicos.
 * 
 * Conceptos clave de RecyclerView:
 * 1. RecyclerView.Adapter: Conecta la fuente de datos (lista de ClassInfo) con los elementos visuales en pantalla.
 * 2. ViewHolder Pattern: Reutiliza las vistas (views) infladas a medida que el usuario hace scroll,
 *    optimizando drásticamente el uso de memoria y la fluidez a 60/120 fps.
 * 3. ViewBinding (ItemClassBinding): Elimina la necesidad de usar findViewById(), proveyendo acceso tipado y seguro a las vistas.
 * 4. Interfaz de Callbacks (OnClassActionListener): Implementa el patrón Observer para delegar los eventos de clic (editar/eliminar)
 *    al controlador (Fragment/Activity) sin acoplar la vista al adaptador.
 */
public class ScheduleAdapter extends RecyclerView.Adapter<ScheduleAdapter.ViewHolder> {

    // Fuente de datos: lista de objetos de modelo ClassInfo
    private List<ClassInfo> classes;
    // Listener de eventos para delegar la interacción de edición/eliminación al Fragment
    private OnClassActionListener listener;

    /**
     * Interfaz de callbacks para comunicar las acciones del usuario hacia el Fragment controlador.
     */
    public interface OnClassActionListener {
        void onEdit(ClassInfo classInfo);
        void onDelete(ClassInfo classInfo);
    }

    /**
     * Constructor del adaptador de horarios.
     *
     * @param classes  Lista inicial de clases.
     * @param listener Callback para eventos sobre los elementos de la lista.
     */
    public ScheduleAdapter(List<ClassInfo> classes, OnClassActionListener listener) {
        this.classes = classes;
        this.listener = listener;
    }

    /**
     * Reemplaza el conjunto de datos del adaptador y notifica al RecyclerView para que vuelva a dibujarse.
     *
     * @param newClasses Nueva lista de clases.
     */
    public void updateData(List<ClassInfo> newClasses) {
        this.classes = newClasses;
        notifyDataSetChanged(); // Notifica la actualización total del dataset
    }

    /**
     * Se invoca cuando el RecyclerView necesita crear una nueva celda visual (ViewHolder).
     * Infla el diseño XML item_class.xml utilizando ViewBinding.
     */
    @NonNull
    @Override
    public ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        // Inflado del layout del ítem usando ViewBinding dinámico
        ItemClassBinding binding = ItemClassBinding.inflate(LayoutInflater.from(parent.getContext()), parent, false);
        return new ViewHolder(binding);
    }

    /**
     * Se invoca para vincular los datos de un objeto ClassInfo específico en una posición dada con la celda visual (ViewHolder).
     */
    @Override
    public void onBindViewHolder(@NonNull ViewHolder holder, int position) {
        var context = holder.itemView.getContext();
        ClassInfo item = classes.get(position);

        // Vinculación de textos con las vistas del ítem mediante ViewBinding
        holder.binding.tvSubject.setText(item.getSubject());
        holder.binding.tvTimeRoom.setText(item.getTime() + " - " + item.getRoom());
        holder.binding.tvProfessor.setText(context.getString(R.string.adapter_professor, item.getProfessor()));

        // Configuración de listeners de clics para los botones de acción
        holder.binding.btnEdit.setOnClickListener(v -> {
            if (listener != null) listener.onEdit(item);
        });
        holder.binding.btnDelete.setOnClickListener(v -> {
            if (listener != null) listener.onDelete(item);
        });
    }

    /**
     * Devuelve la cantidad total de elementos contenidos en la lista de clases.
     */
    @Override
    public int getItemCount() {
        return classes != null ? classes.size() : 0;
    }

    /**
     * ViewHolder que conserva las referencias a las vistas internas del ítem mediante ViewBinding.
     */
    public static class ViewHolder extends RecyclerView.ViewHolder {
        final ItemClassBinding binding;

        public ViewHolder(ItemClassBinding binding) {
            super(binding.getRoot());
            this.binding = binding;
        }
    }
}
