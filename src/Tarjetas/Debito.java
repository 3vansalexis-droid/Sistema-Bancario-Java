package Tarjetas;

public class Debito extends Tarjeta implements IDebito {
   private double saldo;

   public Debito(String nombre, String banco, String fecha) {
      super(nombre, banco, fecha);
      this.saldo = 0.0;
   }

   public double getSaldo() { return saldo; }

   @Override
   public void comprar(double monto) {
      if (!isActivo() || monto <= 0) return;
      if (this.saldo >= monto) {
         this.saldo -= monto;
         registrar("Compra autorizada: -$" + monto);
         System.out.println("Compra aprobada. Saldo: $" + this.saldo);
      } else { System.out.println("Fondos insuficientes."); }
   }

   @Override
   public void depositar(double monto) {
      if (!isActivo() || monto <= 0) return;
      this.saldo += monto;
      registrar("Deposito recibido: +$" + monto);
      System.out.println("Deposito exitoso. Saldo: $" + this.saldo);
   }

   @Override
   public void retirar(double monto) {
      if (!isActivo() || monto <= 0) return;
      if (this.saldo >= monto) {
         this.saldo -= monto;
         registrar("Retiro en efectivo: -$" + monto);
         System.out.println("Retiro exitoso.");
      } else { System.out.println("Fondos insuficientes."); }
   }

   @Override
   public void transferir(double monto, Tarjeta destino) {
      if (!isActivo() || monto <= 0 || destino == this || !destino.isActivo()) return;
      if (this.saldo >= monto) {
         this.saldo -= monto;
         if (destino instanceof IDebito) {
            ((IDebito) destino).depositar(monto);
         }
         registrar("Transferencia a cuenta " + destino.getNumeros().substring(12) + ": -$" + monto);
         System.out.println("Transferencia enviada. Saldo: $" + this.saldo);
      } else { System.out.println("Fondos insuficientes."); }
   }

   @Override
   public void bloquear() {
      if (this.saldo > 0) System.out.println("Retira fondos antes de bloquear.");
      else { setActivo(false); System.out.println("DEBITO bloqueada."); }
   }

   @Override
   public void desbloquear() {
      if (!isActivo()) {
         System.out.println("DEBITO desbloqueado.");
         setActivo(true);
      } else{
         System.out.println("Ya se encuentra activo.");
      }
   }

   @Override
   public void darDeBaja() {
      setActivo(false);
      this.saldo = 0; System.out.println("DEBITO cancelada por robo.");
   }

   @Override
   public void verMovimientos() {
      System.out.println("\n--- VISTA RAPIDA (DEBITO) ---");
      System.out.println("Titular: " + getNombre() + " | Saldo: $" + this.saldo);
   }

   @Override
   public void verHistorial() {
      System.out.println("\n--- HISTORIAL DETALLADO ---");
      if (historial.isEmpty()) System.out.println("Aun no tienes movimientos registrados.");
      for (String mov : historial) System.out.println(" -> " + mov);
   }
}