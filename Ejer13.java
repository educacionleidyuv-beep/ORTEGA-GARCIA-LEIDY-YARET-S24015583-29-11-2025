import java.util.Scanner;
public class Ejer13{
	public static void main(String args[]){
	Scanner sc=new Scanner(System.in);
		int[][] alumno=new int [3][4];
		System.out.println("NIVELES");
		System.out.println("0.-Basico");
		System.out.println("1.-Medio");
		System.out.println("2.-Perfeccionamiento");
		for(int i=0;i<12;i++){
			System.out.println("Alumno "+(i+1));
			int nivel=sc.nextInt();
			alumno[nivel][0]++;
		}
		System.out.println("IDIOMA");
		System.out.println("0.-Ingles");
		System.out.println("1.-Frances");
		System.out.println("2.-Aleman");
		System.out.println("3.-Ruso");
		for(int i=0;i<12;i++){
			System.out.println("Alumno " + (i+1));
			int idioma=sc.nextInt();
			alumno[0][idioma]++;
		}
		
		System.out.println("TABLA");
		for(int i=0;i<alumno.length;i++){
			for(int j=0;j<alumno.length;j++){
				System.out.print(alumno[i][j]+ "  ");
			}
			System.out.println("");
		}
	sc.close();
	}
}
			