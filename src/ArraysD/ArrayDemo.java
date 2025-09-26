package ArraysD;

import java.util.Arrays;

public class ArrayDemo {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
//		int[] arr1 = {10,20,30,40,50};
//		int[] arr2 = {10,20,30,40,50};
//		int[] arr3 = arr1;
//		
//		
////		System.out.println(arr1);
//		arr1[2] = 300;
////		System.out.println(arr3[2]);
////		display(arr1);
//		System.out.println(Arrays.toString(arr1));
		
		int n = 10;
		int arr1[];
		arr1 = new int[n];
//		arr1 = new int[] {1,2,3};
		System.out.println(Arrays.toString(arr1));
		
		
		
		
	}
	
	public static void display(int[] arr)
	{
//		for(int i = 0; i < arr.length;i++)
//		{
//			System.out.println(arr[i]);
//		}
		
		for(int ele:arr)
		{
			System.out.println(ele);
		}
		
		
	}

}
