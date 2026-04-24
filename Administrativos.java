public class Administrativos extends Gestion {

    public Administrativos(String dni, String nombre, int antiguedad) {
        super(dni, nombre, antiguedad);
    }

    public double calcularSalario(){
        return salarioBase+(antiguedad*20);

    }

    @Override
    public String toString() {
        return "Administrativos su dni es "+dni+", nombre "+nombre+" antigüedad "+antiguedad+", salario Base "+salarioBase
        +", salario final "+calcularSalario();
    }



    
    
}
