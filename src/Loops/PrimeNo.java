package Loops;

public class PrimeNo {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		int N = 100;
		int num = 2;
		int f = 2;
		while(num <= N)
		{
			f = 2;
			int count = 0;
			while(f*f <= num)
			{
				if(num%f == 0)
				{
					count += 1;
					break;
				}
				f += 1;
			}
			if(count == 0)
			{
				System.out.println(num);
			}
			num += 1;
		}
	}

}
