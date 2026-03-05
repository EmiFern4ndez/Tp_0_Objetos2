package no_anemico;

public class Main {
    public static void main(String[] args) {
        Tiempo dia1 = new Tiempo(2, 10, 2018, "Lunes", "Octubre");
        dia1.mostrarFormatoCorto();
        dia1.mostrarFormatoLargo();
        Tiempo dia2 = new Tiempo(3, 11, 2018, "Martes", "Noviembre");
        dia2.mostrarFormatoCorto();
        dia2.mostrarFormatoLargo();
    }
}
