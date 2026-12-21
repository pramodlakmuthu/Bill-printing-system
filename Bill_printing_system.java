
import java.util.*;
public class Bill_printing_system {
	
	public static void main (String[] args) {
		System.out.println("\n================================================================================== \n");
		System.out.println("__          __  _                            _          _ __  __            _");
		System.out.println("\\ \\        / / | |                          | |        (_)  \\/  |          | |");
		System.out.println(" \\ \\  /\\  / /__| | ___ ___  _ __ ___   ___  | |_ ___    _| \\  / | __ _ _ __| |_");
		System.out.println("  \\ \\/  \\/ / _ \\ |/ __/ _ \\| '_ '_  \\ / _ \\ | __/ _ \\  | | |\\/| |/ _' | '__| __|");
		System.out.println("   \\  /\\  /  __/ | (_| (_) | | | | | |  __/ | || ( ) | | | |  | | (_| | |  | |_");
		System.out.println("    \\/  \\/ \\___|_|\\___\\___/|_| |_| |_|\\___| \\___\\___/  |_|_|  |_|\\__,_|_|   \\__| \n");
		System.out.println("\n================================================================================== \n");
		System.out.println();
		
		Scanner scan=new Scanner(System.in);
		System.out.print("Enter Customer Phone Number - ");
		String phoneNumber=scan.nextLine();
		System.out.print("Enter Customer Name - ");
		String name=scan.nextLine();
		System.out.println("\n================================================================================== \n");

		
		double Basmathi=250.00;
		double dhal=180.00;
		double sugar=150.00;
		double higland=120.00;
		double yoghurt=50.00;
		double flour=120.00;
		double soap=160.00;
		
		System.out.print("Basmathi Qty(KG) - ");
		int basmathiQty=scan.nextInt();
		System.out.print("Dhal Qty(KG) - ");
		int dhalQty=scan.nextInt();
		System.out.print("Sugar Qty(KG) - ");
		int sugarQty=scan.nextInt();
		System.out.print("Higland Qty - ");
		int higlandQty=scan.nextInt();
		System.out.print("Youghurt Qty - ");
		int youghurtlQty=scan.nextInt();
		System.out.print("Flour Qty(KG) - ");
		int flourQty=scan.nextInt();
		System.out.print("Soap Qty - ");
		int soapQty=scan.nextInt();
		
	}
}

