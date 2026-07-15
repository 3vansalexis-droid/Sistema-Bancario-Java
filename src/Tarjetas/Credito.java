package Tarjetas;

public class Credito extends Tarjeta implements ICredito {
    private double limiteCredito;
    private double deudaActual;
    private double anualidad;
    private String fechaCorte;

    public Credito(String nombre, String banco, String fecha, double limiteCredito, double anualidad, String fechaCorte) {
        super(nombre, banco, fecha);
        this.limiteCredito = limiteCredito;
        this.deudaActual = 0.0;
        this.anualidad = anualidad;
        this.fechaCorte = fechaCorte;
    }

    @Override
    public void comprar(double montoCompra) {
        if (!isActivo() || montoCompra <= 0) return;
        if ((this.deudaActual + montoCompra) > this.limiteCredito) {
            System.out.println("Credito insuficiente.");
        } else {
            this.deudaActual += montoCompra;
            registrar("Compra a credito: -$" + montoCompra);
            System.out.println("Compra autorizada.");
        }
    }  

    @Override
    public void pagar(double montoPago) {
        if (!isActivo() || montoPago <= 0) return;
        if (montoPago > this.deudaActual) { System.out.println("Tu deuda es menor a eso."); return; }
        this.deudaActual -= montoPago;
        registrar("Pago a tarjeta de credito: +$" + montoPago);
        System.out.println("Pago aplicado.");
    }

    @Override
    public void bloquear() {
        if (this.deudaActual > 0) System.out.println("Liquida tu deuda para bloquear.");
        else { setActivo(false); System.out.println("CREDITO bloqueada."); }
    }

    @Override
    public void desbloquear() {
        if (!isActivo()) {
            System.out.println("CREDITO desbloqueado.");
            setActivo(true);
        } else{
        System.out.println("El credito ya se encuentra activo.");
    }
    }

    @Override
    public void darDeBaja() {
          setActivo(false);
            System.out.println("CREDITO cancelado por robo.");
    }

    @Override
    public void verMovimientos() {
        System.out.println("\n--- VISTA RAPIDA (CREDITO) ---");
        System.out.println("Titular: " + getNombre() + " | Deuda: $" + this.deudaActual + " | Disponible: $" + (this.limiteCredito - this.deudaActual));
    }

    @Override
    public void verHistorial() {
        System.out.println("\n--- HISTORIAL DETALLADO ---");
        if (historial.isEmpty()) System.out.println("Aun no tienes movimientos registrados.");
        for (String mov : historial) System.out.println(" -> " + mov);
    }


}