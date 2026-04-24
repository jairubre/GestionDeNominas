public class Auxiliares extends Gestion {

    public Auxiliares(String dni, String nombre, int antiguedad) {
        super(dni, nombre, antiguedad);
    }

    public double calcularSalario() {
        double salarioFinal = salarioBase + 100;
        return salarioFinal;

    }

    @Override
    public String toString() {
        return "Auxiliares su dni es " + dni + ", nombre " + nombre + " antigüedad " + antiguedad
                + ", salario Base " + salarioBase
                + ", salario final " + calcularSalario();
    }
}
