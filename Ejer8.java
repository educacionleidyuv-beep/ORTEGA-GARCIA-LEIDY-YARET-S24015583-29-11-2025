import java.util.Scanner;
public class Ejer8{
	public static void main(String args[]){
	Scanner sc=new Scanner(System.in);
		double ahorro=0;
		for(int mes=1;mes<=12;mes++){
			ahorro+=500;
			ahorro+=ahorro*0.09;
			System.out.println("Mes " + mes + ": $" + ahorro);
		}
		System.out.println("Total ahorrado al final del año: $" + ahorro);
	sc.close();
	}
}