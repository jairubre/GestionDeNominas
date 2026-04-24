public class Programador extends Informatico {

    public Programador(String dni, String nombre, String titulacion) {
        super(dni, nombre, titulacion);
    }


    public double calcularSalario(){

        return salarioBase+(salarioBase*0.15);
    }

     @Override
     public String toString() {
        return "Programador su dni es "+dni+", nombre "+nombre+", titulacion "+titulacion+", salario Base "+salarioBase
        +", salario final "+calcularSalario();
    }
    
}
