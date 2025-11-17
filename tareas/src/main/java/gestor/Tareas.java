package gestor;

public class Tareas {
    private String nombre;
    private boolean estado = false;

    public void setEstado(boolean estado) {
        this.estado = estado;
    }
    public Tareas(String nombre){
        this.nombre = nombre;
    }
    public String getNombre() {
        return nombre;
    }
    public boolean isEstado() {
        return estado;
    }
    public void ponerCompletada(){
        estado = true;
    }
    @Override
    public String toString(){
        return nombre + (estado ? " ✓" : "");
    }

}
