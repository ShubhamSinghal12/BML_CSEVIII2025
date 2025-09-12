package Patterns;

public class P7 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int n = 5;
		
		int row = 1;
		while(row <= n)
		{
			int cst = 1;
			while(cst <= n)
			{
				if(cst == 1 || cst == n || row == 1 || row == n)
				{
					System.out.print("* ");
				}
				else {
					System.out.print("  ");
				}
				cst += 1;
			}
			
			row += 1;
			System.out.println();
		}

	}

}
