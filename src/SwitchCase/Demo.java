package SwitchCase;

import java.util.Scanner;

public class Demo {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		Scanner sc = new Scanner(System.in);
		System.out.println("Main Menu -- Area Calculation");
		System.out.println("1. Rectangle");
		System.out.println("2. Triangle");
		System.out.println("3. Circle");
		System.out.println("Enter your Chioce: ");
		
		int ch = sc.nextInt();
		switch(ch)
		{
		case 1: System.out.println("Enter Length: ");
				int l = sc.nextInt();
				System.out.println("Enter Breadth: ");
				int b = sc.nextInt();
				System.out.println("Area: "+l*b);
				break;
		case 2: //Triangle
				break;
		case 3: //Circle
				break;
		default: System.out.println("Wrong Chioce");
		
		}
		
		
		
	}

}
