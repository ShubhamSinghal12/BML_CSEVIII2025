package Loops;

public class DesimalToBinary {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		int n = 18;
		int pow = 1;
		int num = 0;
		
		while(n != 0)
		{
			int rem = n%2;
			num += rem*pow;
			
			pow *= 10;
			n /= 2;
		}
		System.out.println(num);
		

	}

}
