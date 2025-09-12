package Patterns;

public class P4_6 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		int n = 5;
		
//		int row = 1;
//		int nst = 1;
//		int nsp = n-1;
//		
//		while(row <= n)
//		{
//			//Work
//			int csp = 1;
//			while(csp <= nsp)
//			{
//				System.out.print("  ");
//				csp += 1;
//			}
//			
//			int cst = 1;
//			while(cst <= nst)
//			{
//				System.out.print("* ");
//				cst += 1;
//			}
//			
//			nsp -= 1;
//			nst += 1;
//			row += 1;
//			System.out.println();
//		}
		
		int row = 1;
		int nst = n;
		int nsp = 0;
		
		while(row <= n)
		{
			//Work
			int csp = 1;
			while(csp <= nsp)
			{
				System.out.print("  ");
				csp += 1;
			}
			
			int cst = 1;
			while(cst <= nst)
			{
				System.out.print("* ");
				cst += 1;
			}
			
			nsp += 2;
			nst -= 1;
			row += 1;
			System.out.println();
		}

	}

}
