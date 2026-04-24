public abstract class Gestion extends Trabajadores {
    int antiguedad;
    public Gestion(String dni, String nombre, int antiguedad) {
        super(dni, nombre, 1000);
        this.antiguedad=antiguedad;
    }
    
    
}
