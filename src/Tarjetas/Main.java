package Tarjetas;

import java.util.Scanner;
import java.util.ArrayList;

public class Main {
    public static void main (String[] args) {
        Scanner teclado = new Scanner(System.in);
        ArrayList<Tarjeta> tarjetero = new ArrayList<>();
        tarjetero.add(new Debito("Evans Martinez", "BBVA", "07/2026"));
        tarjetero.add(new Credito("Nohemi Lujan", "PlataCard", "07/2026", 15000, 500, "15 de cada mes"));
        tarjetero.add(new Debito("Juanita Perez", "Banamex", "07/2026"));
        tarjetero.add(new Credito("Ruth Gonzalez", "NU", "08/2026", 5000, 250, "30 de cada mes"));

        int opcion = 0;
        do {
            try {
                System.out.println("\n=======================================");
                System.out.println("             SISTEMA BANCARIO            ");
                System.out.println("=======================================");
                System.out.println("1. Crear Nueva Tarjeta");
                System.out.println("2. Mi Tarjetero");
                System.out.println("3. Salir ");
                System.out.print("Elige una opcion: ");
                opcion = teclado.nextInt();
                teclado.nextLine();

                switch (opcion) {
                    case 1:
                        System.out.println("\n-- TIPO DE TARJETA --");
                        System.out.println("1. Debito\n2. Credito");
                        System.out.print("Opcion: ");
                        int tipo = teclado.nextInt();
                        teclado.nextLine();
                        System.out.print("Nombre del Titular: ");
                        String nombre = teclado.nextLine();
                        System.out.print("Banco: ");
                        String banco = teclado.nextLine();
                        System.out.print("Fecha de emision (MM/AAAA): ");
                        String fecha = teclado.nextLine();
                        if (tipo == 1) {
                            tarjetero.add(new Debito(nombre, banco, fecha));
                            System.out.println("Tarjeta de Debito creada.");
                        } else if (tipo == 2) {
                            System.out.print("Limite de credito otorgado: $");
                            double limite = teclado.nextDouble();
                            System.out.print("Anualidad: $");
                            double anualidad = teclado.nextDouble();
                            teclado.nextLine();
                            System.out.print("Fecha de corte: ");
                            String corte = teclado.nextLine();
                            tarjetero.add(new Credito(nombre, banco, fecha, limite, anualidad, corte));
                            System.out.println("Tarjeta de credito creada.");
                        }
                        break;

                    case 2:
                        if (tarjetero.isEmpty()) {
                            System.out.println("No tienes ninguna tarjeta.");
                            break;
                        }
                        System.out.println("\n--- MI TARJETERO ---");
                        for (int i = 0; i < tarjetero.size(); i++) {
                            Tarjeta t = tarjetero.get(i);
                            System.out.println((i + 1) + ". Tarjeta de " + t.getClass().getSimpleName() + " - Terminacion: " + t.getNumeros().substring(12));
                        }
                        System.out.print("\nNumero de tarjeta (0 para cancelar): ");
                        int indice = teclado.nextInt();
                        teclado.nextLine();

                        if (indice == 0) break;
                        if (indice > 0 && indice <= tarjetero.size()) {
                            Tarjeta tarjetaSeleccionada = tarjetero.get(indice - 1);
                            boolean esDebito = tarjetaSeleccionada instanceof IDebito;
                            int opcOp = 0;

                            do {
                                System.out.println("\n--- ACCIONES ---");
                                if (esDebito) {
                                    System.out.println("1. Comprar\n2. Depositar\n3. Retirar\n4. Transferir\n5. Bloquear\n6. Desbloquear\n7. Dar de Baja\n8. Vista Rapida\n9. Historial\n10. Regresar");
                                } else {
                                    System.out.println("1. Comprar\n2. Pagar Credito\n3. Bloquear\n4. Desbloquear\n5. Dar de Baja\n6. Vista Rapida\n7. Historial\n8. Regresar");
                                }
                                System.out.print("Opcion: ");
                                opcOp = teclado.nextInt();
                                teclado.nextLine();

                                if (!tarjetaSeleccionada.isActivo() && ((esDebito && opcOp < 5) || (!esDebito && opcOp < 3))) {
                                    System.out.println("ALERTA: Tarjeta INACTIVA.");
                                    continue;
                                }

                                double monto = 0;

                                if (esDebito) {
                                    if (opcOp >= 1 && opcOp <= 4) {
                                        System.out.print("Ingresa el monto: $");
                                        monto = teclado.nextDouble();
                                        teclado.nextLine();
                                    }
                                    switch (opcOp) {
                                        case 1: ((IDebito) tarjetaSeleccionada).comprar(monto); break;
                                        case 2: ((IDebito) tarjetaSeleccionada).depositar(monto); break;
                                        case 3: ((IDebito) tarjetaSeleccionada).retirar(monto); break;
                                        case 4:
                                            System.out.println("\n--- CUENTAS DESTINO ---");
                                            boolean hay = false;
                                            for (Tarjeta t : tarjetero) {
                                                if (t instanceof IDebito && !t.getNumeros().equals(tarjetaSeleccionada.getNumeros())) {
                                                    System.out.println("- " + t.getNombre() + " | Cuenta: " + t.getNumeros());
                                                    hay = true;
                                                }
                                            }
                                            if (!hay) {
                                                System.out.println("No hay cuentas disponibles para transferir.");
                                                break;
                                            }
                                            System.out.print("Digitos destino: ");
                                            String dest = teclado.nextLine();
                                            Tarjeta objDestino = null;
                                            for (Tarjeta t : tarjetero) {
                                                if (t.getNumeros().equals(dest)) {
                                                    objDestino = t;
                                                    break;
                                                }
                                            }
                                            if (objDestino != null && objDestino instanceof IDebito) {
                                                ((IDebito) tarjetaSeleccionada).transferir(monto, objDestino);
                                            } else {
                                                System.out.println("Destino invalido.");
                                            }
                                            break;
                                        case 5: ((IDebito) tarjetaSeleccionada).bloquear(); break;
                                        case 6: ((IDebito) tarjetaSeleccionada).desbloquear(); break;
                                        case 7: ((IDebito) tarjetaSeleccionada).darDeBaja(); break;
                                        case 8: tarjetaSeleccionada.verMovimientos(); break;
                                        case 9: tarjetaSeleccionada.verHistorial(); break;
                                        case 10: System.out.println("Guardando tarjeta..."); break;
                                        default: System.out.println("Opcion no valida."); break;
                                    }
                                } else {
                                    if (opcOp == 1 || opcOp == 2) {
                                        System.out.print("Ingresa el monto: $");
                                        monto = teclado.nextDouble();
                                        teclado.nextLine();
                                    }
                                    switch (opcOp) {
                                        case 1: ((ICredito) tarjetaSeleccionada).comprar(monto); break;
                                        case 2: ((ICredito) tarjetaSeleccionada).pagar(monto); break;
                                        case 3: ((ICredito) tarjetaSeleccionada).bloquear(); break;
                                        case 4: ((ICredito) tarjetaSeleccionada).desbloquear();break;
                                        case 5: ((ICredito) tarjetaSeleccionada).darDeBaja(); break;
                                        case 6: tarjetaSeleccionada.verMovimientos(); break;
                                        case 7: tarjetaSeleccionada.verHistorial(); break;
                                        case 8: System.out.println("Guardando tarjeta..."); break;
                                        default: System.out.println("Opcion no valida."); break;
                                    }
                                }
                            } while ((esDebito && opcOp != 9) || (!esDebito && opcOp != 7));
                        } else {
                            System.out.println("No existe en lista.");
                        }
                        break;
                }
            } catch(Exception e) {
                System.out.println("ERROR: Dato no valido. Regresando al menu...");
                teclado.nextLine();
            }
        } while (opcion != 3);

        teclado.close();
    }
}