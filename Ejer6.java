import java.util.Scanner;
public class Ejer6{
	public static void main(String args[]){
	Scanner sc=new Scanner(System.in);
		int i;
		float calificaciones, promedio=0;
		int reprobados=0, aprobados=0;
		for(i=0;i<=4;i++){
			System.out.println("Alumno " + (i+1));
			calificaciones=sc.nextFloat();
			promedio+=calificaciones;
			if(calificaciones>=6){
				aprobados+=1;
			}
			else{
				reprobados+=1;
			}
		}
		promedio=promedio/5;
		System.out.println("El promedio es de " + promedio);
		System.out.println("Numero de aprobados " + aprobados);
		System.out.println("Numero de reprobados " + reprobados);
	}
}