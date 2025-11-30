import java.util.Scanner;
public class Ejer1{
	public static void main(String args[]){
	Scanner sc=new Scanner(System.in);
		String[] nombres=new String[10];
		int i=0;
		while(i<10){
			System.out.print("Pon el nombre " + (i+1) + " : ");
			nombres[i]=sc.nextLine();
			i++;
		}
		System.out.println("Los nombres son :");
		i=0;
		while(i<10){
			System.out.println((i+1)+ ".- " +nombres[i]);
			i++;
		}
	sc.close();
	}
}