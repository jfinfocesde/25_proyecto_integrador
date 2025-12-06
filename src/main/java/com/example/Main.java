package com.example;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        while (true) {
            menu();
            int opcion = scanner.nextInt();

            if (opcion == 0) {
                break;
            }

            switch (opcion) {
                case 1:
                    ejercicio1();
                    break;
                case 2:
                    ejercicio2();
                    break;
                case 3:
                    ejercicio3();
                    break;
                case 4:
                    ejercicio4();
                    break;
                case 5:
                    ejercicio5();
                    break;
                default:
                    System.out.println("Opción Inválida");
            }

        }
        System.out.println("Fin del programa");
        scanner.close();
    }

    public static void menu() {
        System.out.println("--------------------------------");
        System.out.println("Bienvenido a la aplicación del tercer momento");
        System.out.println("1. Ejercicio 1");
        System.out.println("2. Ejercicio 2");
        System.out.println("3. Ejercicio 3");
        System.out.println("4. Ejercicio 4");
        System.out.println("5. Ejercicio 5");
        System.out.println("0. para salir");
        System.out.println("Selecciona una opción: ");
        System.out.println("--------------------------------");
    }

    public static void ejercicio1() {
        System.out.println("Ejercicio 1:  Cálculo de intereés simple");
        Scanner sc = new Scanner(System.in);

        System.out.print("Ingrese el valor del capital: ");
        double capital = sc.nextDouble();

        System.out.print("Ingrese la Tasa anual: ");
        double tasa = sc.nextDouble();

        System.out.print("Tiempo en años: ");
        double tiempo = sc.nextDouble();

        if (capital < 0 || tasa < 0 || tiempo < 0) {
            System.out.println("Los valores deben ser positivos.");
        } else {
            double interes = capital * tasa * tiempo;
            System.out.println("Interés simple: " + interes);
            System.out.println("Valor total a pagar: " + (capital + interes));
        }
    }

    public static void ejercicio2() {
        System.out.println("Ejercicio 2: Clasificación de transacción");
        Scanner sc = new Scanner(System.in);

        System.out.print("Ingrese valor de la transacción: ");
        double valorTransaccion = sc.nextDouble();

        if (valorTransaccion > 0) {
            System.out.println("Ingreso");
        } else if (valorTransaccion < 0) {
            System.out.println("Gasto");
        } else {
            System.out.println("Sin movimiento");
        }
    }

    public static void ejercicio3() {
        System.out.println("Ejercicio 3: Cálculo de ahorro mensual");
        Scanner sc = new Scanner(System.in);

        System.out.print("Ingrese su ahorro mensual: ");
        double ahorro = sc.nextDouble();

        System.out.print("Ingrese la cantidad de meses: ");
        int meses = sc.nextInt();

        double total = 0;

        for (int i = 1; i <= meses; i++) {
            total += ahorro;
            System.out.println("Mes " + i + " → Total acumulado: " + total);
        }
    }

    public static void ejercicio4() {
        System.out.println("Ejercicio 4: Gastos mensuales");
        Scanner sc = new Scanner(System.in);

        double[] gastos = new double[5];

        for (int i = 0; i < 5; i++) {
            System.out.print("Ingrese gasto " + (i + 1) + ": ");
            double gasto = sc.nextDouble();

            if (gasto < 0) {
                System.out.println("El gasto no puede ser negativo.");
                i--;
                continue;
            }

            gastos[i] = gasto;
        }

        double total = 0;
        double max = gastos[0];

        for (double gasto : gastos) {
            total += gasto;
            if (gasto > max)
                max = gasto;
        }

        System.out.println("El total de los gastos es: " + total);
        System.out.println("El promedio  del gasto es: " + (total / 5));
        System.out.println("El gastos de mayor valor es: " + max);
    }

    public static void ejercicio5() {
        System.out.println("Ejercicio 5: Balance de transacciones");
        Scanner sc = new Scanner(System.in);

        double[] valorTransaccion = new double[10];

        for (int i = 0; i < valorTransaccion.length; i++) {
            System.out.print("Transacción " + (i + 1) + ": ");
            valorTransaccion[i] = sc.nextDouble();
        }

        double ingresos = 0;
        double gastos = 0;

        for (double t : valorTransaccion) {
            if (t > 0) ingresos += t;
            else gastos += t;
        }

        System.out.println("El total ingresos es: " + ingresos);
        System.out.println("El total de gastos es: " + gastos);
        System.out.println("El balance final es: " + (ingresos + gastos));
    }
}