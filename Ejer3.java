import java.util.Scanner;

public class Ejer3{
    public static void main(String[] args) {
     Scanner sc = new Scanner(System.in);
        	int opcion;
        	double adeudo = 1000.0;
        	String continuar = "si";
        	while (continuar.equalsIgnoreCase("si")) {

            	System.out.println("\n=== Cajero de Pago de Energía ===");
            	System.out.println("1. Consulta");
            	System.out.println("2. Pago del mes");
            	System.out.println("3. Pago de adeudo");
            	System.out.println("4. Salir");
            	System.out.print("Elige una opción: ");
            	opcion = sc.nextInt();

            	switch (opcion) {

                	case 1:
                    		System.out.println("Tu adeudo actual es: $" + adeudo);
                    		break;

                	case 2:
                    		System.out.println("Pagaste tu recibo mensual de $1000.00");
                    		adeudo = 0;
                    		break;

                	case 3:
                    		System.out.println("Pagaste tu adeudo pendiente de $1000.00");
                    		adeudo = 0;
                    		break;

                	case 4:
                    		System.out.println("Gracias por usar el sistema. ¡Hasta luego!");
                    		return; 
                    
                	default:
                    		System.out.println("Opción no válida. Intenta de nuevo.");
            	}


            	System.out.print("\n¿Deseas hacer otro trámite? (si/no): ");
            	continuar = sc.next();
        	}

        	System.out.println("Gracias por usar el sistema. ¡Hasta luego!");
        sc.close();
    	}
}