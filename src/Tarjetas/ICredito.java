package Tarjetas;

public interface ICredito {
    void comprar(double monto);
    void pagar(double monto);
    void bloquear();
    void darDeBaja();
    void desbloquear();
}
