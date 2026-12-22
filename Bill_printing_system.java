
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
		double higland=1200.00;
		double yoghurt=50.00;
		double flour=120.00;
		double soap=160.00;
		
		System.out.print("Basmathi Qty(KG) -	");
		int basmathiQty=scan.nextInt();
		System.out.print("Dhal Qty(KG) -	");
		int dhalQty=scan.nextInt();
		System.out.print("Sugar Qty(KG) -	");
		int sugarQty=scan.nextInt();
		System.out.print("Higland Qty -	");
		int higlandQty=scan.nextInt();
		System.out.print("Youghurt Qty -	");
		int youghurtlQty=scan.nextInt();
		System.out.print("Flour Qty(KG) -	");
		int flourQty=scan.nextInt();
		System.out.print("Soap Qty -	");
		int soapQty=scan.nextInt();
		
		double BasmathiPrice=Basmathi*basmathiQty;
		double dhalPrice=dhal*dhalQty;
		double sugarPrice=sugar*sugarQty;
		double higlandPrice=higland*higlandQty;
		double yoghurtPrice=yoghurt*youghurtlQty;
		double flourPrice=flour*flourQty;
		double soapPrice=soap*soapQty;
		
		double total=BasmathiPrice+dhalPrice+sugarPrice+higlandPrice+yoghurtPrice+flourPrice+soapPrice;
		
		double discount=total*0.1;
		double price=total-discount;
		
		System.out.println("+------------------------------------------------------------------+");
		System.out.println("|                 _   __   __           _____ _______              |"); 
		System.out.println("|                (_) |  \\ /  |    /\\   |  __ \\__   __|             |");
		System.out.println("|                 _  | \\   / |   /  \\  | |__) | | |                |");
		System.out.println("|                | | | |\\ /| |  / /\\ \\ |  _  /  | |                |");
		System.out.println("|                | | | |   | | / ____ \\| | \\ \\  | |                |");
		System.out.println("|                |_| |_|   |_|/_/    \\_\\_|  \\_\\ |_|                |");
		System.out.println("|                     225,Galle Road,Panadura.                     |");
		System.out.println("|                                                                  |");
		System.out.println("+------------------------------------------------------------------+");
		System.out.printf("|                            #Tel  :%-31s| \n",phoneNumber);
		System.out.printf("|                            #Name :%-31s| \n",name);
		System.out.println("+--------------+------------+-----------------+--------------------+");
		System.out.println("|              |    QTY     |     Unit Price  |          Price     |");
		System.out.println("+--------------+------------+-----------------+--------------------+");
		System.out.printf ("|   %-9s  |    %-8d|      %-11.2f|       %-13.2f|\n","#Basmathi" ,basmathiQty, Basmathi, BasmathiPrice);
		System.out.println("|              |            |                 |                    |");
		System.out.printf ("|   %-9s  |    %-8d|      %-11.2f|       %-13.2f|\n","#Dhal", dhalQty, dhal, dhalPrice);
		System.out.println("|              |            |                 |                    |");
		System.out.printf ("|   %-9s  |    %-8d|      %-11.2f|       %-13.2f|\n","#Sugar", sugarQty, sugar, sugarPrice);
		System.out.println("|              |            |                 |                    |");
		System.out.printf ("|   %-9s  |    %-8d|      %-11.2f|       %-13.2f|\n","#Highland", higlandQty, higland, higlandPrice);
		System.out.println("|              |            |                 |                    |");
		System.out.printf ("|   %-9s  |    %-8d|      %-11.2f|       %-13.2f|\n","#Yoghurt", youghurtlQty, yoghurt, yoghurtPrice);
		System.out.println("|              |            |                 |                    |");
		System.out.printf ("|   %-9s  |    %-8d|      %-11.2f|       %-13.2f|\n","#flour", flourQty, flour, flourPrice);
		System.out.println("|              |            |                 |                    |");
		System.out.printf ("|   %-9s  |    %-8d|      %-11.2f|       %-13.2f|\n","#Soap", soapQty, soap, soapPrice);
		System.out.println("|              |            |                 |                    |");
		System.out.println("+--------------+------------+-----------------+--------------------+");
		System.out.printf("|                           |  Total          |    %-16.2f|\n",total);
		System.out.println("|                           +-----------------+--------------------+");
		System.out.printf("|                           |  Discount(10%%)  |    %-16.2f|\n",discount);
		System.out.println("|                           +-----------------+--------------------+");
		System.out.printf("|                           |  Price          |    %-16.2f|\n",price);
		System.out.println("+---------------------------+-----------------+--------------------+");
		
	}
}
