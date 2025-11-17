package gestor;

import java.awt.Color;
import java.awt.Component;
import javax.swing.DefaultListCellRenderer;
import javax.swing.JList;

public class TareaRenderer extends DefaultListCellRenderer {

    @Override
    public Component getListCellRendererComponent(
            JList<?> list,
            Object value,
            int index,
            boolean isSelected,
            boolean cellHasFocus) {

        Component c = super.getListCellRendererComponent(list, value, index, isSelected, cellHasFocus);

        if (value instanceof Tareas tarea) {
            // Si está completada → verde
            if (tarea.isEstado()) {
                c.setForeground(Color.GREEN.darker());
            } else {
                c.setForeground(Color.BLACK);
            }
        }

        return c;
    }
}
