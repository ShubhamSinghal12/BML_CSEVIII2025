package ArraysD;

import java.util.Arrays;
import java.util.Scanner;

public class Arrays2 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		Scanner sc = new Scanner(System.in);
		int n = sc.nextInt();
		int[] arr = new int[n];
		for(int i = 0; i < n; i++)
		{
			arr[i] = sc.nextInt();
		}
		System.out.println(Arrays.toString(arr));
		System.out.println(minimum(arr));
		System.out.println(maximum(arr));

	}
	
	public static int minimum(int[] arr)
	{
//		int m = Integer.MAX_VALUE;
		int m = 0;
		for(int i = 0 ; i< arr.length; i++)
		{
			if(arr[m] > arr[i])
			{
				m = i;
			}
		}
		return m;
	}
	
	public static int maximum(int[] arr)
	{
		int m = Integer.MIN_VALUE;
		for(int i = 0 ; i< arr.length; i++)
		{
			if(m < arr[i])
			{
				m = arr[i];
			}
		}
		return m;
	}
	
	

}
