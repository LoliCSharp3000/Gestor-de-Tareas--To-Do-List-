package gestor;

import javax.swing.DefaultListModel;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JList;
import javax.swing.JOptionPane;
import javax.swing.JTextField;

public class VentanaTareas extends JFrame {
    private JList<Tareas> list;
    private DefaultListModel<Tareas> listModel;
    private JTextField textField;
    private JButton agregarTarea, completarTarea, eliminarTarea;

    public VentanaTareas(){
        setTitle("Gestor de tareas");
        setLayout(null);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setBounds(200, 100, 1000, 500);


        listModel = new DefaultListModel<>();
        list = new JList<>(listModel);
        list.setBounds(50, 50, 400, 350);
        list.setCellRenderer(new TareaRenderer());
        add(list);

        textField = new JTextField();
        textField.setBounds(500, 50, 300, 30);
        add(textField);

        agregarTarea = new JButton("Agregar");
        completarTarea = new JButton("Completada");
        eliminarTarea = new JButton("Eliminar");
        agregarTarea.setBounds(500, 100, 150, 30);
        completarTarea.setBounds(500, 150, 150, 30);
        eliminarTarea.setBounds(500, 200, 150, 30);
        add(agregarTarea);
        add(completarTarea);
        add(eliminarTarea);

        agregarTarea.addActionListener(e -> {
            String nombre = textField.getText();

            if(!nombre.isEmpty()){
                listModel.addElement(new Tareas(nombre));
                textField.setText("");
            }else{
                JOptionPane.showMessageDialog(this, "Primero crea una tarea");
            }
        });

        completarTarea.addActionListener(e -> {
            String nombre = JOptionPane.showInputDialog("Dime el nombre de la tarea");

            if(nombre == null || nombre.isEmpty()) return;


            boolean encontrada = false;
            for(int i = 0; i < listModel.size(); i++){
                Tareas t =  listModel.get(i);
                if(t.getNombre().equalsIgnoreCase(nombre)){
                    t.ponerCompletada();
                    listModel.set(i, t);
                    encontrada = true;
                    break;
                }
            }
            if (!encontrada) {
                JOptionPane.showMessageDialog(this, "No existe esta tarea");
            }
        });
        eliminarTarea.addActionListener(e ->{
           String nombre = JOptionPane.showInputDialog("Dime el nombre de la tarea");

            if(nombre == null || nombre.isEmpty()) return;


            boolean encontrada = false;
            for(int i = 0; i < listModel.size(); i++){
                Tareas t =  listModel.get(i);
                if(t.getNombre().equalsIgnoreCase(nombre)){
                    listModel.remove(i);
                    encontrada = true;
                    break;
                }
            }
            if (!encontrada) {
                JOptionPane.showMessageDialog(this, "No existe esta tarea");
            } 
        });
        setVisible(true);
    }
}
