package anemico;

public class Main {
    public static void main(String[] args) {
        Tiempo hoy = new Tiempo();
        hoy.setDia(2);
        hoy.setMes(10);
        hoy.setAnio(2018);
        hoy.setNombreDia("Lunes");
        hoy.setNombreMes("Octubre");

        System.out.println("Forma corta: " + hoy.getDia() + "/" + hoy.getMes() + "/" + hoy.getAnio());
        System.out.println("Forma larga: " + hoy.getNombreDia() + " " + hoy.getDia() + " " + hoy.getNombreMes() + " de " + hoy.getAnio());
    }
}