package Zadaca_2;
import java.util.Scanner;
public class izlez {

	public static void main(String[] args) {
		Scanner input=new Scanner(System.in);
		System.out.println("Vnesi strana a");
		double a=input.nextDouble();
		System.out.println("Vnesi strana b");
		double b=input.nextDouble();
		System.out.println("Vnesi strana c");
		double c=input.nextDouble();
		vlez zadaca_2=new vlez(a,b,c);
		if(zadaca_2.rezultat()) {
			System.out.println("Postoi triagolnik so zadadenite strani");
			if(a==b && b==c) {
				System.out.println("Toj triagolnik e ramnostran");
			}
			else if(a==b || a==c || b==c) 
				System.out.println("Toj triagolnik e ramnokrak");
				else
					System.out.println("Toj triagolnik e raznostran");
			
		}
		else
			System.out.println("Ne postoi triagolnik so dadenite strani");

	}

}
