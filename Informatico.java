public abstract class Informatico extends Trabajadores {
    private String titulacion;

    public Informatico(String dni, String nombre, String titulacion) {
        super(dni, nombre, 1500);
        this.titulacion=titulacion;
    }

    @Override
    public String toString() {
        return " titulacion=" + titulacion ;
    }

    

    

 

}
