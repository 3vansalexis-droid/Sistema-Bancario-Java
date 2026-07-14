package Tarjetas;
import java.util.Random;
import java.util.ArrayList;

public abstract class Tarjeta {
    private String numeros;
    private String clabe;
    private String cvv;
    private String fecha;
    private String nombre;
    private String banco;
    private boolean activo;
    protected ArrayList<String> historial;

    public Tarjeta(String nombre, String banco, String fecha) {
        this.nombre = nombre;
        this.banco = banco;
        this.fecha = fecha;
        this.activo = true;
        this.numeros = generarNumerosAleatorios(16);
        this.clabe = generarNumerosAleatorios(18);
        this.cvv = generarNumerosAleatorios(3);
        this.historial = new ArrayList<>();
    }


    protected void registrar(String movimiento) {
        this.historial.add(movimiento);
    }


    public abstract void verMovimientos();
    public abstract void verHistorial();

    private String generarNumerosAleatorios(int longitud) {
        Random rand = new Random();
        String resultado = "";
        for (int i = 0; i < longitud; i++) resultado += rand.nextInt(10);
        return resultado;
    }

    public String getNumeros() { return numeros; }
    public String getClabe() { return clabe; }
    public String getCvv() { return cvv; }
    public String getFecha() { return fecha; }
    public void setFecha(String fecha) { this.fecha = fecha; }
    public String getNombre() { return nombre; }
    public void setNombre(String nombre) { this.nombre = nombre; }
    public String getBanco() { return banco; }
    public void setBanco(String banco) { this.banco = banco; }
    public boolean isActivo() { return activo; }
    public void setActivo(boolean activo) { this.activo = activo; }
}
