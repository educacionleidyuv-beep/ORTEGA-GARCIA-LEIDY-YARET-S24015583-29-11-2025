import java.util.Scanner;
public class Ejer11{
	public static void main(String args[]){
	Scanner sc= new Scanner(System.in);
		int i=0;
		int [] numero=new int[8];
		int encontrar=0;
		
		System.out.println("Escriba 8 numeros");
		do{
			System.out.println("Ingresa el numero " + (i+1));
			numero[i]=sc.nextInt();
			i++;
		}while(i<=7);
		sc.nextLine();
		System.out.println("Numero a buscar");
		encontrar=sc.nextInt();
		
		if(numero[i]!=encontrar){
			System.out.println("El numero se encontro dentro del arreglo");
		}
		else{
			System.out.println("No existe ese numero en el arreglo");
		}
	}
}