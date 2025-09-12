package Functions;

public class Armstrong {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
//		System.out.println(noOfDigits(1234));
//		System.out.println(isArmstrong(153));
		printAllArmstrong(1, 1000);
		

	}
	
	public static int noOfDigits(int n)
	{
//		int count = 0;
//		while(n!= 0)
//		{
//			count += 1;
//			n /= 10;
//		}
//		return count;
		
		int nod = (int)Math.log10(n)+1;
		return nod;
	}
	
	public static boolean isArmstrong(int n)
	{
		int sum = 0;
		int nod = noOfDigits(n);
		int org = n;
		
		while(n != 0)
		{
			int rem = n%10;
			sum += Math.pow(rem,nod);
			
			n /= 10;
		}
		return sum == org;
	}
	
	public static void printAllArmstrong(int l,int r)
	{
		for(int i = l; i <= r; i++)
		{
			if(isArmstrong(i))
			{
				System.out.println(i);
			}
		}
	}
	
	
	
	
	
	
	
	

}
