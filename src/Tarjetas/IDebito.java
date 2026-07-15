package Tarjetas;

public interface IDebito {
    void comprar(double monto);
    void depositar(double monto);
    void retirar(double monto);
    void transferir(double monto, Tarjeta destino);
    void bloquear();
    void darDeBaja();
    void desbloquear();
}