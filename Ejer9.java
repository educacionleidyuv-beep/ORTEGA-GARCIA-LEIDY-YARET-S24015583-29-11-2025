import java.util.Scanner;
public class Ejer9{
	public static void main(String args[]){
	Scanner sc=new Scanner(System.in);
		double[] calif=new double[6];
		double suma=0;
		for(int i=0;i<6;i++){
			System.out.print("Calificacion del estudiantes " + (i+1) + " :  ");
			calif[i]=sc.nextDouble();
			suma+=calif[i];
		}
		double promedio=suma/6;
		System.out.println("CALIFICACIONES");
		for(double c:calif){
			System.out.println(c);
		}
		System.out.println("Promedio general --> " + promedio);
	sc.close();
	}
}