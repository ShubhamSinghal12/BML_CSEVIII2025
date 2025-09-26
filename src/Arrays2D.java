import java.util.Arrays;
import java.util.Scanner;

public class Arrays2D {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		
//		int[][] arr = {{1,2,3,4},{5,6,7,8}};
		int m = 3;
		int n = 3;
		Scanner sc = new Scanner(System.in);
//		int[][] arr = new int[m][n];
		int[][] arr = new int[m][];
		for(int i = 0; i < arr.length; i++)
			arr[i] = new int[n];
		
		for(int i = 0; i < arr.length; i++)
		{
			for(int j = 0; j < arr[i].length; j++)
			{
				arr[i][j] = sc.nextInt();
			}
		}
		
		
		System.out.println(arr);
		System.out.println(Arrays.toString(arr));
		display(arr);
		
		waveDisplay(arr);

	}
	
	public static void display(int[][] arr)
	{
		for(int i = 0; i < arr.length; i++)
		{
			for(int j = 0; j < arr[i].length; j++)
			{
				System.out.print(arr[i][j]+" ");
			}
			System.out.println(); 
		}
	}
	
	
	public static void waveDisplay(int[][] arr)
	{
		for(int i = 0; i < arr.length; i++)
		{
			if(i%2 == 0)
			{
				for(int j = 0; j < arr[i].length; j++)
				{
					System.out.print(arr[i][j] + " ");
				}
			}
			else
			{
				for(int j = arr[i].length-1; j >= 0; j--)
				{
					System.out.print(arr[i][j] + " ");
				}
			}
//			System.out.println();
		}
	}
	
	
	public static int[][] transpose(int[][] arr)
	{
		int[][] brr = new int[arr[0].length][arr.length];
		
		for(int i = 0; i < arr.length; i++)
		{
			for(int j = 0; j < arr[i].length; j++)
			{
				brr[j][i] = arr[i][j];
			} 
		}
		return brr;
	}
	
	
	
	public static int[][] matrixProduct(int[][] arr, int[][] brr)
	{
		int[][] ans = new int[arr.length][brr[0].length];
		
		for(int i = 0; i < arr.length; i++)
		{
			for(int j = 0 ; j < brr[0].length; j++)
			{
				int sum = 0;
				for(int k = 0; k < brr.length; k++)
				{
					sum += arr[i][k]*brr[k][j];
				}
				ans[i][j] = sum;
			}
		}
		return ans;
	}
	
	
	
	
	
	
	

}
