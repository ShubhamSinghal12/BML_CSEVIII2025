package Lab1;

import java.util.Scanner;

public class Largest {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc = new Scanner(System.in);
		int a = sc.nextInt();
		int b = sc.nextInt();
		int c = sc.nextInt();
		int d = sc.nextInt();
		
		if(a >= b && a >= c && a >= d)
		{
			System.out.println(a + " is the Largest");
			if(b >= c && b >= d)
			{
				System.out.println(b + " is Second largest");
				if(c < d)
				{
					System.out.println(c + " is Smallest");
				}
				else
				{
					System.out.println(d + " is Smallest");
				}
			}
			else if(c >= d)
			{
				System.out.println(c + " is Second largest");
				if(b < d)
				{
					System.out.println(b + " is Smallest");
				}
				else
				{
					System.out.println(d + " is Smallest");
				}
			}
			else {
				System.out.println(d + " is Second largest");
				if(b < c)
				{
					System.out.println(b + " is Smallest");
				}
				else
				{
					System.out.println(c + " is Smallest");
				}
			}
		}
		else if(b >= c && b >= d)
		{
			System.out.println(b + " is the Largest");
		}
		else if(c >= d)
		{
			System.out.println(c + " is the Largest");
		}
		else {
			System.out.println(d + " is the Largest");
		}

	}

}
