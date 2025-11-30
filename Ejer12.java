import java.util.Scanner;
public class Ejer12{
	public static void main(String args[]){
	Scanner sc=new Scanner(System.in);
		double venta[]= new double[7];
		double total=0;
		int mayorventa=0;
		System.out.println("Cuales fueron las ventas de la semana ");
		for(int i=0;i<=6;i++){
			System.out.println("Dia " + i);
			venta[i]=sc.nextDouble();
			total+=venta[i];
			if(venta[i]>venta[mayorventa])
				mayorventa=i;
		}
			System.out.println("El total fue de " + total);
			System.out.println("El dia con mayor venta se registro un monto de " + venta[mayorventa]);
	}
}