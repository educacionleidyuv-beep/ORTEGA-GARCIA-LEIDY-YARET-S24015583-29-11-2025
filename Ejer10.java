import java.util.Scanner;
public class Ejer10{
	public static void main(String args[]){
	Scanner sc=new Scanner(System.in);
		int[] numeros=new int[10];
		System.out.println("Ingresa 10 numeros");
		for (int i=0;i<10;i++){
			numeros[i]=sc.nextInt();
		}
		System.out.println("Numeros al inverso");
		for (int i=9;i>=0;i--){
			System.out.println(numeros[i]);
		}
	sc.close();
	}
}