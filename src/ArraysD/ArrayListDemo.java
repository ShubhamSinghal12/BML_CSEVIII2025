package ArraysD;

import java.util.ArrayList;
import java.util.Scanner;

public class ArrayListDemo {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		ArrayList<Integer> al = new ArrayList<>();
		
//		al.add(10);
//		al.add(20);
//		al.add(30);
//		al.add(40);
//		
//		
//		al.addFirst(1);
//		al.addLast(100);
//		System.out.println(al);
//		al.add(2, 200);
//		
//		System.out.println(al);
//		
//		al.set(0, -10);
//		System.out.println(al);
//		
//		System.out.println(al.get(0));
//		
//		System.out.println(al.size());
//		
//		System.out.println(al.remove(0));
//		System.out.println(al);
		
		
		Scanner sc = new Scanner(System.in);
		int x = 0;
		while(x != -1)
		{
			x = sc.nextInt();
			al.add(x);
		}
		
		int sum = 0;
		for(int i = 0; i < al.size(); i++)
		{
			sum += al.get(i);
		}
		
		System.out.println(sum);
		
		
	}
	

}
