package programas;

import java.util.Scanner;

public class Ventas {

    public static void main(String[] args) {

        String vendedor;

        double venta1, venta2, venta3, totalventas, promedioventas;
        Scanner lectura = new Scanner(System.in);

        // Entrada de datos
        System.out.println("Ingresar nombre vendedor:");
        vendedor = lectura.next();
        System.out.println("Ingresar monto venta 1:");
        venta1 = lectura.nextDouble();
        System.out.println("Ingresar monto venta 2:");
        venta2 = lectura.nextDouble();
        System.out.println("Ingresar monto venta 3:");
        venta3 = lectura.nextDouble();

        // Proceso de datos
        totalventas = venta1 + venta2 + venta3;
        promedioventas = (venta1 + venta2 + venta3) / 3;

        // Salida de datos
        System.out.println("Total de ventas: " + totalventas);
        System.out.println("Promedio de ventas: " + promedioventas);
    }
}
