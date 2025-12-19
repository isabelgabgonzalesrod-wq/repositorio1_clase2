package programas;
import java.util.Scanner;

public class Ahorroeconomico {
    public static void main(String[] args){

        String empleado;
        String cargoempleado;
        
        double ingreso, gasto, ahorrom, ahorroa;
        Scanner lectura = new Scanner(System.in);

        // Entrada de datos
        System.out.println("Ingresar nombre del empleado:");
        empleado = lectura.next();
        System.out.println("Ingresar cargo del empleado:");
        empleado = lectura.next();
        System.out.println("Ingreso economico:");
        ingreso = lectura.nextDouble();
        System.out.println("Gasto economico:");
        gasto = lectura.nextDouble();

        // Proceso de datos
        ahorrom = ingreso - gasto;
        ahorroa = ahorrom * 12;

        // Salida de datos
        System.out.println("Ahorro mensual: " + ahorrom);
        System.out.println("Ahorro anual: " + ahorroa);
    }
}