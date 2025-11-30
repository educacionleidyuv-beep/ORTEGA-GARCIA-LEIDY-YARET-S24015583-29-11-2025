import java.util.Scanner;
public class Ejer16{
	public static void main(String[] args) {
	Scanner sc = new Scanner(System.in);

		int n = 3;
		String[][] articulos = new String[n][3];

		for (int i = 0; i < n; i++) {
			System.out.print("Nombre del artículo: ");
			articulos[i][0] = sc.nextLine();

			System.out.print("Talla: ");
			articulos[i][1] = sc.nextLine();

			System.out.print("Color: ");
			articulos[i][2] = sc.nextLine();
		}

		System.out.println("\n--- Información Capturada ---");
		System.out.println("Artículo\tTalla\tColor");
		for (int i = 0; i < n; i++) {
			System.out.println(articulos[i][0] + "\t" +
				articulos[i][1] + "\t" +
				articulos[i][2]);
		}
	}
}
