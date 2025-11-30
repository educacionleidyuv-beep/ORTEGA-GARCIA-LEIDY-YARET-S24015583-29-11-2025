import java.util.Scanner;
public class Ejer4{
	public static void main(String args[]){
	Scanner sc=new Scanner(System.in);
		double saldo=5000;
		char seguir='s';
		while(seguir=='s'||seguir=='S'){
			System.out.println("CAJERO AUTOMATICO");
			System.out.println("Saldo actual " + saldo);
			System.out.print("Monto a retirar : ");
			double retiro=sc.nextDouble();
			
			if(retiro<=saldo){
				saldo-=retiro;
				System.out.println("Retiro exitoso");
				System.out.println("Saldo actualizado " + saldo);
			}else{
				System.out.println("Saldo insuficiente");
			}
			System.out.println("Desea realizar otro retiro?(S/N)");
			seguir=sc.next().charAt(0);
		}
		System.out.println("Gracias por usar el cajero, adios");
	sc.close();
	}
}