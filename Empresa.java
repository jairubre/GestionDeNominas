import java.util.ArrayList;
import java.util.List;

public class Empresa {
    private String cif;
    private String nombre;
    private List<Trabajadores> trabajadores;

    public Empresa(String cif, String nombre) {
        this.cif = cif;
        this.nombre = nombre;
        trabajadores = new ArrayList<Trabajadores>();
    }

    public void anadirTrabajador(Trabajadores t1) {
        trabajadores.add(t1);
    }

    public void mostrarTrabajadores() {
        System.out.println("Datos de la empresa: cif "+getCif()+", Nombre de la empresa "+getNombre());
        for (Trabajadores t1 : trabajadores) {
            System.out.println(t1.toString());
        }
    }

    public String getCif() {
        return cif;
    }

    public String getNombre() {
        return nombre;
    }

    

}
