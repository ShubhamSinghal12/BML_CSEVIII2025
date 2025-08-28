package Loops;

public class Multiple {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		int sum  =  0;
		int n = 30;
		
//		for(int i = 1; i <= n; i++)
//		{
//			if(i%3 == 0 && i%5 == 0)
//			{
//				sum += i;
//			}
//		}
		
		
//		for(int i = 1; i <= n; i++)
//		{
//			if(i%15 == 0)
//			{
//				sum += i;
//			}
//		}
		
//		for(int i = 15; i <= n; i+=15)
//		{
//			sum += i;
//		}
		
		
		for(int i = 1; i <= n; i++)
		{
			if(i%3 == 0 || i%5 == 0)
			{
				sum += i;
			}
			
//			if(i%3 == 0)
//			{
//				sum += i;
//			}
//			if(i%5 == 0)
//			{
//				sum += i;
//			}
		}
		
		System.out.println(sum);

	}

}
