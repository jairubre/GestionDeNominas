public abstract class Trabajadores {
    protected String dni;
    protected String nombre;
    protected double salarioBase;

    public Trabajadores(String dni, String nombre, double salarioBase) {
        this.dni = dni;
        this.nombre = nombre;
        this.salarioBase = salarioBase;
  
    }

    public String getDni() {
        return dni;
    }

    public String getNombre() {
        return nombre;
    }

    public double getSalarioBase() {
        return salarioBase;
    }

  

    public abstract double calcularSalario();

    
   

    

    
    
}
