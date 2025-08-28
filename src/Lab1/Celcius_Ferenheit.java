package Lab1;

import java.util.Scanner;

public class Celcius_Ferenheit {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		Scanner sc  = new Scanner(System.in);
//		String name = sc.nextLine();
//		String address = sc.nextLine();
//		System.out.println("Name: "+name);
//		System.out.println("address: "+address);

		System.out.println("Enter the temperature: ");
		double temp = sc.nextDouble();
		double fa = temp*9/5+32;
//		System.out.println("Temperature: "+fa);
		System.out.printf("Temperature: %.1f",fa);
		
	}

}
