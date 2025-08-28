package Loops;

public class Factors {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		int num = 100;
		int f = 1;
		int count = 0;
		while(f <= num)
		{
			if(num%f == 0)
			{
				System.out.println(f);
				count += 1;
			}
			f += 1;
		}
		System.out.println("Count: "+count);

	}

}
