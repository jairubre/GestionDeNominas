public class Aplicacion {
    public static void main(String[] args) {

        Analista a1 = new Analista("123", "Jaime", "Analista");
        Programador p1 = new Programador("124", "Luis", "Programador");
        Administrativos ad1= new Administrativos("321", "ALex", 20);
        Auxiliares ax1 = new Auxiliares("456", "Ros", 10);
        Empresa e1= new Empresa("a12", "moog");
        
        e1.anadirTrabajador(a1);
        e1.anadirTrabajador(p1);
        e1.anadirTrabajador(ad1);
        e1.anadirTrabajador(ax1);

        e1.mostrarTrabajadores();


















    }
}
