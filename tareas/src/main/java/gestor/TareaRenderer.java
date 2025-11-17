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

            String texto = tarea.getNombre();

            // Si está completada → verde
            // Si la tarea está completada, convertir el texto en tachado
            if (tarea.isEstado()) {
                texto = "<html><strike>" + texto + "</strike></html>";
                c.setForeground(Color.GREEN.darker());
            } else {
                c.setForeground(Color.BLACK);
            }
            setText(texto);
        }

        return c;
    }
}
