import java.util.Scanner;
public class Ejer17{
	public static void main(String[] args) {
	Scanner sc = new Scanner(System.in);

		int n = 5;
		String[][] atletas = new String[n][4];
		double[] tiempos = new double[n];

		for (int i = 0; i < n; i++) {
			System.out.print("Nombre: ");
			atletas[i][0] = sc.nextLine();

			System.out.print("Apellido: ");
			atletas[i][1] = sc.nextLine();

			System.out.print("Especialidad: ");
			atletas[i][2] = sc.nextLine();

			System.out.print("Tiempo (s): ");
			tiempos[i] = sc.nextDouble();
			sc.nextLine();
		}

		int mejor = 0;
		for (int i = 1; i < n; i++) {
			if (tiempos[i] < tiempos[mejor]) {
				mejor = i;
			}
		}

		System.out.println("\n--- Tabla de Atletas ---");
		System.out.println("Nombre\tApellido\tEspecialidad\tTiempo");
		for (int i = 0; i < n; i++) {
			System.out.println(atletas[i][0] + "\t" +
				atletas[i][1] + "\t" +
				atletas[i][2] + "\t" +
				tiempos[i]);
		}

		System.out.println("\nAtleta con mejor tiempo: " +
			atletas[mejor][0] + " " + atletas[mejor][1] +
			" (" + tiempos[mejor] + " s)");
	}
}
