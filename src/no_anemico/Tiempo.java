package no_anemico;

public class Tiempo {
    private int dia;
    private int mes;
    private int anio;
    private String nombreDia;
    private String nombreMes;

    public Tiempo(int dia, int mes, int anio, String nombreDia, String nombreMes) {
        this.dia = dia;
        this.mes = mes;
        this.anio = anio;
        this.nombreDia = nombreDia;
        this.nombreMes = nombreMes;
    }

    public void mostrarFormatoLargo() {
        System.out.println("Forma larga: " + this.nombreDia + " " + this.dia + " " + this.nombreMes + " de " + this.anio);
    }

    public void mostrarFormatoCorto() {
        System.out.println("Forma corta: " + nombreDia + " " + nombreMes + " de " + anio);
    }
}
