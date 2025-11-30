import java.util.Scanner;
public class Ejer15{
	public static void main(String[] args) {
	Scanner sc = new Scanner(System.in);

		int n = 4;
		String[] paises = new String[n];
		double[][] temp = new double[n][3];
		double[] promedios = new double[n];

		for (int i = 0; i < n; i++) {
			System.out.print("Nombre del país " + (i + 1) + ": ");
			paises[i] = sc.nextLine();
		}

		for (int i = 0; i < n; i++) {
			System.out.println("Temperaturas de " + paises[i] + ":");
			for (int j = 0; j < 3; j++) {
				System.out.print("Mes " + (j + 1) + ": ");
				temp[i][j] = sc.nextDouble();
				promedios[i] += temp[i][j];
			}
			promedios[i] /= 3;
		}

		int mayor = 0;
		for (int i = 1; i < n; i++) {
			if (promedios[i] > promedios[mayor]) {
				mayor = i;
			}
		}

		System.out.println("\n--- Temperaturas Registradas ---");
		for (int i = 0; i < n; i++) {
			System.out.println(paises[i] + ": " +
				temp[i][0] + ", " + temp[i][1] + ", " + temp[i][2]);
		}

		System.out.println("\n--- Promedios ---");
		for (int i = 0; i < n; i++) {
			System.out.println(paises[i] + ": " + promedios[i]);
		}

		System.out.println("\nPaís con temperatura más alta: " + paises[mayor]);
	}
}
