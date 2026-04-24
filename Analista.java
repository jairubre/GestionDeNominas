public class Analista extends Informatico{

    public Analista(String dni, String nombre, String titulacion) {
        super(dni, nombre, titulacion);
    }
    @Override
    public double calcularSalario(){
       
        return salarioBase+(salarioBase*0.30);
    }
    @Override
     public String toString() {
        return "Analista su dni es "+dni+", nombre "+nombre+", titulacion "+titulacion+", salario Base "+salarioBase
        +", salario final "+calcularSalario();
    }

    

    
   

    

    
    
}
