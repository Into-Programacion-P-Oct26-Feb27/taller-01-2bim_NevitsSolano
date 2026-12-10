/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package problema04;

import java.util.Scanner;
import java.util.Locale;

/**
 *
 * @author steve
 */
public class Problema04 {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        // TODO code application logic here

        Scanner entrada = new Scanner(System.in);
        entrada.useLocale(Locale.US);

        String nombre;
        String cadenaFinal = "";
        double saldoInicial;
        double saldo;
        double deposito;
        double retiro;
        double totalDepositado = 0;
        double totalRetirado = 0;
        int opcion;
        int consultas = 0;
        int depositos = 0;
        int retiros = 0;

        System.out.println("Ingrese el nombre del cliente:");
        nombre = entrada.nextLine();

        System.out.println("Ingrese el saldo inicial:");
        saldoInicial = entrada.nextDouble();

        saldo = saldoInicial;

        do {
            System.out.println("\nOPERACIONES BANCARIAS\n");
            System.out.println("1. Consultar saldo");
            System.out.println("2. Depositar dinero");
            System.out.println("3. Retirar dinero");
            System.out.println("4. Finalizar operaciones");
            System.out.println("Seleccione una opción:");
            opcion = entrada.nextInt();

            if (opcion == 1) {
                System.out.printf(Locale.US,
                        "Saldo disponible: $%.2f\n", saldo);
                consultas = consultas + 1;

            } else if (opcion == 2) {
                System.out.println("Ingrese la cantidad a depositar:");
                deposito = entrada.nextDouble();

                if (deposito > 0) {
                    saldo = saldo + deposito;
                    totalDepositado = totalDepositado + deposito;
                    depositos = depositos + 1;
                    System.out.println("Depósito exitoso.");
                } else {
                    System.out.println("Cantidad inválida.");
                }

            } else if (opcion == 3) {
                System.out.println("Ingrese la cantidad a retirar:");
                retiro = entrada.nextDouble();

                if (retiro <= 0) {
                    System.out.println("Cantidad inválida.");
                } else if (retiro > saldo) {
                    System.out.println("Saldo insuficiente.");
                } else {
                    saldo = saldo - retiro;
                    totalRetirado = totalRetirado + retiro;
                    retiros = retiros + 1;
                    System.out.println("Retiro exitoso.");
                }

            } else if (opcion != 4) {
                System.out.println("Opción incorrecta.");
            }

        } while (opcion != 4);

        cadenaFinal = String.format("%s\nREPORTE DE OPERACIONES BANCARIAS\n\n",
                cadenaFinal);

        cadenaFinal = String.format(Locale.US,
                "%sCliente: %s\nSaldo inicial: $%.2f\n\n",
                cadenaFinal, nombre, saldoInicial);

        cadenaFinal = String.format("%sResumen de operaciones:\n\n",
                cadenaFinal);

        cadenaFinal = String.format("%sNúmero de consultas de saldo: %d\n",
                cadenaFinal, consultas);

        cadenaFinal = String.format("%sNúmero de depósitos: %d\n",
                cadenaFinal, depositos);

        cadenaFinal = String.format("%sNúmero de retiros: %d\n",
                cadenaFinal, retiros);

        cadenaFinal = String.format(Locale.US,
                "%sTotal depositado: $%.2f\nTotal retirado: $%.2f\n"
                + "Saldo final: $%.2f\n",
                cadenaFinal, totalDepositado, totalRetirado, saldo);

        System.out.printf("%s", cadenaFinal);

    }

}
