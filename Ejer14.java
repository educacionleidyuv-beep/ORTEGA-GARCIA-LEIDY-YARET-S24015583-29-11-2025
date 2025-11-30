import java.util.Scanner;
public class Ejer14{
	public static void main(String[] args) {
	Scanner sc = new Scanner(System.in);

		int n = 4;
		String[] nombres = new String[n];
		double[][] sueldos = new double[n][3];
		double[] totales = new double[n];

		for (int i = 0; i < n; i++) {
			System.out.print("Nombre del empleado " + (i + 1) + ": ");
			nombres[i] = sc.nextLine();
		}

		for (int i = 0; i < n; i++) {
			System.out.println("Sueldos de " + nombres[i] + ":");
			for (int j = 0; j < 3; j++) {
				System.out.print("Mes " + (j + 1) + ": ");
				sueldos[i][j] = sc.nextDouble();
				totales[i] += sueldos[i][j];
			}
		}

		double totalGeneral = 0;
		for (int i = 0; i < n; i++) {
			totalGeneral += totales[i];
		}

		int mayor = 0;
		for (int i = 1; i < n; i++) {
			if (totales[i] > totales[mayor]) {
				mayor = i;
			}
		}

		System.out.println("\n--- Resultados ---");
		for (int i = 0; i < n; i++) {
			System.out.println(nombres[i] + " total: " + totales[i]);
		}

		System.out.println("\nTotal general: " + totalGeneral);
		System.out.println("Empleado con mayor ingreso: " + nombres[mayor]);
	}
}
