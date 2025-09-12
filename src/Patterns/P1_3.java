package Patterns;

public class P1_3 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
//		int n = 5;
//		
//		int row = 1;
//		while(row <= n)
//		{
//			int cst = 1;
//			while(cst <= n)
//			{
//				System.out.print("* ");
//				cst += 1;
//			}
//			
//			row += 1;
//			System.out.println();
//		}
		
		
		int n = 5;
		int row = 1;
		int nst = 1;
		
		while(row <= n)
		{
			int cst = 1;
			while(cst <= nst)
			{
				System.out.print("* ");
				cst += 1;
			}
			
			nst += 1;
			row += 1;
			System.out.println();
		}

	}

	
	
	
	
	
	
}
