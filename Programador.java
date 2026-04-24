public class Programador extends Informatico {

    public Programador(String dni, String nombre, String titulacion) {
        super(dni, nombre, titulacion);
    }


    public double calcularSalario(){
        double complemento=salarioBase*0.15;
        double salarioFinal=salarioBase+complemento;
        return salarioFinal;
    }

     @Override
     public String toString() {
        return "Programador su dni es "+dni+", nombre "+nombre+", titulacion "+titulacion+", salario Base "+salarioBase
        +", salario final "+calcularSalario();
    }
    
}
