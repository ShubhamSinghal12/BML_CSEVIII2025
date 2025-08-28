package Loops;

public class Sum {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		int num = 10;
		int i = 1;
		int sum = 0;
		
		while(i <= num)
		{
//			System.out.println(i);
			sum = sum + i;
			i += 1;
		}
		System.out.println(sum);

	}

}
