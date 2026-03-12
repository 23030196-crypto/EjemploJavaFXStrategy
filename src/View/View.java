package View;

import java.util.Scanner;

public class View {
    private Scanner scanner = new Scanner(System.in);

    public int mostrarMenu() {
        System.out.println("\n--- GESTIÓN DE VENTAS ---");
        System.out.println("1. Registrar Producto");
        System.out.println("2. Seleccionar Descuento y Calcular");
        System.out.println("3. Salir");
        System.out.print("Opción: ");
        return scanner.nextInt();
    }

    public int menuDescuentos() {
        System.out.println("\n--- TIPOS DE DESCUENTO ---");
        System.out.println("1. Sin Descuento\n2. Fijo ($)\n3. Porcentaje (%)\n4. Temporada");
        System.out.print("Seleccione: ");
        return scanner.nextInt();
    }

    public String pedirDatoString(String msj) { System.out.print(msj); return scanner.next(); }
    public double pedirDatoDouble(String msj) { System.out.print(msj); return scanner.nextDouble(); }

    public void imprimirResultado(String nom, double base, double total) {
        System.out.printf("%nPRODUCTO: %s%nPRECIO BASE: $%.2f%nPRECIO FINAL: $%.2f%n", nom, base, total);
    }
}